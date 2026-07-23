package demo.eCommerce;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.eCommerce.LoginRequest;
import pojo.eCommerce.LoginResponse;
import pojo.eCommerce.OrderDetails;
import pojo.eCommerce.Orders;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class EcommerceApiTest {

    @Test
    public void eCommerceE2ETest(){

        //Login Request
        RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON)
                .build();

        /*POJO - serialization*/
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUserEmail("tester1230@test.com");
        loginRequest.setUserPassword("Tester@123");

        RequestSpecification reqLogin = given().log().all().spec(req).body(loginRequest);

        LoginResponse loginResponse = reqLogin.when().post("/api/ecom/auth/login").then()
                .log().all().assertThat().statusCode(200).extract().response().as(LoginResponse.class);

        String token = loginResponse.getToken();
        String userId = loginResponse.getUserId();


        //Create Product
        RequestSpecification addproductBasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", token)
                .build();
        String filePath = System.getProperty("user.dir")
                + "/src/test/java/resources/testData/sample.jpg";

        RequestSpecification reqAddProduct = given().log().all().spec(addproductBasereq).param("productName", "Srikanth")
                .param("productAddedBy", userId).param("productCategory","fashion")
                .param("productSubCategory","shirts").param("productPrice", "11111")
                .param("productDescription","Addias Originals").param("productFor","women")
                .multiPart("productImage", new File(filePath));

        String addProductResponse = reqAddProduct.when().post("/api/ecom/product/add-product")
                .then().log().all().extract().response().asString();

        JsonPath js = new JsonPath(addProductResponse);
        String productId = js.getString("productId");


        //Create order
        RequestSpecification createOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON).addHeader("Authorization", token)
                .build();

        OrderDetails orderDetails = new OrderDetails();
        orderDetails.setCountry("India");
        orderDetails.setProductOrderedId(productId);

        List<OrderDetails> orderDetailsList = new ArrayList<>();
        orderDetailsList.addLast(orderDetails);

        Orders orders = new Orders();
        orders.setOrders(orderDetailsList);

       RequestSpecification createOrderReq = given().log().all().spec(createOrderBaseReq).body(orders);

       String responseAddOrder = createOrderReq.when().post("/api/ecom/order/create-order").then().log().all().extract().asString();



       //Delete product
        RequestSpecification deleteProdBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON).addHeader("Authorization", token)
                .build();

        RequestSpecification deleteProdReq = given().log().all().spec(deleteProdBaseReq).pathParams("productID", productId);

        String deleteProductResponse = deleteProdReq.when().delete("/api/ecom/product/delete-product/{productID}").then()
                .log().all().extract().response().asString();

        JsonPath js1 = new JsonPath(deleteProductResponse);
        Assert.assertEquals(js1.getString("message"), "Product Deleted Successfully");


    }
}
