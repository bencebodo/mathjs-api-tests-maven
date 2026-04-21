package operations;

import interfaces.ApiClient;
import interfaces.MathOperation;
import operations.Base.BaseOperations;
import io.restassured.response.Response;

public class Addition extends BaseOperations implements MathOperation {
    public Addition(ApiClient apiClient) {
        super(apiClient);
    }

    public Response calculate(String expression)
    {
        return apiClient.executePostRequestWithParameters("expr", expression);
    }
}
