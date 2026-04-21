package java8.Task_8;

import java.util.stream.IntStream;

public class ParallelStreamExample {
    public static void main(String[] args) {

        long count = IntStream.rangeClosed(1, 10_000_000)
                .parallel()
                .filter(n -> n % 2 == 0)
                .count();

        System.out.println("Even numbers count: " + count);
    }
}
