package demo;

import io.restassured.path.json.JsonPath;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class OAuthTest {

    @Test
    public void OAuth2_O_Test() throws InterruptedException {

       /* WebDriver driver = new ChromeDriver();
        driver.get("https://accounts.google.com/o/oauth2/v2/auth?scope=https://www.googleapis.com/auth/userinfo.email&auth_url=https://accounts.google.com/o/oauth2/v2/auth&client_id=692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com&response_type=code&redirect_uri=https://rahulshettyacademy.com/getCourse.php&state=tester");
        driver.findElement(By.xpath("//input[@aria-label='Email or phone']")).sendKeys("Tester@gmail.com");
        driver.findElement(By.xpath("//input[@aria-label='Email or phone']")).sendKeys(Keys.ENTER);
        //driver.findElement(By.xpath("//span[text()='Next']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("password@123");
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys(Keys.ENTER);
        Thread.sleep(5000);
        String url = driver.getCurrentUrl();*/
        String url = "https://rahulshettyacademy.com/getCourse.php?state=tester&iss=https%3A%2F%2Faccounts.google.com&code=4%2F0AXEQxIA66sUYcTkiPKaFiVQBsWLrUmn12DUHVAAk0mHBd5k2sZ5NgltNu6cjtVt7ceqr-A&scope=email+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email+openid&authuser=0&prompt=consent";
       String partialCode = url.split("code=")[1];
       String code = partialCode.split("&scope")[0];
       System.out.println("Code is : " + code);

        String accessTokeResponse = given().urlEncodingEnabled(false)
                .queryParams("code",code)
                .queryParam("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .queryParam("client_secret","erZOWM9g3UtwNRj340YYaK_W")
                .queryParam("redirect_uri","https://rahulshettyacademy.com/getCourse.php")
                .queryParam("grant_type","authorization_code")
                .when().post("https://www.googleapis.com/oauth2/v4/token")
                .asString();
        JsonPath js = new JsonPath(accessTokeResponse);
        String accessToken = js.getString("access_token");

        String response = given().queryParam("access_token", accessToken)
                .when().log().all()
                .get("https://rahulshettyacademy.com/getCourse.php").asString();
        System.out.println(response);
    }
}
