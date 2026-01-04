package br.com.dio.calc;

import java.util.stream.DoubleStream;
import java.util.stream.Stream;

public enum Operation {

    SUM(n -> DoubleStream.of(n).reduce(0.0, Double::sum)),
    SUBTRACTION(n -> DoubleStream.of(n).reduce(0.0, (n1, n2) -> n1 - n2));

    private Calc operationCallback;

    Operation(final Calc operationCallback) {
        this.operationCallback = operationCallback;
    }

    public Calc getOperationCallback() {
        return operationCallback;
    }

}
