package demo;

import io.restassured.RestAssured;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import payloads.AddPlaceData;
import pojo.AddPlace;
import pojo.Location;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.*;

public class SerializeTest {

    @Test
    public void addPlace(){
        RestAssured.baseURI = "https://rahulshettyacademy.com";

        Response res = given().queryParam("key", "qaclick123")
                .body(AddPlaceData.addPlaceData())
                .when().post("/maps/api/place/add/json")
                .then().assertThat().statusCode(200).extract().response();

        String response = res.asPrettyString();
        System.out.println("**************  Tester  **************");
        System.out.println(response);
        System.out.println("**************  Tester  **************");
    }

    @Test
    public void addPlaceUsingSerialization(){

        AddPlace ap = new AddPlace();

        ap.setAccuracy(20);
        ap.setName("Frontline house 5");
        ap.setPhone_number("(+91) 983 893 3937");
        ap.setAddress("29, side layout, cohen 09");
        ap.setWebsite("http://google.com");
        ap.setLanguage("French-IN");
        List<String> myList = new ArrayList<>();
        myList.add("shoe park");
        myList.add("shop");
        ap.setTypes(myList);
        Location loc = new Location();
        loc.setLat(-38.383494);
        loc.setLng(33.427362);
        ap.setLocation(loc);


        RestAssured.baseURI = "https://rahulshettyacademy.com";

        Response res = given().log().all().queryParam("key", "qaclick123")
                .body(ap)
                .when().post("/maps/api/place/add/json")
                .then().assertThat().statusCode(200).extract().response();

        String response = res.asPrettyString();
        System.out.println("**************  Tester  **************");
        System.out.println(response);
        System.out.println("**************  Tester  **************");
    }
}
