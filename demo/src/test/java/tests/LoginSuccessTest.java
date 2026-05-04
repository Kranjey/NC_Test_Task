package tests;

import org.junit.jupiter.api.Test;
import io.qameta.allure.*;
import io.restassured.response.Response;
import specs.APIResponse;

import static com.github.tomakehurst.wiremock.client.WireMock.*;


public class LoginSuccessTest extends BaseTest{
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
            .then().spec(APIResponse.successResponseSpec)
            .extract().response();
        attachRequestBody("token=" + token + "&action=LOGIN");
        attachResponseBody(response.getBody().asString());
        verify(postRequestedFor(urlEqualTo("/auth")));
    }
}
