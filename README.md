# Exclusive Party Manager: Stream Pagination & Skipping (JavaBasics_Task_489_V0.1)

## 📖 Description
Managing ordered queues often requires bypassing a specific subsets of records, such as pre-processed entries or VIP data. This project demonstrates the usage of the **Stream API `.skip()` operation** in Java. We simulate a party entrance queue where the first two guests (VIPs) have already been processed. By applying the `skip(2)` intermediate operation to the data stream, we cleanly slice the collection, isolating the remaining guests into a new list for regular pass issuance. This pattern mirrors real-world pagination logic used in enterprise data tables.

## 📋 Requirements Compliance
- **Queue Initialization**: Created an immutable baseline queue representing the order of guests.
- **Stream Slicing**: Implemented `.skip(2)` to discard the initial two elements of the stream in a non-destructive manner.
- **Collection Aggregation**: Collected the remaining active queue members into a distinct list.
- **Declarative Traversal**: Utilized a clean terminal operation combined with method references for output formatting.

## 🚀 Architectural Stack
- Java 17+ (Stream API, Collectors, Method References)

## 🏗️ Implementation Details
- **PartyQueueApp**: The main execution script managing the guest line-up and filtering operations.

## 📋 Expected result
```text
=== Regular Guest Pass Issuance ===
third
fourth
fifth
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_489/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── PartyQueueApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.List;
import java.util.stream.Collectors;

public class PartyQueueApp {

    public static void main(String[] args) {

        List<String> waiting = List.of("first", "second", "third", "fourth", "fifth");

        List<String> regularGuests = waiting.stream()
                .skip(2)
                .collect(Collectors.toList());

        System.out.println("=== Regular Guest Pass Issuance ===");
        regularGuests.forEach(System.out::println);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
