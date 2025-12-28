import java.util.*;
import java.util.stream.*;

// Custom Exception for invalid marks
class InvalidMarkException extends Exception {
    public InvalidMarkException(String message) {
        super(message);
    }
}

public class StudentMarks {
    public static void main(String[] args) {
        try {
            // Step 1: Create a List (Collection)
            List<Integer> marks = new ArrayList<>();
            marks.add(85);
            marks.add(72);
            marks.add(40);
            marks.add(90);
            marks.add(15);
            marks.add(-5);  // invalid mark

            // Step 2: Validate marks (throw exception if invalid)
            for (int mark : marks) {
                if (mark < 0 || mark > 100) {
                    throw new InvalidMarkException("Invalid mark found: " + mark);
                }
            }

            // Step 3: Use Stream + Lambda to find passed students
            List<Integer> passed = marks.stream()
                    .filter(m -> m >= 40)     // keep marks >= 40
                    .sorted()                 // sort ascending
                    .collect(Collectors.toList());

            // Step 4: Print using Lambda
            System.out.println("Passed student marks:");
            passed.forEach(m -> System.out.println(m));

            // Step 5: Calculate average using Stream
            double avg = passed.stream()
                    .mapToInt(Integer::intValue)
                    .average()
                    .orElse(0.0);

            System.out.println("Average mark: " + avg);

        } catch (InvalidMarkException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Processing completed.");
        }
    }
}
