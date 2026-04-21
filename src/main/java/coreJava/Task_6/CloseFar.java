package coreJava.Task_6;

public class CloseFar {

    public boolean closeFar(int a, int b, int c) {

        if (Math.abs(b - a) <= 1 &&
            Math.abs(c - a) >= 2 &&
            Math.abs(c - b) >= 2) {
            return true;
        }

        if (Math.abs(c - a) <= 1 &&
            Math.abs(b - a) >= 2 &&
            Math.abs(b - c) >= 2) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        CloseFar obj = new CloseFar();

        System.out.println(obj.closeFar(1, 2, 10)); // true
        System.out.println(obj.closeFar(1, 2, 3));  // false
        System.out.println(obj.closeFar(4, 1, 3));  // true
    }
}
