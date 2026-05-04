package tests;

import org.junit.jupiter.api.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import specs.APIResponse;
import static org.hamcrest.Matchers.equalTo;
import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class InvalidTokenFormatTest extends BaseTest{
    @Test
    @Severity(SeverityLevel.MINOR)
    @Story("Валидация данных")
    @Description("Токен неверного формата отклоняется")
    void testInvalidTokenFormat() {
        givenWithSpec()
            .formParam("token", "short")
            .formParam("action", "LOGIN")
        .when().post("/endpoint")
        .then().spec(APIResponse.error400ResponseSpec)
        .body("message", equalTo("token: должно соответствовать \"^[0-9A-F]{32}$\""));
    }
}
