package service;

import interfaces.ApiClient;
import interfaces.MathOperation;
import interfaces.MathService;
import types.OperationType;
import models.MathOperationResult;
import operations.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Map;

public class MathJsService implements MathService {
    private static final Logger logger = LoggerFactory.getLogger(MathService.class);
    private final Map<OperationType, MathOperation> strategies;
    private final ApiClient apiClient;
    private final ObjectMapper objectMapper;

    public MathJsService(ApiClient apiClient) {
        this.apiClient = apiClient;
        this.objectMapper = new ObjectMapper();
        this.strategies = Map.of(
                OperationType.ADD, new Addition(this.apiClient),
                OperationType.DIVIDE, new Division(this.apiClient),
                OperationType.SUBTRACT, new Subtraction(this.apiClient),
                OperationType.MULTIPLY, new Multiplication(this.apiClient),
                OperationType.SQUARE_ROOT, new SquareRoot(this.apiClient)
        );
    }

    public MathOperationResult executeExpression(String expression, OperationType type) {
        logger.info("Starting Math execution. Type: {}, Expression: {}", type, expression);
        MathOperation operation = this.strategies.get(type);
        if (operation == null) {
            logger.error("Strategy not found for OperationType: {}", type);
            return MathOperationResult.builder()
                    .isSuccess(false)
                    .numericResult(Double.NaN)
                    .statusCode(0)
                    .build();
        }
        Response response = operation.calculate(expression);
        int statusCode = response.statusCode();
        logger.debug("MathJS API responded. StatusCode: {}", statusCode);

        String content = response.body().asString();

        if (content == null || content.trim().isEmpty()) {
            logger.warn("MathJS API response content is null or empty. StatusCode: {}", statusCode);
            return MathOperationResult.builder()
                    .isSuccess(false)
                    .numericResult(Double.NaN)
                    .statusCode(0)
                    .build();
        }

        try{
            JsonNode rootNode = objectMapper.readTree(content);

            if (rootNode.isObject()) {
                logger.debug("Response parsed as JSON Object. Extracting result...");
                return extractJsonObject(rootNode, statusCode);
            }

            logger.debug("Response is not a JSON Object (likely primitive). Extracting raw value.");
            String responseResult = rootNode.asText();

            Double numResult = null;
            try {
                numResult = Double.parseDouble(responseResult);
            } catch (NumberFormatException e) {
            }

            return MathOperationResult.builder()
                    .isSuccess(true)
                    .stringResult(responseResult)
                    .numericResult(numResult)
                    .statusCode(statusCode)
                    .build();
        }
        catch (Exception ex){
            logger.warn("JSON parsing failed or format unexpected. Falling back to raw content. Content: {}", content, ex);
            return MathOperationResult.builder()
                    .isSuccess(false)
                    .stringResult(content)
                    .statusCode(statusCode)
                    .build();
        }
    }

    private MathOperationResult extractJsonObject(JsonNode jsonObject, int statusCode) {
        if (!jsonObject.has("result") || jsonObject.get("result").isNull()) {
            String errorMsg = jsonObject.has("error") ? jsonObject.get("error").asText() : "Unknown error";
            logger.warn("MathJS API returned an error: {}", errorMsg);

            return MathOperationResult.builder()
                    .isSuccess(false)
                    .errorMessage(errorMsg)
                    .statusCode(statusCode)
                    .build();
        }

        String responseResult = jsonObject.get("result").asText();

        if (responseResult.contains("i")) {
            logger.debug("Result detected as Imaginary/Complex number: {}", responseResult);
            return MathOperationResult.builder()
                    .isSuccess(true)
                    .stringResult(responseResult)
                    .statusCode(statusCode)
                    .build();
        }
        else {
            return MathOperationResult.builder()
                    .isSuccess(true)
                    .numericResult(Double.parseDouble(responseResult))
                    .statusCode(statusCode)
                    .build();
        }
    }
}
