package specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;
import tests.BaseTest;

public class APIRequest extends BaseTest{

    public static RequestSpecification requestSpec = new RequestSpecBuilder()
                .setBaseUri("http://localhost")
                .setPort(APP_PORT)
                .addHeader("X-Api-Key", API_KEY)
                .addHeader("Accept", "application/json")
                .setContentType("application/x-www-form-urlencoded")
                .log(LogDetail.ALL)
                .build();
}
