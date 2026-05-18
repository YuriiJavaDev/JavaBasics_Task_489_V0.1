## Stream API subsets: distinct, limit, skip.

### 1. The distinct method: removing duplicates

In real-world tasks, it's often necessary not only to filter and transform data, but also to select only unique elements from a collection, limit the result size, or, conversely, skip the first few elements. For example:

- Get a list of unique usernames.
- Select only the first 10 entries for display on a page.
- Skip the first 5 elements (for example, when implementing pagination — "show from page 2").

The Stream API has special methods for such tasks: distinct, limit, and skip.

#### How does distinct work?

The distinct() method returns a new stream with all duplicate elements removed. Duplicates are identified using the equals and hashCode methods of the corresponding class.

Imagine you're a numismatist, and it's important to you that your main collection contains no duplicates. All duplicate coins will go to the exchange fund. This is where distinct() can filter out duplicates from the main collection.

#### Example: Unique User Names

```java
List<String> names = List.of("Alice", "Bob", "Alice", "Eva", "Bob", "Denis", "Gleb", "Eva");
```

Get a list of unique names:

```java
List<String> uniqueNames = names.stream()
    .distinct()
    .collect(Collectors.toList());
    
    System.out.println(uniqueNames);
    // Output: [Alice, Bob, Eva, Denis, Gleb]
```

#### Example: Unique User Emails

Let's say we have a User class:

```java
public class User {
    String name;
    String email;
    
    // Constructor, getters, toString() — for convenience
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
    @Override
    public String toString() {
        return name + " <" + email + ">";
    }
}
```

List of users with duplicate email addresses:

```java
List<User> users = List.of(
    new User("Alice", "alice@mail.com"),
    new User("Bob", "bob@mail.com"),
    new User("Eva", "eva@mail.com"),
    new User("Alice2", "alice@mail.com"), // duplicate email!
    new User("Gleb", "gleb@mail.com"),
    new User("Eva2", "eva@mail.com") // duplicate email!
);
```

Calling simply users.stream().distinct() will not remove duplicates because User objects do not override the equals and hashCode methods by default. In this case, distinct only works for reference matches.

**Solution:** Override equals and hashCode so that uniqueness is determined by email.

```java
@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    User user = (User) o;
    return Objects.equals(email, user.email);
}

@Override
public int hashCode() {
    return Objects.hash(email);
}
```

Now:

```java
List<User> uniqueUsers = users.stream()
    .distinct()
    .collect(Collectors.toList());

    uniqueUsers.forEach(System.out::println);
    // Alice <alice@mail.com>
    // Bob <bob@mail.com>
    // Eva <eva@mail.com>
    // Gleb <gleb@mail.com>
```

**Important:** Always override equals and hashCode for your classes if you want distinct to work properly!

### 2. The limit method: limiting the number of elements

The limit(long maxSize) method returns a new stream that contains no more than the first maxSize elements of the original stream.

**Analogy:** You go to a pastry shop and want to try only 3 cakes out of 100. Limit(3) – and they give you exactly the first three; the rest are "alas, not today."

#### Example: the first 3 names

```java
List<String> firstThree = names.stream()
    .limit(3)
    .collect(Collectors.toList());
    
    System.out.println(firstThree);
    // Output: [Alice, Bob, Alice]
```

#### Example with our application: the top 3 new users

```java
List<User> firstUsers = users.stream()
    .limit(3)
    .collect(Collectors.toList());
    
    firstUsers.forEach(System.out::println);
    // Alice <alice@mail.com>
    // Bob <bob@mail.com>
    // Eva <eva@mail.com>
```

#### Example with sorting

You can combine this with sorting—for example, get the top 2 users with the shortest email:

```java
List<User> top2ShortEmail = users.stream()
    .sorted(Comparator.comparingInt(u -> u.email.length()))
    .limit(2)
    .collect(Collectors.toList());
    
    top2ShortEmail.forEach(System.out::println);
    // Bob <bob@mail.com>
    // Eva <eva@mail.com>
```

### 3. The skip method: skipping the first elements

The skip(long n) method returns a new stream that skips the first n elements of the original stream.

#### Example: skip the first 2 names

```java
List<String> afterTwo = names.stream()
    .skip(2)
    .collect(Collectors.toList());
    
    System.out.println(afterTwo);
    // Output: [Alice, Eva, Bob, Denis, Gleb, Eva]
```

#### Example: Pagination

A website often needs to show, for example, "3 users per page." For the second page, skip the first 3 and take the next 3:

```java
    int pageSize = 3;
    int pageNumber = 2; // Second page
    
    List<User> page = users.stream()
        .skip(pageSize * (pageNumber - 1))
        .limit(pageSize)
        .collect(Collectors.toList());
    
        page.forEach(System.out::println);
        // Alice2 <alice@mail.com>
        // Gleb <gleb@mail.com>
        // Eva2 <eva@mail.com>
```

