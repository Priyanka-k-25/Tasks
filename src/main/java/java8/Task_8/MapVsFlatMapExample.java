package java8.Task_8;

import java.util.Arrays;
import java.util.List;

public class MapVsFlatMapExample {
    public static void main(String[] args) {

        List<List<String>> names = Arrays.asList(
                Arrays.asList("John", "Jane"),
                Arrays.asList("Bob", "Alice")
        );

        System.out.println("Using map:");
        names.stream()
                .map(list -> list.stream())
                .forEach(System.out::println);

        System.out.println("\nUsing flatMap:");
        names.stream()
                .flatMap(List::stream)
                .forEach(System.out::println);
    }
}