package stepDefinations;



import io.cucumber.java.Before;

import java.io.IOException;

public class Hooks {

   @Before("@DeletePlace")
    public void beforeScenario() throws IOException {

        StepDefination stepDefination = new StepDefination();

        if(StepDefination.place_id==null) {
            stepDefination.addPlacePayloadWith("Sri", "Telugu", "NZB");
            stepDefination.user_calls_with_post_http_request("AddPlaceAPI", "POST");
            stepDefination.verifyPlace_idCreatedMapsToUsing("Sri", "GetPlaceAPI");
        }
    }
}
