import java.sql.*;
import java.util.*;

// Custom Exception
class LowAgeException extends Exception {
    public LowAgeException(String msg) {
        super(msg);
    }
}

public class Jdbc {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "password";

        // 1. Collection: List of Students using Map
        List<Map<String, Object>> students = List.of(
                Map.of("id", 1, "name", "John", "age", 22),
                Map.of("id", 2, "name", "Alex", "age", 19),
                Map.of("id", 3, "name", "Sara", "age", 25)
        );

        // 2. Print list using Lambda
        System.out.println("Students to insert:");
        students.forEach(s -> System.out.println(s.get("name")));

        System.out.println("\n----------------------");

        // 3. JDBC Insert using try-with-resources
        String query = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = con.prepareStatement(query)) {

            Class.forName("com.mysql.cj.jdbc.Driver");

            for (Map<String, Object> s : students) {

                int age = (int) s.get("age");

                // 4. Custom Exception usage
                if (age < 18) {
                    throw new LowAgeException(s.get("name") + " age is below 18!");
                }

                pstmt.setInt(1, (int) s.get("id"));
                pstmt.setString(2, (String) s.get("name"));
                pstmt.setInt(3, age);

                pstmt.executeUpdate();
            }

            System.out.println("All records inserted successfully!");

            System.out.println("\n----------------------");

            // 5. Read & print table after insert
            System.out.println("Current students in database:");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getInt("age"));
            }

        } catch (LowAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Input error: Wrong data type entered!");
        } catch (ArithmeticException e) {
            System.out.println("Math error occurred!");
        } catch (SQLException e) {
            System.out.println("SQL error occurred!");
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
