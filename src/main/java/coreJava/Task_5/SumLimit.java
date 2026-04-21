package coreJava.Task_5;

public class SumLimit {

    public int sumLimit(int a, int b) {
        int sum = a + b;

        if (String.valueOf(sum).length() > String.valueOf(a).length()) {
            return a;
        }
        return sum;
    }

    public static void main(String[] args) {
        SumLimit obj = new SumLimit();
        System.out.println(obj.sumLimit(2, 3)); // 5
        System.out.println(obj.sumLimit(8, 3)); // 8
        System.out.println(obj.sumLimit(8, 1)); // 9
    }
}
