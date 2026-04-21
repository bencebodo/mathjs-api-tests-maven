package operations;

import interfaces.ApiClient;
import interfaces.MathOperation;
import operations.Base.BaseOperations;
import io.restassured.response.Response;

public class SquareRoot extends BaseOperations implements MathOperation {
    public SquareRoot(ApiClient apiClient) {
        super(apiClient);
    }

    public Response calculate(String expression){
        return apiClient.executeGetRequestWithParameters("expr", expression);
    }
}
