### You're the organizer of an exclusive party and managing a list of guests waiting in line to enter. The first two on the list are **VIPs** who have already checked in and received their special wristbands.

#### - You need to get a list of the remaining guests still waiting in line so you can issue them regular passes.

#### - Take the general list of those waiting: "first," "second," "third," "fourth," and "fifth."

#### - Use special list processing rules to skip the first two guests and create a new list containing only those who haven't yet entered.

#### - Display this final list to begin issuing passes.

```java

import java.util.List;
import java.util.stream.Collectors;

public class PartyQueueApp {
    public static void main(String[] args) {
        // Initial list of guests in queue order
        List<String> waiting = List.of("first", "second", "third", "fourth", "fifth");
        
        // Skip the first two (VIP) guests using the Stream API and the skip method,
        // create a new list from the remaining guests
        
        // Print the final list of guests to be issued passes
        regularGuests.forEach(System.out::println);
    }
}
```
