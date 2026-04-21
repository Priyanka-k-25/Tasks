package java8.Task_6;

import java.util.Random;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import java.util.function.IntSupplier;

public class PrimitiveFunctionalInterfacesDemo {

    public static void main(String[] args) {

        /* -------------------------------------------------
         * 1) IntPredicate – Check if number is Prime
         * ------------------------------------------------- */
        IntPredicate isPrime = number -> {
            if (number <= 1) {
                return false;
            }
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) {
                    return false;
                }
            }
            return true;
        };

        int num = 17;
        System.out.println("Is " + num + " prime? " + isPrime.test(num));

        /* -------------------------------------------------
         * 2) IntConsumer – Print square of the given number
         * ------------------------------------------------- */
        IntConsumer printSquare =
                number -> System.out.println(
                        "Square of " + number + " is: " + (number * number));

        printSquare.accept(8);

        /* -------------------------------------------------
         * 3) IntSupplier – Give random int below 5000
         * ------------------------------------------------- */
        IntSupplier randomIntBelow5000 = () -> {
            Random random = new Random();
            return random.nextInt(5000); // 0 to 4999
        };

        System.out.println("Random number below 5000: "
                + randomIntBelow5000.getAsInt());
    }
}
