package uz.pdp;

import org.w3c.dom.ls.LSOutput;
import uz.pdp.entity.Student2;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Task {
    public static void main(String[] args) {
        // masala_10();
        masala_9();
        // masala_8();
        // masala_7();
        // masala_6();
        // masala_5();
        // masala_4();
        // masala_3();
        // masala_2();
        // masala_1();
    }

    private static void masala_10() {
        List<Student2> students = List.of(
                new Student2("Ali  Aliyev", 21, 4.5),
                new Student2("Vali Valiyev", 24, 2.0),
                new Student2("Tom Holand", 25, 4.5),
                new Student2("Ali Yunusov", 20, 2.5),
                new Student2("Qosimov Abduriyod", 18, 4.2),
                new Student2("Nic Furri", 19, 3.0)
        );

        Stream<Student2> GPA = students.stream()
                .filter(student -> student.getGpa() > 3.0);
        GPA.forEach(System.out::println);
        System.out.println("===========================================================");
        Stream<Student2> sorted = students.stream()
                .sorted(Comparator.comparing(Student2::getAge).reversed());
        sorted.forEach(System.out::println);
        System.out.println("===========================================================");
        Stream<String> fullNames = students.stream()
                .map(Student2::getFullName);
        fullNames.forEach(System.out::println);
    }

    private static void masala_9() {
        List<String> animals = List.of("cat", "dog", "cow", "duck", "donkey");

        declarative(animals);
        imperative(animals);
    }

    private static void declarative(List<String> animals) {
        Map<Character, List<String>> collect = animals.stream()
                .collect(Collectors.groupingBy(s -> s.charAt(0)));
        collect.forEach((key, value) -> System.out.println(key + ": " + value));

        List<String> d = animals.stream()
                .filter(animal -> animal.startsWith("d"))
                .toList();
        System.out.println("d -> " + d);
    }

    private static void imperative(List<String> animals) {
        List<String> c = new ArrayList<>();
        List<String> d = new ArrayList<>();

        for (int i = 0; i < animals.size(); i++) {
            if (animals.get(i).startsWith("c")) {
                c.add(animals.get(i));
            }
            else {
                d.add(animals.get(i));
            }
        }
        System.out.println("c -> " + c);
        System.out.println("d -> " + d);
    }

    private static void masala_8() {
        List<String> people = List.of("Ali Karimov", "Laylo Rustamova", "Javohir Umarov");

        Map<String, String> map = people.stream()
                .collect(Collectors.toMap(key -> key.substring(0, key.indexOf(' ')), value -> value.substring(value.indexOf(' ') + 1)));
        System.out.println(map);
    }

    private static void masala_7() {
        List<Integer> numbers = List.of(2, 4, 3, 8, 1);
        Optional<Integer> min = numbers.stream()
                .min(Comparator.naturalOrder());
        System.out.println(min.get());

        Optional<Integer> max = numbers.stream()
                .max(Comparator.naturalOrder());
        System.out.println(max.get());
    }

    private static void masala_6() {
        List<String> words = List.of("apple", "banana", "pear", "kiwi");
        long a = words.stream()
                .filter(word -> word.contains("a"))
                .count();
        System.out.println(a);

    }

    private static void masala_5() {
        List<Integer> nums = List.of(10, 20, 30, 40, 50, 60, 70);
        List<Integer> list = nums.stream()
                .limit(5)
                .skip(2)
                .toList();
        list.forEach(System.out::println);
    }

    private static void masala_4() {
        List<Integer> nums = List.of(3, 1, 2, 3, 2, 4);

        List<Integer> sorted = nums.stream()
                .distinct()
                .sorted()
                .toList();
        sorted.forEach(System.out::print);
    }

    private static void masala_3() {
        List<Integer> nums = List.of(5, 10, 15);
        Optional<Integer> reduce = nums.stream()
                .reduce(Integer::sum);
        reduce.ifPresent(System.out::println);
    }

    private static void masala_2() {
        List<String> names = List.of("java", "spring", "stream");
        List<String> toUpper = names.stream()
                .map(name -> name.toUpperCase())
                .toList();
        System.out.println(toUpper);
    }

    private static void masala_1() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> juftSonlar = numbers.stream()
                .filter(number -> number % 2 == 0)
                .toList();
        System.out.println(juftSonlar);
    }
}
