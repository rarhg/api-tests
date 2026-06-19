package tests;


import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

public class ReqresTests {

    private static final String API_KEY = "reqres_37b6f43c8404431db16760cec438f8b7";

    @Test
    void getSingleUserTest(){
        given()
                .log().uri()
                .header("x-api-key", API_KEY)
        .when()
                .get("https://reqres.in/api/users/2")
        .then()
                .statusCode(200)
                .body("data.first_name", is("Janet"));
    }

    @Test
    void getUsersListTest(){
        given()
                .log().uri()
                .header("x-api-key", API_KEY)
        .when()
                .get("https://reqres.in/api/users?page=2")
        .then()
                .statusCode(200)
                .body("page", is(2))
                .body("total", is(12))
                .body("data.size()", is(6));
    }

    @Test
    void getUserNotFoundTest() {
        given()
                .log().uri()
                .header("x-api-key", API_KEY)
        .when()
                .get("https://reqres.in/api/users/9999")
        .then()
                .statusCode(404);
    }

    @Test
    void createUserTest(){
        String userData = """
                {
                    "name": "Raphael",
                    "job": "Fullstack QA"
                }
                """;

        given()
                .log().uri()
                .header("x-api-key", API_KEY)
                .body(userData)
                .contentType("application/json")
        .when()
                .post("https://reqres.in/api/users")
        .then()
                .statusCode(201)
                .body("name", is("Raphael"))
                .body("job", is("Fullstack QA"))
                .body("id", notNullValue());
    }

    @Test
    void updateUserTest(){
        String updateData = """
                {
                    "name": "Raphael Updated",
                    "job": "Senior QA Engineer"
                }
                """;

        given()
                .log().uri()
                .header("x-api-key", API_KEY)
                .contentType("application/json")
                .body(updateData)
        .when()
                .put("https://reqres.in/api/users/2")
        .then()
                .statusCode(200)
                .body("name", is("Raphael Updated"))
                .body("job", is("Senior QA Engineer"))
                .body("updatedAt", notNullValue());
    }

    @Test
    void deleteUserTest(){
        given()
                .log().uri()
                .header("x-api-key", API_KEY)
        .when()
                .delete("https://reqres.in/api/users/2")
        .then()
                .statusCode(204);
    }
}