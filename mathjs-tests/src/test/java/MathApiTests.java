import models.MathOperationResult;
import base.BaseTest;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import types.OperationType;

import static org.junit.jupiter.api.Assertions.*;

public class MathApiTests extends BaseTest {
    @BeforeEach
    public void setup(TestInfo testInfo) {
        logger.info("Starting test: {}", testInfo.getDisplayName());
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "1 + 2, 3",
            "6 + -4, 2",
            "-1 + 2, 1",
            "-6 + -4, -10"
    })
    @Tag("OneDigit_AdditionTests")
    public void additionOfOneDigitNumbers_ReturnsExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing addition of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.ADD);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "1.1 + 2.5, 3.6",
            "6.12 + -4.64, 1.48",
            "-1.345 + 2.632, 1.287",
            "-6.6324 + -4.5234, -11.1558"
    })
    @Tag("OneDigitWithFraction_AdditionTests")
    public void additionOfOneDigitNumbersWithFraction_ReturnsTheExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing addition of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.ADD);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "10 + 20, 30",
            "600 + 400, 1000",
            "10000000 + 200, 10000200",
            "-10 + 20, 10",
            "-600 + 400, -200",
            "-10000000 + 200, -9999800",
            "10 + -20, -10",
            "600 + -400, 200",
            "10000000 + -200, 9999800",
            "-10 + -20, -30",
            "-600 + -400, -1000",
            "-10000000 + -200, -10000200"
    })
    @Tag("TwoOrMoreDigit_AdditionTests")
    public void additionOfTwoOrMoreDigitNumbers_ReturnsTheExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing addition of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.ADD);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "1 - 2, -1",
            "6 - -4, 10",
            "-1 - 2, -3",
            "-6 - -4, -2",
    })
    @Tag("OneDigit_SubtracionTests")
    public void subtractionOfOneDigitNumbers_ReturnsTheExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing subtraction of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.SUBTRACT);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "1.1 - 2, -0.9",
            "6.14 - -4, 10.14",
            "-1.153 - 2, -3.153",
            "-6.5423 - -4, -2.5423"
    })
    @Tag("OneDigitWithFractions_SubtracionTests")
    public void subtractionOfOneDigitNumbersWithFractions_ReturnsTheExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing subtraction of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.SUBTRACT);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "10 - 20, -10",
            "600 - 400, 200",
            "10000000 - 200, 9999800",
            "-10 - 20, -30",
            "-600 - 400, -1000",
            "-10000000 - 200, -10000200",
            "10 - -20, 30",
            "600 - -400, 1000",
            "10000000 - -200, 10000200",
            "-10 - -20, 10",
            "-600 - -400, -200",
            "-10000000 - -200, -9999800"
    })
    @Tag("TwoOrMoreDigit_SubtractionTests")
    public void subtractionOfTwoOrMoreDigitNumbers_ReturnsTheExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing subtraction of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.SUBTRACT);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "1 * 2, 2",
            "6 * -4, -24",
            "-1 * 2, -2",
            "-6 * -4, 24"
    })
    @Tag("OneDigit_MultiplicationTests")
    public void multiplicationOfOneDigitNumbers_ReturnsTheExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing multiplication of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.MULTIPLY);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "1.1 * 2, 2.2",
            "6.13 * -4, -24.52",
            "-1.632 * 2, -3.264",
            "-6.1234 * -4, 24.4936"
    })
    @Tag("OneDigitWithFractions_MultiplicationTests")
    public void multiplicationOfOneDigitNumbersWithFractions_ReturnsTheExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing multiplication of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.MULTIPLY);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "10 * 20, 200",
            "600 * 400, 240000",
            "10000000 * 200, 2000000000",
            "-10 * 20, -200",
            "-600 * 400, -240000",
            "-10000000 * 200, -2000000000",
            "10 * -20, -200",
            "600 * -400, -240000",
            "10000000 * -200, -2000000000",
            "-10 * -20, 200",
            "-600 * -400, 240000",
            "-10000000 * -200, 2000000000"
    })
    @Tag("TwoOrMoreDigit_MultiplicationTests")
    public void multiplicationOfTwoOrMoreDigitNumbers_ReturnsTheExpectedResult(String parameterValue, double expectedResult){
        logger.info("Testing multiplication of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.MULTIPLY);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "1 / 2, 0.5",
            "6 / -4, -1.5",
            "-1 / 2, -0.5",
            "-6 / -4, 1.5"
    })
    @Tag("OneDigit_DivisionTests")
    public void divisionOfOneDigitNumbers_ReturnsTheExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing division of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.DIVIDE);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "1.1 / 2, 0.55",
            "6.12 / -4, -1.53",
            "-1.123 / 2, -0.5615",
            "-6.1234 / -4, 1.53085",
    })
    @Tag("OneDigitWithFractions_DivisionTests")
    public void divisionOfOneDigitNumbersWithFractions_ReturnsTheExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing division of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.DIVIDE);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "10 / 20, 0.5",
            "600 / 400, 1.5",
            "10000000 / 200, 50000",
            "-10 / 20, -0.5",
            "-600 / 400, -1.5",
            "-10000000 / 200, -50000",
            "10 / -20, -0.5",
            "600 / -400, -1.5",
            "10000000 / -200, -50000",
            "-10 / -20, 0.5",
            "-600 / -400, 1.5",
            "-10000000 / -200, 50000"
    })
    @Tag("TwoOrMoreDigit_DivisionTests")
    public void divisionOfTwoOrMoreDigitNumbers_ReturnsTheExpectedResult(String parameterValue, double expectedResult) {
        logger.info("Testing division of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.DIVIDE);

        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @Test
    @DisplayName("10 / 0 = Infinity")
    @Tag("OneDigit_SubstracionTests")
    public void substractionOfOneDigitNumbersbyZero_ReturnsTheExpectedResult(){
        String expression = "10 / 0";
        String expectedResult = "Infinity";

        MathOperationResult result = mathService.executeExpression(expression, OperationType.DIVIDE);

        assertAll(
                () -> assertTrue(result.stringResult().contains(expectedResult),
                        "A válasznak tartalmaznia kell az 'Infinity' szót!"),
                () -> assertEquals(200, result.statusCode())
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "sqrt(4), 2",
            "sqrt(16), 4",
            "sqrt(256), 16",
            "sqrt(-16), 4i"
    })
    @Tag("VariableDigit_SquareRootTest")
    public void squareRootOfVariableDigitNumbers_ReturnsTheExpectedResult(String parameterValue, String expectedResult) {
        logger.info("Testing square root of {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.SQUARE_ROOT);

        assertAll(
                () -> assertEquals(expectedResult, result.stringResult(), "Text result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "1 +  , Error",
            "  +  , Error",
            "1 -  , Error",
            "  -  , Error",
            "1 *  , Error",
            "  *  , Error",
            "  *  , Error",
            "  /  , Error",
            "  * 7, Error",
            "  / 7, Error"
    })
    @Tag("MissingMember_ExpressionNegativeTests")
    public void missingMember_ExpressionNegativeTests(String parameterValue, String expectedResult) {
        logger.info("Testing missing member of expression {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.ADD);

        assertAll(
                () -> assertTrue(result.errorMessage().contains(expectedResult), "String result mismatch"),
                () -> assertEquals(400, result.statusCode(), "Status code mismatch")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} = {1}")
    @CsvSource({
            "  + 7, 7",
            "  - 7, -7"
    })
    @Tag("MissingMember_ExpressionPositiveTests")
    public void missingMember_ExpressionPositiveTests(String parameterValue, double expectedResult) {
        logger.info("Testing missing member of expression {}", parameterValue);
        MathOperationResult result = mathService.executeExpression(parameterValue, OperationType.ADD);
        assertAll(
                () -> assertEquals(expectedResult, result.numericResult(), 0.001, "Numeric result mismatch"),
                () -> assertEquals(200, result.statusCode(), "Status code mismatch")
        );
    }
}
