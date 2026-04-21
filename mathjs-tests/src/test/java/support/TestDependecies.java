package support;

import client.RestAssuredApiClient;
import interfaces.ApiClient;
import interfaces.MathService;
import service.MathJsService;

public final class TestDependecies {

    private static ApiClient apiClientInstance;
    private static MathService mathServiceInstance;

    private TestDependecies() {}

    public static ApiClient getApiClient() {
        if (apiClientInstance == null) {
            apiClientInstance = new RestAssuredApiClient();
        }
        return apiClientInstance;
    }

    public static MathService getMathService() {
        if (mathServiceInstance == null) {
            mathServiceInstance = new MathJsService(getApiClient());
        }
        return mathServiceInstance;
    }

    public static void reset(){
        apiClientInstance = null;
        mathServiceInstance = null;
    }
}
