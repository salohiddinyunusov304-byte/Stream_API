package uz.pdp;

import uz.pdp.entity.Student;

import java.util.*;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/*
* filter - biron shart asosida filtrlaydi
* skip - n ta elementni ushlab qoladi qolganlarini otkazib yuboradi
* limit - n ta elemntni oladi va qolganlarini chetlashtiradi
* peek - shu joyga yetib kelgan barcha elementlarni sout qiladi (Elementlar skip, limit dan otigani otib
ketoradi, hammasi limitdan otvolishini kutmaydi ketma ket otib ketaverishadi.)
* anyMatch - birontasi shu wartni qanoatlantirsa "true", else "false
* allMatch - hammasi shu wartni qanoatlantirsa "true", else "false
* noneMatch - hech biri shu wartni qanoatlantirmasa "true", else "false
* mapping - Streamdagi har bir elementga function qollab unga yangi qiymat beradigan intermadiate oraliq operatsiya
* findFirst - Streamdagi birinchi elementni qaytaradi
* findAny - Streamdagi ixtiyoriy elementni qaytaradi
* toArray - Streamdagi barcha elementlarni massiv korinishda qaytaradigan oprtarsiya
* reduce - elementlarni qoshish, max va min larini topadi
* boxed - Katta INTEGER ga aylantiradi
*  Stream.generate - Stream.iterate - IntStream.range - Cheksiz stream hosil qiladi
*
 */


