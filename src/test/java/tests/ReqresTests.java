package tests;


import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import models.LoginRequest;
import models.LoginResponse;
import org.junit.jupiter.api.Test;
import specs.Specifications;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

public class ReqresTests {

    // GET-тесты

    @Step("Получить пользователя с ID {id}")
    @Test
    void getSingleUserTest(){
        given(Specifications.requestSpec())
                .filter(new AllureRestAssured())
        .when()
                .get("https://reqres.in/api/users/2")
        .then()
                .statusCode(200)
                .body("data.first_name", is("Janet"));
    }

    @Step("Получить список пользователей (страница {page})")
    @Test
    void getUserListTest(){
        given(Specifications.requestSpec())
                .filter(new AllureRestAssured())
        .when()
                .get("https://reqres.in/api/users?page=2")
        .then()
                .statusCode(200)
                .body("page", is(2))
                .body("total", is(12))
                .body("data.size()", is(6));
    }

    @Step("Проверить, что пользователь с ID {id} не найден")
    @Test
    void getUserNotFoundTest(){
        given(Specifications.requestSpec())
                .filter(new AllureRestAssured())
                .when()
                .get("https://reqres.in/api/users/9999")
                .then()
                .statusCode(404);
    }

    // POST-тесты

    @Step("Создать нового пользователя с именем {name}")
    @Test
    void createUserTest(){
        String userData = """
                {
                    "name": "Raphael",
                    "job": "Fullstack QA"
                }
                """;

        given(Specifications.requestSpec())
        .filter(new AllureRestAssured())
                .body(userData)
        .when()
                .post("https://reqres.in/api/users")
        .then()
                .statusCode(201)
                .body("name", is("Raphael"))
                .body("job", is("Fullstack QA"))
                .body("id", notNullValue());
    }

    @Step("Логин с email: {request.email}")
    @Test
    void loginSuccessfulTest(){
        LoginRequest request = new LoginRequest();
            request.setEmail("eve.holt@reqres.in");
            request.setPassword("cityslicka");

            LoginResponse response = given(Specifications.requestSpec())
                    .filter(new AllureRestAssured())
                    .body(request)
            .when()
                    .post("https://reqres.in/api/login")
            .then()
                    .statusCode(200)
                    .extract()
                    .as(LoginResponse.class);

                System.out.println("Token: " + response.getToken());
    }

    @Step("Попытка логина без пароля (email: {request.email})")
    @Test
    void loginUnsuccessfulTest(){
        LoginRequest request = new LoginRequest();
        request.setEmail("peter@klaven");

        given(Specifications.requestSpec())
            .filter(new AllureRestAssured())
                .body(request)
            .when()
                .post("https://reqres.in/api/login")
            .then()
                .statusCode(400)
                .body("error", is("Missing password"));
    }

    // PUT-тесты
    
    @Step("Обновить пользователя с ID {id}")
    @Test
    void updateUserTest() {
        String updateData = """
                {
                    "name": "Raphael Updated",
                    "job": "Senior QA Engineer"
                }
                """;

        given(Specifications.requestSpec())
                .filter(new AllureRestAssured())
                .body(updateData)
                .when()
                .put("https://reqres.in/api/users/2")
                .then()
                .statusCode(200)
                .body("name", is("Raphael Updated"))
                .body("job", is("Senior QA Engineer"))
                .body("updatedAt", notNullValue());
    }

    // DELETE-тесты
    
    @Step("Удалить пользователя с ID {id}")
    @Test
    void deleteUserTest() {
        given(Specifications.requestSpec())
                .filter(new AllureRestAssured())
                .when()
                .delete("https://reqres.in/api/users/2")
                .then()
                .statusCode(204);
    }
}
