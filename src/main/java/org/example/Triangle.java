package org.example;

public class Triangle {

    public static double area(double a, double b, double c) {
        double p = (a + b + c) / 2;

        if (a <= 0  b <= 0  c <= 0  p <= a  p <= b || p <= c) {
            throw new IllegalArgumentException("Invalid triangle");
        }

        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}