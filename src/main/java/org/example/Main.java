package org.example;
import javax.naming.InsufficientResourcesException;
import java.util.Random;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class Main {
    public static void main() {
        //просто вывести
       Stream.of(1,2,3).forEach(System.out::println);

        //сделать список из 20 рандомных чисел и вывести
       List<Integer> rand = randomNums(20);
       System.out.println(rand);

        //ток четные числа
        List<Integer> cho = evenNums(rand);
        System.out.println(cho);

        //2

        List<Integer> list = new ArrayList<>();
        for (int i = 1; i < 10; i++) {
            list.add(i);}

        //четные элементы но уже в массив
        System.out.println(Arrays.toString(evenArray(list)));

        //начинается с С, в аппер кейс и по убыванию отсортировать
        List<String> bukvi = Arrays.asList("capex", "opex", "1c", "madkid","c1");
        System.out.println(filterStrings(bukvi));

        //3

        List<String> myIndianTeam = Arrays.asList("Amitabh", "Shekhar", "Aman", "Rahul", "Shahrukh", "Abibaba", "Salman", "Yana", "Lokesh");

        //на А и >5
        myIndianTeam.stream().filter(s -> s.startsWith("A") && s.length() > 5).forEach(System.out::println);

        //все отсортировать и в нижний регистр
        System.out.println("A and >5: " + startsWithAlengthFive(myIndianTeam));
        System.out.println("sorted lower: " + sortLowerCase(myIndianTeam));
        System.out.println("allMatch S: " + allContainS(myIndianTeam));
        System.out.println("anyMatch S: " + anyContainsS(myIndianTeam));
        System.out.println("noneMatch H: " + noneContainsH(myIndianTeam));
        System.out.println("count A: " + countStartsWithA(myIndianTeam));
        findFirstStartsWithL(myIndianTeam).ifPresent(System.out::println);


        //4
        //объединить три списка через flatMap
        List<Integer> list1 = Arrays.asList(1, 2, 3);
        List<Integer> list2 = Arrays.asList(4, 5, 6);
        List<Integer> list3 = Arrays.asList(7, 8, 9);
        System.out.println("Flat lists: " + list123(list1, list2, list3));

        //объединить двум-массив стринг
        String[][] dataArray = {{"a", "b"}, {"c", "d"}, {"e", "f"}, {"g", "h"}};
        System.out.println("Flat 2D: " + flatArray(dataArray));

        //5
        Map<String, List<String>> people = new HashMap<>();
        people.put("John", Arrays.asList("555-1123", "s", "555-3389", "a"));
        people.put("Mary", Arrays.asList("555-2243", "z", "555-5264"));
        people.put("Steve", Arrays.asList("555-6654", "555-3242", "d"));
        System.out.println("Letters: " + extractLetters(people));
    }

    //1

    public static List<Integer> randomNums(int s){
     Random r = new Random();
     return Stream.generate(()->r.nextInt(100)).limit(s).collect(Collectors.toList());
    }

    public static List<Integer> evenNums(List<Integer> nums){
     return nums.stream().filter(c -> c%2 == 0).collect(Collectors.toList());
    }

    //2

    public static Integer[] evenArray(List<Integer> nums){
     return nums.stream().filter(c -> c % 2 == 0).toArray(Integer[]::new);
    }

    public  static  List<String> filterStrings(List<String> str){
     return str.stream().filter(b -> b.startsWith("c")).map(String::toUpperCase).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
    }

    //3
    public static List<String> startsWithAlengthFive(List<String> names) {
     return names.stream().filter(s -> s.startsWith("A") && s.length() > 5).collect(Collectors.toList());
    }

    public static List<String> sortLowerCase(List<String> names) {
    return names.stream().sorted().map(String::toLowerCase).collect(Collectors.toList());
    }

    public static boolean allContainS(List<String> names) {
    return names.stream().allMatch(s -> s.contains("S"));
    }

    public static boolean anyContainsS(List<String> names) {
    return names.stream().anyMatch(s -> s.contains("S"));
    }

    public static boolean noneContainsH(List<String> names) {
    return names.stream().noneMatch(s -> s.contains("H"));
    }

    public static long countStartsWithA(List<String> names) {
    return names.stream().filter(s -> s.startsWith("A")).count();
    }

    public static Optional<String> findFirstStartsWithL(List<String> names) {
    return names.stream().filter(s -> s.startsWith("L")).findFirst();
    }

    @SafeVarargs
    public static List<Integer> list123(List<Integer>... lists) {
    return Stream.of(lists).flatMap(Collection::stream).collect(Collectors.toList());
    }

    public static List<String> flatArray(String[][] array) {
     return Arrays.stream(array).flatMap(Arrays::stream).collect(Collectors.toList());
    }

    //5
    public static List<String> extractLetters(Map<String, List<String>> people) {
    return people.values().stream().flatMap(Collection::stream).filter(s -> s.matches("[a-zA-Z]+")).collect(Collectors.toList());
 }
}

