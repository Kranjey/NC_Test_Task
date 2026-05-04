package specs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.ResponseSpecification;

public class APIResponse {

    public static ResponseSpecification successResponseSpec = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .log(LogDetail.ALL)
                .build();
        
    public static ResponseSpecification error400ResponseSpec = new ResponseSpecBuilder()
                .expectStatusCode(400)
                .log(LogDetail.ALL)
                .build();
        
        public static ResponseSpecification error403ResponseSpec = new ResponseSpecBuilder()
                .expectStatusCode(403)
                .log(LogDetail.ALL)
                .build();
    
}
