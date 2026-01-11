import java.util.*;

class Student {
    private int id;
    private String name;
    private String dob;

    public Student(int id, String name, String dob) {
        this.id = id;
        this.name = name;
        this.dob = dob;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + "\nName: " + name + "\nDate Of Birth: " + dob);
    }
}

class StudentManage {
    private Map<Integer, Student> students = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (students.containsKey(id)) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Date of Birth: ");
        String dob = sc.nextLine();

        Student s = new Student(id, name, dob);
        students.put(id, s);
        System.out.println("Student added successfully.");
    }

    public void removeStudent() {
        System.out.print("Enter Student ID to remove: ");
        int id = sc.nextInt();

        if (students.remove(id) != null) {
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student ID not found.");
        }
    }

    public void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine(); 

        if (!students.containsKey(id)) {
            System.out.println("Student ID not found.");
            return;
        }

        Student s = students.get(id);
        System.out.println("Current student info:");
        s.displayInfo();

        System.out.print("Enter Student New Name: ");
        String newName = sc.nextLine();

        System.out.print("Enter Student New Date of Birth: ");
        String newDob = sc.nextLine();

        if (!newName.trim().isEmpty()) {
            s.setName(newName);
        }
        if (!newDob.trim().isEmpty()) {
            s.setDob(newDob);
        }

        System.out.println("Student updated successfully.");
    }

    public void showAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n--- Student List ---");
        for (Student s : students.values()) {
            s.displayInfo();
            System.out.println("-------------------");
        }
    }
}

public class StudentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManage manage = new StudentManage();
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Show All Students");
            System.out.println("5. Exit");
            System.out.println("=========================");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    manage.addStudent();
                    break;
                case 2:
                    manage.updateStudent();
                    break;
                case 3:
                    manage.removeStudent();
                    break;
                case 4:
                    manage.showAllStudents();
                    break;
                case 5:
                    System.out.println("Exit program...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again...");
            }
        } while (choice != 5);

        sc.close();
    }
}
