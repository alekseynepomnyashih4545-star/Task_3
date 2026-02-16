package pages;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {

    static {
        RestAssured.baseURI = "https://stellarburgers.education-services.ru/api";
    }

    @Step("Создание пользователя")
    public Response createUser(User user) {
        return given()
                .contentType(ContentType.JSON)
                .body("{ \"email\": \"" + user.getEmail() + "\", \"password\": \"" + user.getPassword() + "\", \"name\": \"" + user.getName() + "\" }")
                .post("/auth/register");
    }

    @Step("Авторизация пользователя")
    public Response loginUser(User user) {
        return given()
                .contentType(ContentType.JSON)
                .body("{ \"email\": \"" + user.getEmail() + "\", \"password\": \"" + user.getPassword() + "\" }")
                .post("/auth/login");
    }

    @Step("Удаление пользователя")
    public Response deleteUser(String userId) {
        return given().delete("/auth/user/" + userId);
    }

    // Метод для парсинга токена из ответа
    public String extractAndFormatToken(Response response) {
        String token = response.jsonPath().getString("accessToken");
        return token != null ? token.replace("Bearer ", "") : "";
    }
}