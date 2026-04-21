package coreJava.Task_6;

public class MakeChocolate {

    public int makeChocolate(int small, int big, int goal) {

        int maxBigBars = goal / 5;

        int bigBarsUsed = Math.min(big, maxBigBars);

        int remaining = goal - (bigBarsUsed * 5);

        if (remaining <= small) {
            return remaining;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        MakeChocolate obj = new MakeChocolate();

        System.out.println(obj.makeChocolate(4, 1, 9));   // 4
        System.out.println(obj.makeChocolate(4, 1, 10));  // -1
        System.out.println(obj.makeChocolate(4, 1, 7));   // 2
    }
}