package tests;

import base.ApiBaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ApiWait;
import utils.ConfigReader;
import utils.RawHttp;

import java.time.Duration;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserTest extends ApiBaseTest {

    private final String baseUrl = ConfigReader.get("baseUrl");

    @Test(description = "GET /users - siyahı array formatındadır və hər elementdə lazımi sahələr var")
    public void test01_getAllUsers_returnsListWithRequiredFields() {
        given()
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .body("$", not(empty()))
                .body("[0].id", notNullValue())
                .body("[0].name", notNullValue())
                .body("[0].email", notNullValue())
                .body("[0].role", notNullValue())
                .body("[0].createdAt", notNullValue());
    }

    @Test(description = "GET /users/:id - mövcud istifadəçi siyahıdakı məlumatla üst-üstə düşür")
    public void test02_getUserById_existingUser_returnsMatchingData() {
        Response listResponse = given().when().get("/users");
        listResponse.then().statusCode(200);

        String id = listResponse.jsonPath().getString("[0].id");
        String expectedName = listResponse.jsonPath().getString("[0].name");
        String expectedEmail = listResponse.jsonPath().getString("[0].email");

        given()
                .pathParam("id", id)
                .when()
                .get("/users/{id}")
                .then()
                .statusCode(200)
                .body("id", equalTo(id))
                .body("name", equalTo(expectedName))
                .body("email", equalTo(expectedEmail));
    }

    @Test(description = "GET /users/:id - mövcud olmayan id üçün 404 və xəta mesajı qaytarılır")
    public void test03_getUserById_nonExistingUser_returns404() {
        RawHttp.RawResponse response = RawHttp.get(baseUrl + "/users/does-not-exist-999");

        Assert.assertEquals(response.statusCode(), 404, "Status kod 404 gözlənilirdi");
        Assert.assertTrue(response.body().contains("İstifadəçi tapılmadı"),
                "Xəta mesajı gözlənilən mətni ehtiva etmir. Body: " + response.body());
    }

    @Test(description = "POST /users - düzgün datayla istifadəçi yaradılır, cavab göndərilən data ilə uyğundur")
    public void test04_createUser_withValidData_returnsCreatedUser() {
        String uniqueEmail = "qa_" + System.currentTimeMillis() + "@test.com";

        given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body("{\"name\":\"QA Yaradilan Istifadeci\",\"email\":\"" + uniqueEmail + "\"}")
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("name", equalTo("QA Yaradilan Istifadeci"))
                .body("email", equalTo(uniqueEmail))
                .body("role", equalTo("user"));
    }

    @Test(description = "POST /users - tələb olunan sahə (email) buraxılanda 400 qaytarılır")
    public void test05_createUser_missingRequiredField_returns400() {
        given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body("{\"name\":\"Email Olmadan\"}")
                .when()
                .post("/users")
                .then()
                .statusCode(400)
                .body("error", equalTo("Ad və email tələb olunur"));
    }

    @Test(description = "PUT /users/:id - yeniləmə server tərəfdə tətbiq olunur (GET ilə təsdiqlənir)")
    public void test06_updateUser_existingUser_appliesChanges() {
        String uniqueEmail = "update_" + System.currentTimeMillis() + "@test.com";

        Response createResponse = given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body("{\"name\":\"Update Me\",\"email\":\"" + uniqueEmail + "\"}")
                .when()
                .post("/users");

        createResponse.then().statusCode(201);
        String createdId = createResponse.jsonPath().getString("id");

        String updatedName = "Updated Name";

        given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .pathParam("id", createdId)
                .body("{\"name\":\"" + updatedName + "\",\"email\":\"" + uniqueEmail + "\"}")
                .when()
                .put("/users/{id}")
                .then()
                .statusCode(200);

        Response finalResponse = ApiWait.until(
                () -> given().pathParam("id", createdId).when().get("/users/{id}"),
                response -> updatedName.equals(response.jsonPath().getString("name")),
                Duration.ofSeconds(5)
        );

        Assert.assertEquals(finalResponse.jsonPath().getString("name"), updatedName,
                "Yeniləmə 5 saniyə ərzində server tərəfdə görünmədi");
    }

    @Test(description = "PUT /users/:id - mövcud olmayan id yenilənməyə cəhd edilir")
    public void test07_updateUser_nonExistingUser_returnsError() {
        RawHttp.RawResponse response = RawHttp.put(
                baseUrl + "/users/does-not-exist-999",
                token,
                "{\"name\":\"Ghost Update\",\"email\":\"ghost@test.com\"}"
        );

        System.out.println("PUT nonexisting id -> status: " + response.statusCode()
                + ", body: " + response.body());

        Assert.assertEquals(response.statusCode(), 404, "Status kod 404 gözlənilirdi");
    }

    @Test(description = "DELETE /users/:id - istifadəçi silinir")
    public void test08_deleteUser_existingUser_removesUser() {
        String uniqueEmail = "delete_" + System.currentTimeMillis() + "@test.com";

        Response createResponse = given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body("{\"name\":\"Delete Me\",\"email\":\"" + uniqueEmail + "\"}")
                .when()
                .post("/users");

        createResponse.then().statusCode(201);
        String createdId = createResponse.jsonPath().getString("id");

        given()
                .header("Authorization", "Bearer " + token)
                .pathParam("id", createdId)
                .when()
                .delete("/users/{id}")
                .then()
                .statusCode(anyOf(is(200), is(204)));
    }

    @Test(description = "DELETE /users/:id - silinmiş id yenidən GET ilə çağırılanda artıq mövcud olmur")
    public void test09_deleteUser_thenGet_returns404() {
        String uniqueEmail = "ghost_" + System.currentTimeMillis() + "@test.com";

        Response createResponse = given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body("{\"name\":\"Ghost User\",\"email\":\"" + uniqueEmail + "\"}")
                .when()
                .post("/users");

        createResponse.then().statusCode(201);
        String createdId = createResponse.jsonPath().getString("id");

        given()
                .header("Authorization", "Bearer " + token)
                .pathParam("id", createdId)
                .when()
                .delete("/users/{id}")
                .then()
                .statusCode(anyOf(is(200), is(204)));

        String checkUrl = baseUrl + "/users/" + createdId;
        RawHttp.RawResponse finalResponse = ApiWait.until(
                () -> RawHttp.get(checkUrl),
                response -> response.statusCode() == 404,
                Duration.ofSeconds(15)
        );

        Assert.assertEquals(finalResponse.statusCode(), 404,
                "Silinmiş istifadəçi 5 saniyə ərzində 404 qaytarmadı");
    }

    @Test(description = "End-to-end: yarat -> GET ilə yoxla -> yenilə -> yenidən yoxla -> sil -> silindiyini təsdiqlə")
    public void test10_endToEndUserLifecycle() {
        String uniqueEmail = "e2e_" + System.currentTimeMillis() + "@test.com";

        Response createResponse = given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body("{\"name\":\"E2E User\",\"email\":\"" + uniqueEmail + "\"}")
                .when()
                .post("/users");

        createResponse.then().statusCode(201);
        String userId = createResponse.jsonPath().getString("id");

        given()
                .pathParam("id", userId)
                .when()
                .get("/users/{id}")
                .then()
                .statusCode(200)
                .body("name", equalTo("E2E User"))
                .body("email", equalTo(uniqueEmail));

        String updatedName = "E2E User Updated";
        given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .pathParam("id", userId)
                .body("{\"name\":\"" + updatedName + "\",\"email\":\"" + uniqueEmail + "\"}")
                .when()
                .put("/users/{id}")
                .then()
                .statusCode(200);

        Response afterUpdate = ApiWait.until(
                () -> given().pathParam("id", userId).when().get("/users/{id}"),
                response -> updatedName.equals(response.jsonPath().getString("name")),
                Duration.ofSeconds(5)
        );
        Assert.assertEquals(afterUpdate.jsonPath().getString("name"), updatedName);

        given()
                .header("Authorization", "Bearer " + token)
                .pathParam("id", userId)
                .when()
                .delete("/users/{id}")
                .then()
                .statusCode(anyOf(is(200), is(204)));

        String checkUrl = baseUrl + "/users/" + userId;
        RawHttp.RawResponse afterDelete = ApiWait.until(
                () -> RawHttp.get(checkUrl),
                response -> response.statusCode() == 404,
                Duration.ofSeconds(5)
        );
        Assert.assertEquals(afterDelete.statusCode(), 404);
    }
}