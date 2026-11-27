package org.example;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testTask1() {
        List<Integer> randomList = Main.randomNums(20);
        assertEquals(20, randomList.size());

        List<Integer> input = Arrays.asList(1, 2, 3, 4, 5, 6);
        assertEquals(Arrays.asList(2, 4, 6), Main.evenNums(input));
    }

    @Test
    void testTask2() {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        assertArrayEquals(new Integer[]{2, 4, 6, 8}, Main.evenArray(list));

        List<String> bukvi = Arrays.asList("capex", "opex", "1c", "madkid", "c1");
        assertEquals(Arrays.asList("CAPEX", "C1"), Main.filterStrings(bukvi));
    }

    @Test
    void testTask3() {
        List<String> team = Arrays.asList(
                "Amitabh", "Shekhar", "Aman", "Rahul", "Shahrukh", "Abibaba", "Salman", "Yana", "Lokesh"
        );

        assertEquals(Arrays.asList("Amitabh", "Abibaba"), Main.startsWithAlengthFive(team));
        assertEquals("abibaba", Main.sortLowerCase(team).get(0));
        assertFalse(Main.allContainS(team));
        assertTrue(Main.anyContainsS(team));
        assertTrue(Main.noneContainsH(team));
        assertEquals(3L, Main.countStartsWithA(team));
        assertEquals(Optional.of("Lokesh"), Main.findFirstStartsWithL(team));
    }

    @Test
    void testTask4() {
        List<Integer> merged = Main.list123(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9)
        );
        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9), merged);

        String[][] dataArray = {{"a", "b"}, {"c", "d"}, {"e", "f"}, {"g", "h"}};
        assertEquals(Arrays.asList("a", "b", "c", "d", "e", "f", "g", "h"), Main.flatArray(dataArray));
    }

    @Test
    void testTask5() {
        Map<String, List<String>> people = new HashMap<>();
        people.put("John", Arrays.asList("555-1123", "s", "555-3389", "a"));
        people.put("Mary", Arrays.asList("555-2243", "z", "555-5264"));
        people.put("Steve", Arrays.asList("555-6654", "555-3242", "d"));

        List<String> letters = Main.extractLetters(people);
        assertEquals(4, letters.size());
        assertTrue(letters.containsAll(Arrays.asList("s", "a", "z", "d")));
    }
}