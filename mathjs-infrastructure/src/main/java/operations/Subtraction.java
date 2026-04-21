package operations;

import interfaces.ApiClient;
import interfaces.MathOperation;
import operations.Base.BaseOperations;
import io.restassured.response.Response;

public class Subtraction extends BaseOperations implements MathOperation {
    public Subtraction(ApiClient apiClient) {
        super(apiClient);
    }

    public Response calculate(String expression){
        return apiClient.executePostRequestWithParameters("expr", expression);
    }
}
