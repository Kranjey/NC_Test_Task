package tests;

import org.junit.jupiter.api.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TestMissingApiKey extends BaseTest{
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
