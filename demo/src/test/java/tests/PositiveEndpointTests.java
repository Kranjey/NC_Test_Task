package demo.src.test.java.tests;

import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.hamcrest.Matchers.equalTo;

public class PositiveEndpointTests extends BaseTest{

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Аутентификация")
    @Description("Проверка успешной регистрации токена через действие LOGIN")
    @Link(name = "Требование AUTH-001", url = "#")
    void testLoginSuccess() {
        String token = getUniqueToken();
        stubFor(post(urlEqualTo("/auth")).willReturn(aResponse().withStatus(200)));
        Response response = givenWithSpec()
                .formParam("token", token)
                .formParam("action", "LOGIN")
            .when().post("/endpoint")
            .then().spec(successResponseSpec)
            .extract().response();
        attachRequestBody("token=" + token + "&action=LOGIN");
        attachResponseBody(response.getBody().asString());
        verify(postRequestedFor(urlEqualTo("/auth")));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Выполнение действий")
    @Description("Действие ACTION доступно только после успешного LOGIN")
    void testActionAfterLogin() {
        String token = getUniqueToken();
        stubFor(post(urlEqualTo("/auth")).willReturn(aResponse().withStatus(200)));
        givenWithSpec().formParam("token", token).formParam("action", "LOGIN")
                .when().post("/endpoint").then().spec(successResponseSpec);
        stubFor(post(urlEqualTo("/doAction")).willReturn(aResponse().withStatus(200)));
        Response response = givenWithSpec()
                .formParam("token", token).formParam("action", "ACTION")
            .when().post("/endpoint")
            .then().spec(successResponseSpec).extract().response();

        verify(postRequestedFor(urlEqualTo("/doAction")));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Завершение сессии")
    @Description("Проверка действия LOGOUT")
    void testLogoutSuccess() {
        String token = getUniqueToken();
        stubFor(post(urlEqualTo("/auth")).willReturn(aResponse().withStatus(200)));
        givenWithSpec().formParam("token", token).formParam("action", "LOGIN")
                .when().post("/endpoint").then().spec(successResponseSpec);
        Response response = givenWithSpec()
                .formParam("token", token).formParam("action", "LOGOUT")
            .when().post("/endpoint")
            .then().spec(successResponseSpec).extract().response();
            
        attachResponseBody(response.getBody().asString());
    }
}
