package base;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;

public class ApiBaseTest {

    protected static String token;

    @BeforeClass
    public void setUpApi() {
        RestAssured.baseURI = ConfigReader.get("baseUrl");
        RestAssured.defaultParser = io.restassured.parsing.Parser.JSON;
        token = login();
    }

    private String login() {
        String email = ConfigReader.get("loginEmail");
        String password = ConfigReader.get("loginPassword");

        Response response = given()
                .contentType("application/json")
                .body("{\"email\":\"" + email + "\",\"password\":\"" + password + "\"}")
                .when()
                .post("/auth/login");

        response.then().statusCode(200);
        return response.jsonPath().getString("token");
    }
}