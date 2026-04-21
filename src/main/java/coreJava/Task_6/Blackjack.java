package coreJava.Task_6;

public class Blackjack {

    public int blackjack(int a, int b) {

        if (a > 21 && b > 21) {
            return 0;
        } else if (a > 21) {
            return b;
        } else if (b > 21) {
            return a;
        } else {
            return Math.max(a, b);
        }
    }

    public static void main(String[] args) {
        Blackjack obj = new Blackjack();

        System.out.println(obj.blackjack(19, 21)); // 21
        System.out.println(obj.blackjack(21, 19)); // 21
        System.out.println(obj.blackjack(19, 22)); // 19
    }
}
