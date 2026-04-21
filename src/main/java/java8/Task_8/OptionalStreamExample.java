package java8.Task_8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class OptionalStreamExample {
    public static void main(String[] args) {

        List<Optional<String>> namesOptional = Arrays.asList(
                Optional.of("John"),
                Optional.empty(),
                Optional.of("Jane"),
                Optional.empty()
        );

        List<String> names = namesOptional.stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());

        System.out.println("Names: " + names);
    }
}
