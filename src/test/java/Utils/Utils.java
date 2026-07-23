package Utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.*;
import java.util.Properties;

public class Utils {

    public static RequestSpecification req;
    public RequestSpecification getRequestSpec() throws IOException {


/*
        String fileName = "logs/API_Log_" +
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".txt";
*/
    if(req==null) {
        //PrintStream log = new PrintStream(new FileOutputStream(fileName));
        PrintStream log = new PrintStream(new FileOutputStream("logs/logging.txt"));
        req = new RequestSpecBuilder().setBaseUri(getGlobalValue("baseUrl"))
                .setContentType(ContentType.JSON)
                .addFilter(RequestLoggingFilter.logRequestTo(log))
                .addFilter(ResponseLoggingFilter.logResponseTo(log))
                .addQueryParam("key", "qaclick123")
                .build();
        return req;
    }
    return req;
    }

    public ResponseSpecification getResponseSpec(){

        return new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .expectStatusCode(200)
                .build();
    }

    public static String getGlobalValue(String key) throws IOException {
        String filePath = System.getProperty("user.dir")
                + "/src/test/java/resources/global.properties";
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(new File(filePath));
       // FileInputStream fis = new FileInputStream(filePath);
        prop.load(fis);
        return prop.getProperty(key);

    }

    public String getJsonPath(Response response, String key){
        String resp = response.asString();
        JsonPath js = new JsonPath(resp);
        return js.get(key).toString();

    }
}
