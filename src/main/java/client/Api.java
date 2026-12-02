package client;

import com.google.gson.Gson;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class Api {
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/api";
    private static final Gson GSON = new Gson();

    @Step("Создать пользователя через API")
    public static Response createUser(Client user) {
        return given()
                .header("Content-type", "application/json")
                .body(GSON.toJson(user))
                .when()
                .post(BASE_URL + "/auth/register");
    }

    @Step("Удалить пользователя через API")
    public static void deleteUser(String accessToken) {
        given()
                .header("Authorization", accessToken)
                .when()
                .delete(BASE_URL + "/auth/user");
    }

    @Step("Получить accessToken через API")
    public static String loginAndGetToken(Client user) {
        Response response = given()
                .header("Content-type", "application/json")
                .body(GSON.toJson(user))
                .when()
                .post(BASE_URL + "/auth/login");
        if (response.statusCode() != 200) {
            return null;
        }
        return response.jsonPath().getString("accessToken");
    }
}
