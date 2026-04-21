package interfaces;


import io.restassured.response.Response;

public interface ApiClient {
    Response executeGetRequestWithParameters(String parameterName, String parameterValue);

    Response executePostRequestWithParameters(String parameterName, String parameterValue);

}
