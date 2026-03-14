package client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.User;
import static io.restassured.RestAssured.given;

public class UserApiClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String LOGIN_PATH = "/api/auth/login";
    private static final String USER_PATH = "/api/auth/user";

    @Step("Создание пользователя через API")
    public Response createUser(User user) {
        return given()
                .header("Content-type", "application/json")
                .baseUri(BASE_URL)
                .body(user)
                .when().post(REGISTER_PATH);
    }

    @Step("Удаление пользователя через API")
    public void deleteUser(String accessToken) {
        given()
                .header("Content-type", "application/json")
                .header("Authorization", accessToken)
                .baseUri(BASE_URL)
                .when().delete(USER_PATH);
    }

    @Step("Получение токена пользователя")
    public String getToken(User user) {
        Response response = given()
                .header("Content-type", "application/json")
                .baseUri(BASE_URL)
                .body(user)
                .when().post(LOGIN_PATH);

        response.then().statusCode(200);
        return response.jsonPath().getString("accessToken");
    }
}