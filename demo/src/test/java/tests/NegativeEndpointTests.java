package demo.src.test.java.tests;

import io.qameta.allure.*;
import io.restassured.response.Response;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.hamcrest.Matchers.equalTo;

@Epic("Тестирование веб-сервиса AQA")
@Feature("Эндпоинт /endpoint")
public class NegativeEndpointTests extends BaseTest {

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Безопасность")
    @Description("ACTION без предварительного LOGIN возвращает ошибку")
    void testActionWithoutLoginFails() {
        String token = getUniqueToken();
        stubFor(post(urlEqualTo("/doAction")).willReturn(aResponse().withStatus(200)));
        givenWithSpec()
            .formParam("token", token).formParam("action", "ACTION")
        .when().post("/endpoint")
        .then().spec(error403ResponseSpec);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @Story("Валидация данных")
    @Description("Токен неверного формата отклоняется")
    void testInvalidTokenFormat() {
        givenWithSpec()
            .formParam("token", "short")
            .formParam("action", "LOGIN")
        .when().post("/endpoint")
        .then().spec(error400ResponseSpec)
        .body("message", equalTo("token: должно соответствовать \"^[0-9A-F]{32}$\""));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Безопасность")
    @Description("Запрос без API-ключа отклоняется с кодом 401")
    void testMissingApiKey() {
        Response response = RestAssured.given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("token", "")
                .formParam("action", "LOGIN")
            .when()
                .post("/endpoint")
            .then()
                .extract().response();
        response.then().statusCode(401);
    }
}