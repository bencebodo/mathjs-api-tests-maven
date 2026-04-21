package operations.Base;

import interfaces.ApiClient;

public abstract class BaseOperations {
    protected ApiClient apiClient;

    public BaseOperations(ApiClient apiClient) {
        this.apiClient = apiClient;
    }
}
