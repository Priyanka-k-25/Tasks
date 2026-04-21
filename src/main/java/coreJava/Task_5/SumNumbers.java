package coreJava.Task_5;

public class SumNumbers {

    public int sumNumbers(String str) {
        int sum = 0;
        String number = "";

        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) {
                number += str.charAt(i);
            } else {
                if (!number.isEmpty()) {
                    sum += Integer.parseInt(number);
                    number = "";
                }
            }
        }

        if (!number.isEmpty()) {
            sum += Integer.parseInt(number);
        }

        return sum;
    }

    public static void main(String[] args) {
        SumNumbers obj = new SumNumbers();
        System.out.println(obj.sumNumbers("abc123xyz")); // 123
        System.out.println(obj.sumNumbers("aa11b33"));   // 44
        System.out.println(obj.sumNumbers("7 11"));      // 18
    }
}
