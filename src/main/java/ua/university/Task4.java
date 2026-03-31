package ua.university;

import java.util.List;

sealed interface Result permits Success, Failure {}

record Success(String data) implements Result {}

record Failure(String message) implements Result {}

public class Task4 {
    public static void main(String[] args) {
        List<Result> results = List.of(
                new Success("Data loaded successfully"),
                new Failure("Timed out"),
                new Success("File successfully saved"),
                new Failure("Permission denied"),
                new Success("Success")
        );

        long successCount = results.stream()
                .filter(r -> r instanceof Success)
                .count();

        long failureCount = results.stream()
                .filter(r -> r instanceof Failure)
                .count();

        System.out.println("Success amount: " + successCount);
        System.out.println("Failure amount: " + failureCount);

        List<String> errorMessages = results.stream()
                .filter(r -> r instanceof Failure)
                .map(r -> ((Failure) r).message())
                .toList();

        System.out.println("Error msg: " + errorMessages);
    }
}