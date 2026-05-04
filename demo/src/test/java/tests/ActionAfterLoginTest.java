package tests;

import org.junit.jupiter.api.Test;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import specs.APIResponse;

public class ActionAfterLoginTest extends BaseTest{
    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Выполнение действий")
    @Description("Действие ACTION доступно только после успешного LOGIN")
    void testActionAfterLogin() {
        String token = getUniqueToken();
        stubFor(post(urlEqualTo("/auth")).willReturn(aResponse().withStatus(200)));
        givenWithSpec().formParam("token", token).formParam("action", "LOGIN")
                .when().post("/endpoint").then().spec(APIResponse.successResponseSpec);
        stubFor(post(urlEqualTo("/doAction")).willReturn(aResponse().withStatus(200)));
        Response response = givenWithSpec()
                .formParam("token", token).formParam("action", "ACTION")
            .when().post("/endpoint")
            .then().spec(APIResponse.successResponseSpec).extract().response();

        verify(postRequestedFor(urlEqualTo("/doAction")));
    }
}
