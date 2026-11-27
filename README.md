# Module 15: Java Core 3 (Stream API)

## Rules & Requirements
* **Forbidden:** `if-else`, `char`, `switch-case`
* **Required:** Java 8+ Stream API, Unit Tests (JUnit 5), `README.md`, and `.gitignore`

## Tasks Overview

### Task 1: Stream Creation & Filtering
1. Print elements of `Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9)` to the console.
2. Generate a list of 20 random numbers using `Stream.generate()` and print it.
3. Convert the list to a stream, filter only even numbers, and collect them into a `List`.

### Task 2: Collecting to Array & Sorting
1. Filter even numbers from a list (`1..9`) and collect them into an `Integer[]` array.
2. Given `["a1", "a2", "b1", "c2", "c1"]`, filter values starting with `"c"`, convert them to uppercase, and sort in descending order.

### Task 3: Matching, Counting & Finding
Working with a list of names (`Amitabh`, `Shekhar`, `Aman`, `Rahul`, `Shahrukh`, `Abibaba`, `Salman`, `Yana`, `Lokesh`):
* Display names starting with `"A"` with length `> 5`.
* Sort all names and display them in lowercase.
* Check with `allMatch` and `anyMatch` if names contain `"S"`.
* Check with `noneMatch` if names contain `"H"`.
* Count the number of names starting with `"A"` using `count()`.
* Find and print the first name starting with `"L"` using `findFirst()`.

### Task 4: Flattening Streams (`flatMap`) & Deduplication
1. Concatenate three integer lists (`[1, 2, 3]`, `[4, 5, 6]`, `[7, 8, 9]`) into a single list using `flatMap()`.
2. Flatten a 2D array `String[][]` (`{{"a", "b"}, {"c", "d"}, {"e", "f"}, {"g", "h"}}`) into a single list.

### Task 5: Extracting Values from a Map
* Extract only letters (filtering out phone numbers) from the values of a `Map<String, List<String>>` into a new `List<String>`.

## Project Structure
* `src/main/java/org/example/Main.java` - Implementation of all tasks using Java Stream API.
* `src/test/java/org/example/MainTest.java` - JUnit 5 unit tests covering each task.