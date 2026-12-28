package streamapi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiExamples {
    // Sample data used by the examples
    private static final List<String> cars = List.of(
            "Ford",
            "BMW",
            "Toyota",
            "Audi",
            "BMW",
            "Mercedes",
            "Tesla"
    );

    private static final List<Integer> numbers = List.of(
            1, 2, 3, 4, 5, 6, 7, 8, 9, 10
    );

    private static final List<String> names = List.of(
            "john",
            "maria",
            "alex",
            "steven"
    );

    public static void main(String[] args) {

        System.out.println("===== 1. CREATE A STREAM =====");
        createStream();

        System.out.println("\n===== 2. FILTER =====");
        filterExample();

        System.out.println("\n===== 3. MAP =====");
        mapExample();

        System.out.println("\n===== 4. SORTED =====");
        sortedExample();

        System.out.println("\n===== 5. DISTINCT =====");
        distinctExample();

        System.out.println("\n===== 6. LIMIT AND SKIP =====");
        limitAndSkipExample();

        System.out.println("\n===== 7. COLLECT =====");
        collectExample();

        System.out.println("\n===== 8. FOREACH =====");
        forEachExample();

        System.out.println("\n===== 9. COUNT =====");
        countExample();

        System.out.println("\n===== 10. REDUCE =====");
        reduceExample();

        System.out.println("\n===== 11. FIND FIRST =====");
        findFirstExample();

        System.out.println("\n===== 12. ANY MATCH =====");
        anyMatchExample();

        System.out.println("\n===== 13. LAMBDA EXPRESSIONS =====");
        lambdaExample();

        System.out.println("\n===== 14. METHOD REFERENCES =====");
        methodReferenceExample();

        System.out.println("\n===== 15. OPTIONAL =====");
        optionalExample();

        System.out.println("\n===== 16. PARALLEL STREAM =====");
        parallelStreamExample();

        System.out.println("\n===== 17. COMBINED STREAM =====");
        combinedExample();
    }

    // 1. Creating a Stream
    public static void createStream() {

        Stream<String> carStream = cars.stream();

        carStream.forEach(System.out::println);

        // Creating a Stream directly
        Stream<String> directStream = Stream.of(
                "Ford", "BMW", "Toyota"
        );

        directStream.forEach(System.out::println);
    }

    // 2. filter()
    public static void filterExample() {

        List<Integer> evenNumbers = numbers.stream()
                .filter(number -> number % 2 == 0)
                .toList();

        System.out.println("Even numbers: " + evenNumbers);

        List<String> longNames = cars.stream()
                .filter(car -> car.length() > 4)
                .toList();

        System.out.println("Cars with names longer than 4: " + longNames);
    }

    // 3. map()
    public static void mapExample() {

        List<String> uppercaseNames = names.stream()
                .map(name -> name.toUpperCase())
                .toList();

        System.out.println("Uppercase names: " + uppercaseNames);

        List<Integer> squaredNumbers = numbers.stream()
                .map(number -> number * number)
                .toList();

        System.out.println("Squared numbers: " + squaredNumbers);
    }

    // 4. sorted()
    public static void sortedExample() {

        List<Integer> ascending = numbers.stream()
                .sorted()
                .toList();

        List<Integer> descending = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        List<String> alphabeticalCars = cars.stream()
                .sorted()
                .toList();

        System.out.println("Ascending: " + ascending);
        System.out.println("Descending: " + descending);
        System.out.println("Alphabetical cars: " + alphabeticalCars);
    }

    // 5. distinct()
    public static void distinctExample() {

        List<String> uniqueCars = cars.stream()
                .distinct()
                .toList();

        System.out.println("Unique cars: " + uniqueCars);
    }

    // 6. limit() and skip()
    public static void limitAndSkipExample() {

        List<String> firstThreeCars = cars.stream()
                .limit(3)
                .toList();

        List<String> skippedCars = cars.stream()
                .skip(2)
                .toList();

        System.out.println("First three cars: " + firstThreeCars);
        System.out.println("After skipping two cars: " + skippedCars);
    }

    // 7. collect()
    public static void collectExample() {

        List<String> collectedCars = cars.stream()
                .filter(car -> car.length() > 3)
                .collect(Collectors.toList());

        System.out.println("Collected cars: " + collectedCars);

        // Create a mutable ArrayList
        List<String> mutableCars = cars.stream()
                .collect(Collectors.toCollection(ArrayList::new));

        mutableCars.add("Volkswagen");

        System.out.println("Mutable cars: " + mutableCars);
    }

    // 8. forEach()
    public static void forEachExample() {

        cars.stream()
                .forEach(car -> System.out.println(car));

        // Equivalent method reference
        cars.stream()
                .forEach(System.out::println);
    }

    // 9. count()
    public static void countExample() {

        long count = cars.stream()
                .filter(car -> car.length() > 4)
                .count();

        System.out.println("Cars with names longer than 4: " + count);
    }

    // 10. reduce()
    public static void reduceExample() {

        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);

        System.out.println("Sum using lambda: " + sum);

        int sumUsingMethodReference = numbers.stream()
                .reduce(0, Integer::sum);

        System.out.println("Sum using method reference: "
                + sumUsingMethodReference);
    }

    // 11. findFirst()
    public static void findFirstExample() {

        Optional<String> firstCar = cars.stream()
                .filter(car -> car.startsWith("B"))
                .findFirst();

        System.out.println("First car starting with B: "
                + firstCar.orElse("Not found"));
    }

    // 12. anyMatch()
    public static void anyMatchExample() {

        boolean hasTesla = cars.stream()
                .anyMatch(car -> car.equals("Tesla"));

        System.out.println("Does the list contain Tesla? " + hasTesla);
    }

    // 13. Lambda expressions
    public static void lambdaExample() {

        List<Integer> doubledNumbers = numbers.stream()
                .map(number -> number * 2)
                .toList();

        System.out.println("Doubled numbers: " + doubledNumbers);

        // Lambda with multiple statements
        names.forEach(name -> {
            System.out.println("Processing: " + name);
            System.out.println("Uppercase: " + name.toUpperCase());
        });
    }

    // 14. Method references
    public static void methodReferenceExample() {

        // Static method reference
        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        // Static method reference for summation
        int sum = numbers.stream()
                .reduce(0, Integer::sum);

        System.out.println("Sum: " + sum);
    }

    // 15. Optional
    public static void optionalExample() {

        Optional<String> result = cars.stream()
                .filter(car -> car.startsWith("Z"))
                .findFirst();

        // ifPresent()
        result.ifPresent(System.out::println);

        // orElse()
        String selectedCar = result.orElse("No matching car");

        System.out.println("Selected car: " + selectedCar);

        // isPresent()
        if (result.isPresent()) {
            System.out.println("Found: " + result.get());
        } else {
            System.out.println("No car found.");
        }
    }

    // 16. Parallel Stream
    public static void parallelStreamExample() {

        numbers.parallelStream()
                .forEach(number ->
                        System.out.println(
                                "Number: " + number
                                        + " | Thread: "
                                        + Thread.currentThread().getName()
                        )
                );
    }

    // 17. Combined Stream example
    public static void combinedExample() {

        List<String> result = cars.stream()
                .filter(car -> car.length() > 3)
                .map(String::toUpperCase)
                .distinct()
                .sorted()
                .limit(3)
                .toList();

        System.out.println("Combined result: " + result);
    }
}
