package coreJava.Task_5;

public class WithoutString {

    public String withoutString(String base, String remove) {
        String result = "";
        int i = 0;

        while (i < base.length()) {
            if (i + remove.length() <= base.length() &&
                base.substring(i, i + remove.length()).equalsIgnoreCase(remove)) {
                i += remove.length();
            } else {
                result += base.charAt(i);
                i++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        WithoutString obj = new WithoutString();
        System.out.println(obj.withoutString("Hello there", "llo")); // He there
        System.out.println(obj.withoutString("Hello there", "e"));   // Hllo thr
        System.out.println(obj.withoutString("Hello there", "x"));   // Hello there
    }
}
