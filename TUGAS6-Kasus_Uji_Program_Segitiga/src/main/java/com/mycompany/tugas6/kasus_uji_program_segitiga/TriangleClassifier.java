/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugas6.kasus_uji_program_segitiga;

/**
 *
 * @author acer
 */
public class TriangleClassifier {

    private static final double PRECISION = 0.01;

    public static String classify(double a, double b, double c) {
        double[] sides = sortSides(a, b, c);

        double x = sides[0];
        double y = sides[1];
        double z = sides[2];
        
        boolean abEqual = isEqual(a, b);
        boolean acEqual = isEqual(a, c);
        boolean bcEqual = isEqual(b, c);
        
        if (a <= 0 || b <= 0 || c <= 0) {
            return "NO TRIANGLE";
        }

        if (isGreaterOrEqual(z, x+y)) {
            return "NO TRIANGLE";
        }

        if (abEqual && acEqual && bcEqual) {
            return "EQUILATERAL TRIANGLE";
        }

        if (abEqual || acEqual || bcEqual) {
            return "ISOSCELES TRIANGLE";
        }

        if (isEqual(z * z, (x * x) + (y * y))) {
            return "RIGHT ANGLE TRIANGLE";
        }

        return "SCALENE TRIANGLE";
    }

    private static double[] sortSides(double a, double b, double c) {
        double x = a;
        double y = b;
        double z = c;

        if (x > y) {
            double temp = x;
            x = y;
            y = temp;
        }

        if (y > z) {
            double temp = y;
            y = z;
            z = temp;
        }

        if (x > y) {
            double temp = x;
            x = y;
            y = temp;
        }

        return new double[]{x, y, z};
    }

    private static boolean isEqual(double value1, double value2) {
        double difference = Math.abs(value1 - value2);
        double tolerance = PRECISION * Math.max(Math.abs(value1), Math.abs(value2));

        return difference <= tolerance;
    }

    private static boolean isGreaterOrEqual(double value1, double value2) {
        return value1 > value2 || isEqual(value1, value2);
    }
}