public class StreamAPI {
    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(UUID.randomUUID(), "Ali Aliyev", 22, "male"),
                new Student(UUID.randomUUID(), "Emma Stone", 25, "famale"),
                new Student(UUID.randomUUID(), "Vali Valiyev", 18, "male"),
                new Student(UUID.randomUUID(), "Jenna Ortege", 19, "famale"),
                new Student(UUID.randomUUID(), "Tom Cruse", 45, "male"),
                new Student(UUID.randomUUID(), "Inna", 29, "famale"),
                new Student(UUID.randomUUID(), "Tom Hardi", 35, "male"),
                new Student(UUID.randomUUID(), "Janet Anderson", 30, "famale")
        );
        // infinity_stream(students);

        // stream_reduction(students);

        // toArray(students);

        // findingElements(students);

        //casting_maping(students);

        // listOfFiels_mapping(students);

        // mapping(students);

        // matching(students);

        // consuming_stream(students);

        // stream_truncation(students);

        // filter(students);
    }

    private static void infinity_stream(List<Student> students) {
        // 1 - way
        Stream.generate(() -> UUID.randomUUID())
                .forEach(System.out::println);

        // 2 - way
        Stream.iterate(0, n -> n + 1)
                .limit(10)
                .forEach(System.out::println);

        // 3 - way
        IntStream range = IntStream.range(0, 10);
        range.boxed().forEach(System.out::println);
    }

    private static void stream_reduction(List<Student> students) {
        Optional<Integer> reduce = students.stream()
                .map(Student::getAge)
                .reduce(Integer::sum);
        if (reduce.isEmpty()) {
        } else {
            System.out.println(reduce.get());
        }

        List<Integer> ages = students.stream()
                .map(Student::getAge)
                .toList();

        Optional<Integer> sum = ages.stream()
                .reduce(Integer::sum);
        System.out.println(sum);

        Integer sum2 = ages.stream()
                .reduce(10000, Integer::sum);
        System.out.println(sum2);

        Optional<Integer> min = ages.stream()
                .reduce(Integer::min);
        System.out.println(min);

        Optional<Integer> max = ages.stream()
                .reduce(Integer::max);
        System.out.println(max);

        Optional<Integer> divide = ages.stream()
                .reduce(Integer::divideUnsigned);
        System.out.println(divide);
    }

    private static void toArray(List<Student> students) {
        Object[] toArray = students.stream()
                .filter(student -> student.getGender().equals("male"))
                .toArray();
        for (int i = 0; i < toArray.length; i++) {
            System.out.println(students.get(i));
        }
    }

    private static void findingElements(List<Student> students) {
        Optional<Student> findFirst = students.stream()
                .filter(student -> student.getGender().equals("male"))
                .findFirst();
        findFirst.ifPresent(System.out::println);

        Optional<Student> findAny = students.stream()
                .filter(student -> student.getGender().equals("male") && student.getAge() > 20)
                .findAny();
        findAny.ifPresent(System.out::println);
    }

    private static void casting_maping(List<Student> students) {
        double[] array = students.stream()
                .mapToDouble(Student::getAge)
                .toArray();
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }

    private static void listOfFiels_mapping(List<Student> students) {
        // 1 - way (flatMap)
        List<Integer> list1 = students.stream()
                .flatMap(student -> Stream.of(student.getAge())).toList();
        list1.forEach(System.out::println);

        // 2 - way (map)
        List<String> fullNames = students.stream()
                .map(Student::getFullName)
                .toList();
        fullNames.forEach(System.out::println);

        ///  1.
        List<Integer> ages = students.stream()
                .map(Student::getAge)
                .toList();
        ages.forEach(System.out::println);
        ///  2.
        List<String> male = students.stream()
                .map(Student::getGender)
                .toList();
        male.forEach(System.out::println);
    }

    private static void mapping(List<Student> list) {

        List<String> fullNames = List.of(
                "Salohiddin", "Aziz", "Lola", "Abror", "Ali"
        );

        Function<String, Student> function = str -> Student.builder()
                .id(UUID.randomUUID())
                .fullName(str)
                .build();

        List<Student> studentList1 = fullNames.stream()
                .map(fullName -> Student.builder()
                        .id(UUID.randomUUID())
                        .fullName(fullName)
                        .build())
                .toList();
        studentList1.forEach(System.out::println);

        ///  1.
        List<Integer> ages = List.of(18, 20, 22, 24, 35, 45, 54, 30);

        Function<Integer, Student> f = i ->  Student.builder()
                .id(UUID.randomUUID())
                .age(i)
                .build();

        List<Student> studentList2 = ages.stream()
                .map(age -> Student.builder()
                        .id(UUID.randomUUID())
                        .age(age)
                        .build())
                .toList();
        studentList2.forEach(System.out::println);
        ///  2.
        List<String> genders = List.of("male", "female", "female", "female", "male", "female","male", "male");

        Function<String, Student> fun = g -> Student.builder()
                .gender(g)
                .build();

        List<Student> studentList3 = genders.stream()
                .map(gen -> Student.builder()
                        .id(UUID.randomUUID())
                        .gender(gen)
                        .build())
                .toList();
        studentList3.forEach(System.out::println);
    }

    private static void matching(List<Student> students) {
        boolean anyMatch = students.stream()
                .anyMatch(student -> student.getAge() < 18);
        System.out.println(anyMatch);

        boolean allMatch = students.stream()
                .allMatch(student -> student.getAge() >= 18);
        System.out.println(allMatch);

        boolean noneMatch = students.stream()
                .noneMatch(student -> student.getAge() < 18);
        System.out.println(noneMatch);
    }

    private static void consuming_stream(List<Student> students) {
        List<Student> list = students.stream()
                .filter(student -> student.getAge() > 20)
                .limit(3)
                .peek(System.out::println)
                .limit(2)
                .toList();
        list.forEach(System.out::println);

        ///  1.
        List<Student> list1 = students.stream()
                .filter(student -> student.getAge() >= 30)
                .limit(2)
                .peek(System.out::println)
                .limit(2)
                .toList();
        list1.forEach(System.out::println);
        ///  2.
        List<Student> list2 = students.stream()
                .filter(student -> student.getGender().equals("famale"))
                .limit(2)
                .peek(System.out::println)
                .limit(1)
                .toList();
        list2.forEach(System.out::println);
    }

    private static void stream_truncation(List<Student> students) {
        ///  Declarative
        List<Student> list = students.stream()
                .filter(student -> student.getGender().equals("male"))
                .skip(1) // stream_truncation
                .limit(2) // stream_truncation
                .toList();
        list.forEach(System.out::println);

        ///  Imperative
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getGender().equals("male")) {
                result.add(student);
            }
        }
        for (int i = 0; i < 2; i++) {
            System.out.println(result.get(i));
        }
        ///  1.
        List<Student> list1 = students.stream()
                .filter(student -> student.getFullName().endsWith("v"))
                .skip(1) // stream_truncation
                .limit(1) // stream_truncation
                .toList();
        list1.forEach(System.out::println);
        ///  2.
        List<Student> list2 = students.stream()
                .filter(student -> student.getAge() >= 30)
                .skip(2) // stream_truncation
                .limit(2) // stream_truncation
                .toList();
        list2.forEach(System.out::println);
    }

    private static void filter(List<Student> students) {
        ///  Declarative
        List<Student> list = students.stream()
                .filter(student -> student.getFullName().startsWith("T"))
                .toList();
        list.forEach(System.out::println);
        ///  Imperative
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getFullName().charAt(0) == 'T') {
                result.add(student);
            }
        }
        for (Student student : result) {
            System.out.println(student);
        }

        System.out.println("======================================================");
        ///  1.
        List<Student> lest1 = students.stream()
                .filter(student -> student.getAge() > 20 && student.getAge() < 30)
                .toList();
        lest1.forEach(System.out::println);
        ///  2.
        List<Student> list2 = students.stream()
                .filter(student -> student.getGender().equals("male"))
                .toList();
        list2.forEach(System.out::println);
    }
}
