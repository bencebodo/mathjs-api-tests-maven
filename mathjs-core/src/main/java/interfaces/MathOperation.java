package interfaces;


import io.restassured.response.Response;

public interface MathOperation {
    Response calculate(String expression);
}
