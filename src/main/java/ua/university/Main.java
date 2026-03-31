package ua.university;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    static void main() {
        List<Book> books = BookArray.books;
        List<String> task1List =  books.stream().filter(b ->
                b.getDate() > 2015
        ).map(b -> b.getTitle().toUpperCase()).limit(3).toList();

        System.out.println(task1List);

        List<Book> booksWithTags= BookArray.booksWithTags;
        List<String> uniqueSortedTags = booksWithTags.stream().
                flatMap(book-> book.getTags()
                        .stream()).distinct().sorted().toList();

        Map<String, Long> tagFrequency = booksWithTags.stream().
                flatMap(book -> book.getTags().stream()).collect(
                        Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("Total unique tags: " + uniqueSortedTags.size());
        System.out.println("Total frequency tags: " + tagFrequency.entrySet());

        int top5 = 5;
        Comparator<Map.Entry<String, Long>> tagComparator = (entry1, entry2) ->
        {Long freq1 = entry1.getValue();
        Long freq2 = entry2.getValue();
        int freqComp = freq2.compareTo(freq1);
        if (freqComp != 0) {
            return freqComp;
        }  else {
            String tag1 = entry1.getKey();
            String tag2 = entry2.getKey();
            return tag1.compareTo(tag2);
        }
        };
        List<String> topTags = tagFrequency.entrySet().stream()
                .sorted(tagComparator)
                .limit(top5)
                .map(Map.Entry::getKey).toList();

        System.out.println("Top 5 tags: " + topTags);
    }
}
