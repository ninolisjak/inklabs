package exercise;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class RecordExercise {
    public static void main(String[] args) {
        Booking b = new Booking("Anna", LocalDate.of(2026, 12, 10));
        System.out.println(b.name);
        System.out.println(b.date);
        System.out.println(b);

        List<Booking> bookings = new ArrayList<>(List.of(
                new Booking("Ana", LocalDate.of(2026, 12, 10)),
                new Booking("Marko", LocalDate.of(2026, 12, 13)),
                new Booking("Jure", LocalDate.of(2026, 12, 15)),
                new Booking("Nino", LocalDate.of(2026, 12, 25))


        ));

        bookings.sort(Comparator.comparing(Booking::date).reversed());

        System.out.println(bookings);
        System.out.println(findByName(bookings, "Ana"));
        System.out.println(findByName(bookings, "Luka"));

        Booking found = findByName(bookings, "Ana")
                .orElse(new Booking("Unknown", LocalDate.now()));
        System.out.println(found);

        try {
            Booking testFound = findByName(bookings, "Mare")
                    .orElseThrow(() -> new BookingNotFoundException("No booking for Mare"));
        } catch (BookingNotFoundException e) {
            System.out.println("Problem: " + e.getMessage());
        }

    }

    record Booking(String name, LocalDate date) {
    }

    static Optional<Booking> findByName(List<Booking> list, String name) {
        return list.stream()
                .filter(b -> b.name().equals(name))
                .findFirst();
    }

}
