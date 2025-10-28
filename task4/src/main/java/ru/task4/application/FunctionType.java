package ru.task4.application;

import java.util.function.LongToDoubleFunction;

public enum FunctionType {
    SQUARE_RECIPROCAL(l -> 1.0 / (l * l)),
    TELESCOPIC(l -> 1.0 / (l * (l + 1.0)));

    private final LongToDoubleFunction function;

    FunctionType(LongToDoubleFunction function) {
        this.function = function;
    }

    public LongToDoubleFunction getFunction() {
        return function;
    }
}
