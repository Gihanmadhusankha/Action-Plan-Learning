import java.util.*;
import java.util.stream.*;

// Custom Exception
class LowBalanceException extends Exception {
    public LowBalanceException(String message) {
        super(message);
    }
}

public class AdvancedJavaExercise {
    public static void main(String[] args) {

        // 1. List + Lambda + Sorting
        List<String> games = new ArrayList<>();
        games.add("GTA V");
        games.add("Valorant");
        games.add("Minecraft");
        games.add("Apex Legends");
        games.add("Cyberpunk");

        // Sort in descending order using lambda
        games.sort((a, b) -> b.compareTo(a));

        System.out.println("Sorted Games (Descending):");
        games.forEach(g -> System.out.println(g));

        System.out.println("\n----------------------");

        // 2. Set (Duplicate test) + Lambda
        Set<Integer> numbers = new HashSet<>();
        numbers.addAll(Arrays.asList(10, 20, 30, 40, 50, 20, 10)); // contains duplicates

        System.out.println("Set Numbers (Duplicates removed automatically):");
        numbers.forEach(n -> System.out.println(n));

        System.out.println("\n----------------------");

        // 3. Map + Lambda forEach
        Map<String, Integer> employees = new HashMap<>();
        employees.put("Gihan", 25);
        employees.put("Sara", 30);
        employees.put("Alex", 28);
        employees.put("John", 35);

        System.out.println("Employees (Name → Age):");
        employees.forEach((name, age) -> System.out.println(name + " → " + age));

        System.out.println("\n----------------------");

        // 4. Stream API + Lambda operations
        System.out.println("Even numbers from Set using Stream:");
        numbers.stream()
                .filter(n -> n % 2 == 0)
                .forEach(n -> System.out.println(n));

        System.out.println("\nSquares of List of numbers:");
        List<Integer> numList = Arrays.asList(1, 2, 3, 4, 5);
        numList.stream()
                .map(n -> n * n)
                .forEach(n -> System.out.println(n));

        System.out.println("\n----------------------");

        // 5. Built-in Exceptions
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter bank balance: ");
            int balance = sc.nextInt();

            if (balance < 1000) {
                throw new LowBalanceException("Balance is too low! Minimum 1000 required.");
            }

            System.out.print("Enter number to divide 100 by: ");
            int div = sc.nextInt();
            int result = 100 / div; // may throw ArithmeticException

            System.out.println("Division result: " + result);

        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input! Please enter numbers only.");
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        } catch (LowBalanceException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        } finally {
            System.out.println("Execution finished.");
        }
    }
}
