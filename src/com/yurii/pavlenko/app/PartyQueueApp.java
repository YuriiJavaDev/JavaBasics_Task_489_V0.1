package com.yurii.pavlenko.app;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Application for managing a party queue by skipping already processed VIP guests using Streams.
 */
public class PartyQueueApp {

    public static void main(String[] args) {
        // Initial list of guests in queue order
        List<String> waiting = List.of("first", "second", "third", "fourth", "fifth");

        // Open the stream, skip the first 2 VIP elements, and collect the rest
        List<String> regularGuests = waiting.stream()
                .skip(2)
                .collect(Collectors.toList());

        // Display the final list of regular guests using a method reference
        System.out.println("=== Regular Guest Pass Issuance ===");
        regularGuests.forEach(System.out::println);
    }
}