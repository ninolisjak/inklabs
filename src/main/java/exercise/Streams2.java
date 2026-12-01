package exercise;

import java.util.List;
import java.util.stream.Collectors;

public class Streams2 {
    public static void main(String[] args) {
        List<Integer> sessionHours = List.of(1, 5, 2, 8, 3, 6, 4, 7);

        List<String> results = sessionHours.stream()
                .filter(h -> h > 3)
                .map(h -> h + "h")
                .collect(Collectors.toList());

        int total = sessionHours.stream()
                .filter(h -> h > 3)
                .mapToInt(h -> h)
                .sum();
        System.out.println(results);
        System.out.println(total);


    }
}
