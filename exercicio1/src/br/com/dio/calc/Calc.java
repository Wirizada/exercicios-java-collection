package br.com.dio.calc;

@FunctionalInterface
public interface Calc {

    double calculate(double... numbers);
}
