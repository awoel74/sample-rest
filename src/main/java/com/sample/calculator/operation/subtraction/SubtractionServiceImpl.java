package com.sample.calculator.operation.subtraction;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class SubtractionServiceImpl implements SubtractionService {

    @Override
    public BigDecimal subtract(BigDecimal left, BigDecimal right) {

        if (left == null) {
            throw new IllegalArgumentException("left operand is required");
        }

        if (right == null) {
            throw new IllegalArgumentException("right operand is required");
        }

        return left.subtract(right);
    }
}