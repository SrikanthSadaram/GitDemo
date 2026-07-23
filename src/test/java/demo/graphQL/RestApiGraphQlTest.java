package demo.graphQL;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class RestApiGraphQlTest {

    @Test
    public void graphQlTesting(){

        //GraphQL Query
        int characterID = 25760;
        String QueryResponse = given().log().all().header("Content-Type", "application/json")
                .body("{\"query\":\"query($characterId : Int!){\\n  character(characterId : $characterId) {\\n    name\\n    gender\\n    status\\n    id\\n  }\\n  location(locationId: 34384) {\\n    name\\n    dimension\\n  }\\n  episode(episodeId: 23269) {\\n    name\\n    air_date\\n  }\\n  characters(filters: {name: \\\"Robbin\\\"}) {\\n    info {\\n      count\\n    }\\n    result {\\n      name\\n      type\\n      episodes {\\n        air_date\\n      }\\n    }\\n  }\\n  episodes(filters: {episode: \\\"hulu\\\"}) {\\n    info {\\n      count\\n    }\\n    result {\\n      id\\n      name\\n      air_date\\n      episode\\n    }\\n  }\\n}\\n\",\"variables\":{\"characterId\":"+characterID+"}}")
                .when().post("https://rahulshettyacademy.com/gq/graphql")
                .then().extract().response().asString();

        System.out.println(QueryResponse);

        JsonPath js = new JsonPath(QueryResponse);
        String cName = js.getString("data.character.name");
        System.out.println("Character Name is : " + cName);
        Assert.assertEquals(cName, "Robbin");

        //GraphQL Mutation
        String locationName = "Dubai";
        String characterName = "Hero Sam";
        String episode = "Prime";
        String airDate = "2026-07-06";
        String mutationResponse = given().log().all().header("Content-Type", "application/json")
                .body("{\"query\":\"mutation($locationName : String!, $charactername : String!, $episodeName: String!, $airDate: String!) {\\n  createLocation(location: {name: $locationName, type: \\\"Asia\\\", dimension: \\\"432\\\"}) {\\n    id\\n  }\\n  \\n  createCharacter(character: {name: $charactername, type: \\\"Macho\\\", status: \\\"dead\\\", species: \\\"human\\\", gender: \\\"Male\\\", image:\\\"png\\\", originId: 34378, locationId: 34378}){\\n   id \\n  }\\n  \\n  createEpisode(episode : {name: $episodeName, air_date: $airDate, episode: \\\"2222\\\"}){\\n    id\\n  }\\n  \\n  deleteLocations(locationIds :[34380,34382] ){\\n    locationsDeleted\\n  }\\n  \\n}\\n\",\"variables\":{\"locationName\":\""+locationName+"\",\"charactername\":\""+characterName+"\",\"episodeName\":\""+episode+"\",\"airDate\":\""+airDate+"\"}}")
                .when().post("https://rahulshettyacademy.com/gq/graphql")
                .then().extract().response().asString();

        System.out.println(mutationResponse);
    }
}
