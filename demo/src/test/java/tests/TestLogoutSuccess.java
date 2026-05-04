package tests;

import org.junit.jupiter.api.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import specs.APIResponse;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class TestLogoutSuccess extends BaseTest{

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Завершение сессии")
    @Description("Проверка действия LOGOUT")
    void testLogoutSuccess() {
        String token = getUniqueToken();
        stubFor(post(urlEqualTo("/auth")).willReturn(aResponse().withStatus(200)));
        givenWithSpec().formParam("token", token).formParam("action", "LOGIN")
                .when().post("/endpoint").then().spec(APIResponse.successResponseSpec);
        Response response = givenWithSpec()
                .formParam("token", token).formParam("action", "LOGOUT")
            .when().post("/endpoint")
            .then().spec(APIResponse.successResponseSpec).extract().response();
            
        attachResponseBody(response.getBody().asString());
    }
}
