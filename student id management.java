import java.io.*;
import java.util.HashSet;
import java.util.Scanner;

// Student class
class Student {
    String id;
    String name;
    String department;

    Student(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        Student s = (Student) obj;
        return this.id.equals(s.id);
    }

    @Override
    public String toString() {
        return id + "," + name + "," + department;
    }

    public static Student fromString(String line) {
        String[] parts = line.split(",");
        return new Student(parts[0], parts[1], parts[2]);
    }
}

public class Main {

    static HashSet<Student> students = new HashSet<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {

        loadFromFile(); // Load old data

        int choice;

        do {
            System.out.println("\n===== STUDENT ID MANAGEMENT (FILE + HASHSET) =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit & Save");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAll(); break;
                case 3: searchStudent(); break;
                case 4: deleteStudent(); break;
                case 5: saveToFile(); System.out.println("Saved. Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // ADD STUDENT
    public static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        Student newStudent = new Student(id, name, dept);

        if (students.add(newStudent)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Student ID already exists!");
        }
    }

    // VIEW ALL STUDENTS
    public static void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println("ID: " + s.id + " | Name: " + s.name + " | Dept: " + s.department);
        }
    }

    // SEARCH STUDENT
    public static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        String id = sc.nextLine();

        for (Student s : students) {
            if (s.id.equals(id)) {
                System.out.println("Student Found!");
                System.out.println("ID: " + s.id);
                System.out.println("Name: " + s.name);
                System.out.println("Department: " + s.department);
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // DELETE STUDENT
    public static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = sc.nextLine();

        Student temp = new Student(id, "", "");

        if (students.remove(temp)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // SAVE TO FILE
    public static void saveToFile() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
            for (Student s : students) {
                writer.write(s.toString());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    // LOAD FROM FILE
    public static void loadFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                Student s = Student.fromString(line);
                students.add(s);
            }

            reader.close();
            System.out.println("Previous data loaded successfully!");

        } catch (Exception e) {
            System.out.println("Error loading file!");
        }
    }
}