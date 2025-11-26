package company.api.services;

import company.api.models.BaseModel;
import company.api.specification.Specification;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.List;
import java.util.Map;

public abstract class BaseApiClient {
    private final RequestSpecification spec;

    protected BaseApiClient(String basePath, RequestSpecification specification) {
        this.spec = specification.basePath(basePath);
    }

    protected BaseApiClient(String basePath) {
        this.spec = Specification.getSpec().getBaseSpec().basePath(basePath);
    }
    
    protected RequestSpecification givenBase() {
        return RestAssured.given().spec(spec);
    }
    
    protected Response get(String path) {
        return givenBase()
                .when()
                .get(path);
    }

    protected Response get(String path, Map<String, ?> queryParams) {
        return givenBase()
                .queryParams(queryParams)
                .when()
                .get(path);
    }

    protected <M extends BaseModel> Response post(String path, M body) {
        return givenBase()
                .body(body)
                .when()
                .post(path);
    }

    protected Response delete(String path) {
        return givenBase()
                .when()
                .delete(path);
    }

    protected <T> List<T> getAndExtractList(String path, Class<T> responseClass, int statusCodeExpected) {
        return get(path)
                .then()
                .statusCode(statusCodeExpected)
                .extract()
                .jsonPath()
                .getList("", responseClass);
    }

    protected <T, M extends BaseModel> T postAndExtract(String path, M body, Class<T> responseClass, int statusCodeExpected) {
        return post(path, body)
                .then()
                .statusCode(statusCodeExpected)
                .extract()
                .as(responseClass);
    }
}

