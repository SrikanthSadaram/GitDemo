package stepDefinations;

import io.cucumber.java.en.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import resources.ApiResource;
import resources.TestDataBuild;
import Utils.Utils;

import java.io.FileNotFoundException;
import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class StepDefination extends Utils {

    RequestSpecification request;
    Response res;
    static String place_id;
    TestDataBuild data = new TestDataBuild();

    @Given("Add Place Payload with {string} {string} {string}")
    public void addPlacePayloadWith(String name, String language, String address) throws IOException {
        request = given().spec(getRequestSpec()).body(data.addPlacePayload(name, language, address));
    }

    @When("User calls {string} with {string} http request")
    public void user_calls_with_post_http_request(String resource, String method) {

        ApiResource resourceAPI = ApiResource.valueOf(resource);
        System.out.println(resourceAPI.getResource());

        if(method.equalsIgnoreCase("POST")){
            res = request.when().post(resourceAPI.getResource());
        } else if (method.equalsIgnoreCase("GET")) {
            res = request.when().get(resourceAPI.getResource());
        } else if (method.equalsIgnoreCase("DELETE")) {
            res = request.when().delete(resourceAPI.getResource());
        }

    }

    @Then("the API call got Success with status code {int}")
    public void the_api_call_got_success_with_status_code(int statusCode) {
        res.then().spec(getResponseSpec()).extract().response();
       assertEquals(res.getStatusCode(), statusCode);
    }

    @Then("{string} in response body is {string}")
    public void in_response_body_is(String kayValue, String expectedValue) {
        assertEquals(getJsonPath(res, kayValue), expectedValue);
    }


    @And("verify place_id created maps to {string} using {string}")
    public void verifyPlace_idCreatedMapsToUsing(String expectedName, String resource) throws IOException {
        place_id = getJsonPath(res,"place_id");
        request = given().spec(getRequestSpec()).queryParam("place_id", place_id);
        user_calls_with_post_http_request(resource, "GET");
        String actualName = getJsonPath(res, "name");
        assertEquals(expectedName, actualName);
    }

    @Given("DeletePlace Payload")
    public void deletePlacePayload() throws IOException {
        request = given().spec(getRequestSpec()).body(data.deletePlacePayload(place_id));
    }
}
