package day10;
public class Calculator {
    static int calculate(int a, int b) {
        return a + b;
    }
    static int calculate(int a, int b, int c) {
        return a - b - c;
    }
    static double calculate(double a, double b) {
        return a * b;
    }
    static double calculate(double a, int b) {
        return a / b;
    }
    public static void main(String[] args) {

        System.out.println("Addition: " + calculate(10, 5));
        System.out.println("Subtraction: " + calculate(20, 5, 3));
        System.out.println("Multiplication: " + calculate(4.0, 5.0));
        System.out.println("Division: " + calculate(20.0, 4));
    }
}