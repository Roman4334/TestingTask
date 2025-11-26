package company.api.specification;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import company.api.configuration.Config;

import java.util.List;

public class Specification {
    private static Specification spec;

    private Specification() {}

    public static Specification getSpec() {
        if (spec == null) {
            spec = new Specification();
        }
        return spec;
    }

    public RequestSpecBuilder getReqBuilder() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        RequestSpecBuilder reqBuilder = new RequestSpecBuilder();
        reqBuilder.setBaseUri("https://" + Config.getProperty("host") + "/api").build();
        reqBuilder.setContentType(ContentType.JSON);
        reqBuilder.setAccept(ContentType.JSON);
        reqBuilder.addFilters(List.of(new RequestLoggingFilter(), new ResponseLoggingFilter()));
        return reqBuilder;
    }

    public RequestSpecification getBaseSpec() {
        return getReqBuilder().build();
    }

    public RequestSpecification getAuthSpec(String token) {
        return getReqBuilder()
                .addHeader("Authorization", "Bearer " + token)
                .build();
    }
}
