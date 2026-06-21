package specs;

import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class Specifications {

    private static final String API_KEY = "reqres_37b6f43c8404431db16760cec438f8b7";

    public static RequestSpecification requestSpec() {
        return given()
                .header("x-api-key", API_KEY)
                .contentType("application/json")
                .log().uri();
    }
}
