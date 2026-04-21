package coreJava.Task_4;

import java.util.Scanner;

public class CharacterCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine().toLowerCase();

        System.out.print("Enter a character to search: ");
        char searchChar = sc.next().toLowerCase().charAt(0);

        int count = 0;
        int index = 0;

        if (input.length() > 0) {
            do {
                if (input.charAt(index) == searchChar) {
                    count++;
                }
                index++;
            } while (index < input.length());
        }

        System.out.println("Character '" + searchChar + "' appears " + count + " times.");

        sc.close();
    }
}