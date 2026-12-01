package exercise;

import com.nino.tattoo_booking.TattooBookingApplication;
import org.springframework.boot.SpringApplication;

import java.util.List;
import java.util.stream.Collectors;

public class Streams {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Ben","Alex","Clara","Adam");
        System.out.println(names);

        List<String> result = names.stream()
                .filter(n -> n.startsWith("A"))
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(result);
    }

}


