package tests;

import org.junit.jupiter.api.Test;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import specs.APIResponse;

public class ActionWithoutLoginFailsTest extends BaseTest{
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
        .then().spec(APIResponse.error403ResponseSpec);
    }
}
