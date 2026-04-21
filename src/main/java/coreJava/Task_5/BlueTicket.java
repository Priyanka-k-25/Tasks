package coreJava.Task_5;

public class BlueTicket {

    public int blueTicket(int a, int b, int c) {
        int ab = a + b;
        int bc = b + c;
        int ac = a + c;

        if (ab == 10 || bc == 10 || ac == 10) {
            return 10;
        }
        if (ab == bc + 10 || ab == ac + 10) {
            return 5;
        }
        return 0;
    }

    public static void main(String[] args) {
        BlueTicket obj = new BlueTicket();
        System.out.println(obj.blueTicket(9, 1, 0));  // 10
        System.out.println(obj.blueTicket(5, 5, 0));  // 10
        System.out.println(obj.blueTicket(8, 1, 1));  // 0
    }
}
