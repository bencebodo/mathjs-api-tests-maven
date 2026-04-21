package interfaces;

import models.MathOperationResult;
import types.OperationType;

public interface MathService {
    MathOperationResult executeExpression(String expression, OperationType type);
}
