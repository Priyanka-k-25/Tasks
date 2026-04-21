package java8.Task_8;

interface MathOperation {
    int operate(int a, int b);
}

public class LambdaMathOperation {
    public static void main(String[] args) {

        MathOperation multiply = (a, b) -> a * b;

        System.out.println("Multiplication Result: " + multiply.operate(6, 7));
    }
}