package demo;

import io.restassured.RestAssured;
import payloads.AddPlaceData;

import static io.restassured.RestAssured.given;

public class sample {
    public static void main(String[] args){

        RestAssured.baseURI = "https://rahulshettyacademy.com";

        String res = given().queryParam("key", "qaclick123")
                .body(AddPlaceData.addPlaceData())
                .when().post("/maps/api/place/add/json")
                .then().extract().response().asString();

        //String response = res.toString();
        System.out.println("**************  Tester  **************");
        System.out.println(res);
        System.out.println("**************  Tester  **************");
    }
}
