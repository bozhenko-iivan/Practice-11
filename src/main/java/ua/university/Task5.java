package ua.university;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import ua.university.Task3.Sale;

public class Task5 {
    public static void main(String[] args) {
        Map<Boolean, List<Book>> recentVsOld = BookArray.books.stream()
                .collect(Collectors.partitioningBy(b -> b.getDate() > 2015));

        recentVsOld.forEach((isNew, book) -> {
            System.out.println(isNew ? "New Books" : "Old Books");
            book.forEach(System.out::println);
        });


        List<Sale> sales = List.of(
                new Sale("a@ex.com", "Tea", 120),
                new Sale("b@ex.com", "Cake", 200),
                new Sale("a@ex.com", "Tea", 120),
                new Sale("@c.ex.com", "Coffee", 150),
                new Sale("b@ex.com", "Cake", 200)
        );

        Map<String, Integer> sortedProductRevenue = sales.stream()
                .collect(Collectors.toMap(
                        Sale::product,
                        Sale::cents,
                        Integer::sum,
                        TreeMap::new
                ));

        sortedProductRevenue.forEach((k, v) -> System.out.println(k + ": " + v));
    }
}
