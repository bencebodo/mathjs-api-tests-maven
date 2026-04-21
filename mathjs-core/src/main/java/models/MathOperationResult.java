package models;

import lombok.Builder;

@Builder
public record MathOperationResult(
        boolean isSuccess,
        Double numericResult,
        String stringResult,
        String errorMessage,
        int statusCode) {
}
