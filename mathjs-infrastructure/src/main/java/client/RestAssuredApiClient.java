package client;

import client.Config.ApiConfig;
import interfaces.ApiClient;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

public class RestAssuredApiClient implements ApiClient {
    public RestAssuredApiClient() {
        RestAssured.baseURI = ApiConfig.BASEURL;
    }

    @Override
    public Response executeGetRequestWithParameters(String parameterName, String parameterValue){
        return RestAssured
                .given()
                    .headers(ApiConfig.HEADERS)
                    .queryParam(parameterName, parameterValue)
                .when()
                    .get(ApiConfig.ENDPOINT)
                .then()
                    .extract()
                        .response();
    }

    @Override
    public Response executePostRequestWithParameters(String parameterName, String parameterValue){
        Map<String, String> jsonBody = Map.of(parameterName, parameterValue);
        return RestAssured
                .given()
                    .headers(ApiConfig.HEADERS)
                    .body(jsonBody)
                .when()
                    .post(ApiConfig.ENDPOINT)
                .then()
                    .extract()
                        .response();
    }
}
