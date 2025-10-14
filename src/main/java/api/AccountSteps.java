package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AccountSteps {

    @Step("Создание пользователя через API")
    public void register(Account user) {
        given()
                .baseUri(Endpoints.BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .post(Endpoints.REGISTER);
    }

    @Step("Авторизация через API")
    public Response login(Account user) {
        return given()
                .baseUri(Endpoints.BASE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .post(Endpoints.LOGIN);
    }

    @Step("Удаление пользователя через API")
    public void delete(String accessToken) {
        given()
                .baseUri(Endpoints.BASE_URL)
                .header("Authorization", accessToken)
                .delete(Endpoints.USER);
    }
}