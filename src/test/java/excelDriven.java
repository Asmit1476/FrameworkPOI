import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.apache.commons.lang3.builder.ToStringExclude;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class excelDriven {
    @Test
    public void addBook(){

         RestAssured.baseURI = "https://rahulshettyacademy.com";
         String resp = given()
                 .header("Content-Type","application/json")
                 .body("{\n" +
                         "\n" +
                         "\"name\":\"Learn Appium Automation with Java\",\n" +
                         "\"isbn\":\"bcd\",\n" +
                         "\"aisle\":\"227\",\n" +
                         "\"author\":\"John foe\"\n" +
                         "}")
                 .when()
                 .post("/Library/Addbook.php")
                 .then().assertThat().statusCode(200)
                 .extract().response().asString();

        JsonPath js = new JsonPath(resp);
        String id = js.get("ID");
        System.out.println(id);


    }
}

