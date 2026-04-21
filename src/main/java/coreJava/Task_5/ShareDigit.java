package coreJava.Task_5;

public class ShareDigit {

    public boolean shareDigit(int a, int b) {
        int aLeft = a / 10;
        int aRight = a % 10;
        int bLeft = b / 10;
        int bRight = b % 10;

        return aLeft == bLeft || aLeft == bRight ||
               aRight == bLeft || aRight == bRight;
    }

    public static void main(String[] args) {
        ShareDigit obj = new ShareDigit();
        System.out.println(obj.shareDigit(12, 23)); // true
        System.out.println(obj.shareDigit(12, 43)); // false
        System.out.println(obj.shareDigit(12, 44)); // false
    }
}