### 4. Combining distinct, limit, skip

These methods can and should be combined, depending on the task.

#### Example: get two unique names, starting with the third one

```java
List<String> result = names.stream()
    .distinct() // Remove duplicates: [Alice, Bob, Eva, Denis, Gleb]
    .skip(2) // Skip Alice and Bob: [Eva, Denis, Gleb]
    .limit(2) // Only take two: [Eva, Denis]
    .collect(Collectors.toList());
    
    System.out.println(result);
    // Output: [Eva, Denis]
```

#### Example with filtering

Let's say we need to get the first two unique emails that contain the letter "a":

```java
List<String> emails = users.stream()
    .map(user -> user.email)
    .filter(email -> email.contains("a"))
    .distinct()
    .limit(2)
    .collect(Collectors.toList());
    
    System.out.println(emails);
    // Output: [alice@mail.com, eva@mail.com]
```

### 5. Practice: tasks for application.

#### Task 1. Get a list of unique usernames longer than 3 characters

```java
List<String> longUniqueNames = names.stream()
    .filter(name -> name.length() > 3)
    .distinct()
    .collect(Collectors.toList());
    
    System.out.println(longUniqueNames);
    // For example: [Alice, Denis]
```

#### Task 2. Get the 3rd and 4th unique email addresses from a list of users

```java
List<String> thirdAndFourthEmail = users.stream()
    .map(user -> user.email)
    .distinct()
    .skip(2)
    .limit(2)
    .collect(Collectors.toList());
    
    System.out.println(thirdAndFourthEmail);
    // For example: [eva@mail.com, gleb@mail.com]
```

#### Task 3. Get the first 5 unique numbers greater than 10

```java
List<Integer> numbers = List.of(5, 12, 17, 5, 23, 17, 42, 19, 12, 8);

List<Integer> result = numbers.stream()
    .filter(n -> n > 10)
    .distinct()
    .limit(5)
    .collect(Collectors.toList());
    
    System.out.println(result);
    // Output: [12, 17, 23, 42, 19]
```

### 6. Visual diagram: order of operations. Java Stream Pipeline.

![Java Stream API diagram](JavaStreamAPI_diagram.png)

**Comment:**

Usually, filter is applied first, then distinct removes duplicates, then skip and limit, and finally collect. However, the order can be changed if the task requires it.

### 7. Common Mistakes When Working with distinct, limit, and skip

**Error №1: Expecting distinct to remove duplicates by "any" criteria.**

In fact, distinct works based on the object's equals method. If you want uniqueness by a specific field (for example, just email), and not the entire object, you need to either override equals/hashCode or use tricks with Collectors.toMap() or additional filtering.

**Error №2: Incorrect order of operations.**

If you apply limit first and then distinct, duplicates may remain, since you've limited the flow to the first N elements, and some of them may be duplicates.

**Error №3: Skipping more elements than there are.**

If you try to skip more elements than there are in the stream, the result will simply be an empty list—there won't be an error, but the result may be surprising.

**Error №4: Unaccounted for performance.**

The distinct, limit, and skip methods can be inefficient on very large streams, especially if the stream is unordered or if the elements are complex. In 99% of everyday tasks, this isn't a problem, but if you're working with millions of records, it's worth considering.

**Error №5: Forgotten overridden equals/hashCode logic for your classes.**

If you're working with custom objects (for example, User), without overriding these methods, distinct will consider the objects distinct, even if they are "logically" the same.

---

🔥

**Task#0_1 First Elements (limit)**

```java
List<String> names = List.of("Anna", "Boris", "Alex", "Ivan", "Kate");
```

1. Take only the first 3 elements
2. Convert to uppercase
3. Return the list

---

🔥

**Task#0_2 Unique Emails (Strings)**

```java
List<String> emails = List.of(
    "a@mail.com",
    "b@mail.com",
    "a@mail.com",
    "c@mail.com",
    "b@mail.com"
    );
```

1. Remove duplicates
2. Keep only the first 2 unique emails
3. Return the list

---

🔥

**Task#0_3 Top N after sorting**

```java
List<Integer> scores = List.of(50, 90, 70, 100, 85, 60);
```

1. Sort descending
2. Take the top 3
3. Remove duplicates
4. Return the list

---

🔥

**Task#0_4 Objects: products + filter + limit**

```java
class Product {
    String name;
    int price;
    
    Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
}
```

```java
List<Product> products = List.of(
    new Product("Phone", 900),
    new Product("Laptop", 1500),
    new Product("Mouse", 30),
    new Product("Keyboard", 80),
    new Product("Monitor", 300)
    );
```

1. Keep products over 100
2. Sort by price, descending
3. Take only the first 2
4. Return the list of names

---
