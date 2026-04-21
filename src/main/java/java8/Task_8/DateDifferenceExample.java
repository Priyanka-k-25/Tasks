package java8.Task_8;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateDifferenceExample {
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
        LocalDate nextYearNewYear = LocalDate.of(today.getYear() + 1, 1, 1);

        long daysBetween = ChronoUnit.DAYS.between(today, nextYearNewYear);

        System.out.println("Days until New Year: " + daysBetween);
    }
}