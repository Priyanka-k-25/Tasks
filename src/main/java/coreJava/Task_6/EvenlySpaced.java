package coreJava.Task_6;

public class EvenlySpaced {

    public boolean evenlySpaced(int a, int b, int c) {

        int small = Math.min(a, Math.min(b, c));
        int large = Math.max(a, Math.max(b, c));
        int medium = a + b + c - small - large;

        return (medium - small) == (large - medium);
    }

    public static void main(String[] args) {
        EvenlySpaced obj = new EvenlySpaced();

        System.out.println(obj.evenlySpaced(2, 4, 6)); // true
        System.out.println(obj.evenlySpaced(4, 6, 2)); // true
        System.out.println(obj.evenlySpaced(4, 6, 3)); // false
    }
}
