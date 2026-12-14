import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService service = new StudentService();
    private static final StudentFileManager fileManager =
            new StudentFileManager("students.txt");

    public static void main(String[] args) {
        try {
            fileManager.loadStudents(service);
        } catch (IOException exception) {
            System.out.println("Could not load saved data: " + exception.getMessage());
        }

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: viewStudents(); break;
                    case 3: searchStudent(); break;
                    case 4: updateStudent(); break;
                    case 5: deleteStudent(); break;
                    case 6: showDepartments(); break;
                    case 7: saveData(); break;
                    case 0:
                        saveData();
                        running = false;
                        System.out.println("Thank you for using Student Management System.");
                        break;
                    default:
                        System.out.println("Invalid choice. Select a number from the menu.");
                }
            } catch (StudentNotFoundException | IllegalArgumentException exception) {
                System.out.println("Error: " + exception.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. View Departments");
        System.out.println("7. Save Records");
        System.out.println("0. Save and Exit");
    }

    private static void addStudent() {
        int id = readInt("Enter student ID: ");
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter department: ");
        String department = scanner.nextLine();
        double cgpa = readDouble("Enter CGPA (0-10): ");

        service.addStudent(id, name, department, cgpa);
        System.out.println("Student added successfully.");
    }

    private static void viewStudents() {
        List<Student> allStudents = service.getAllStudents();
        if (allStudents.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        System.out.println("\n--- Student Records ---");
        for (Student student : allStudents) {
            System.out.println(student);
        }
    }

    private static void searchStudent() throws StudentNotFoundException {
        int id = readInt("Enter student ID to search: ");
        System.out.println(service.findStudent(id));
    }

    private static void updateStudent() throws StudentNotFoundException {
        int id = readInt("Enter student ID to update: ");
        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new department: ");
        String department = scanner.nextLine();
        double cgpa = readDouble("Enter new CGPA (0-10): ");

        service.updateStudent(id, name, department, cgpa);
        System.out.println("Student updated successfully.");
    }

    private static void deleteStudent() throws StudentNotFoundException {
        int id = readInt("Enter student ID to delete: ");
        service.deleteStudent(id);
        System.out.println("Student deleted successfully.");
    }

    private static void showDepartments() {
        System.out.println("Departments: " + service.getDepartments());
    }

    private static void saveData() {
        try {
            service.save(fileManager);
            System.out.println("Records saved to students.txt.");
        } catch (IOException exception) {
            System.out.println("File error: " + exception.getMessage());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine();
            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine();
            try {
                return Double.parseDouble(value.trim());
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
