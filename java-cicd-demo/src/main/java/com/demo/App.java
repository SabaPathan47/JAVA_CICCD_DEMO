package com.demo;

public class App {
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("  Java CI/CD Demo App Running!  ");
        System.out.println("=================================");

        Calculator calc = new Calculator();

        System.out.println("Addition:       5 + 3 = " + calc.add(5, 3));
        System.out.println("Subtraction:    5 - 3 = " + calc.subtract(5, 3));
        System.out.println("Multiplication: 5 * 3 = " + calc.multiply(5, 3));
        System.out.println("Division:       6 / 3 = " + calc.divide(6, 3));

        System.out.println("=================================");
        System.out.println("  All operations completed!     ");
        System.out.println("=================================");
        // Testing CI/CD pipeline triggergit add .
        //addednew changes
    }
}
