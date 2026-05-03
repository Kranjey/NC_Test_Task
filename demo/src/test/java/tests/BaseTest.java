package demo.src.test.java.tests;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.qameta.allure.Attachment;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.jupiter.api.*;

import java.util.UUID;

import static com.github.tomakehurst.wiremock.client.WireMock.configureFor;
import static io.restassured.RestAssured.with;
import static org.hamcrest.Matchers.equalTo;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BaseTest {

    protected static WireMockServer wireMockServer;
    
    protected static final int APP_PORT = 8080;
    protected static final int MOCK_PORT = 8888;
    protected static final String API_KEY = "qazWSXedc";
    
    // Уникальный токен для каждого теста (изоляция при параллельном запуске)
    protected String getUniqueToken() {
        return UUID.randomUUID().toString().replace("-", "").toUpperCase();
    }

    protected static RequestSpecification requestSpec;
    protected static ResponseSpecification successResponseSpec;
    protected static ResponseSpecification error400ResponseSpec;
    protected static ResponseSpecification error403ResponseSpec;

    @BeforeAll
    static void setUpAll() {
        wireMockServer = new WireMockServer(MOCK_PORT);
        wireMockServer.start();
        configureFor("localhost", MOCK_PORT);
        
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = APP_PORT;
        
        requestSpec = new RequestSpecBuilder()
                .setBaseUri("http://localhost")
                .setPort(APP_PORT)
                .addHeader("X-Api-Key", API_KEY)
                .addHeader("Accept", "application/json")
                .setContentType("application/x-www-form-urlencoded")
                .log(LogDetail.ALL)
                .build();
        
        successResponseSpec = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectBody("result", equalTo("OK"))
                .log(LogDetail.ALL)
                .build();
        
        error400ResponseSpec = new ResponseSpecBuilder()
                .expectStatusCode(400)
                .expectBody("result", equalTo("ERROR"))
                .log(LogDetail.ALL)
                .build();
        
        error403ResponseSpec = new ResponseSpecBuilder()
                .expectStatusCode(403)
                .expectBody("result", equalTo("ERROR"))
                .log(LogDetail.ALL)
                .build();
                
    }

    @AfterAll
    static void tearDownAll() {
        if (wireMockServer != null) wireMockServer.stop();
    }

    @BeforeEach
    void resetWireMock() {
        wireMockServer.resetAll();
    }

    @Attachment(value = "Тело запроса", type = "text/plain")
    protected String attachRequestBody(String body) { return body; }

    @Attachment(value = "Тело ответа", type = "application/json")
    protected String attachResponseBody(String body) { return body; }
    
    protected RequestSpecification givenWithSpec() {
        return with().spec(requestSpec);
    }
}