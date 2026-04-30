import java.util.Scanner;

public class AdministratorInterface {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        displayWelcomeBanner();

        do {
            displayMenu();

            // Input validation for menu choice
            while (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid number (1–5).");
                scanner.next();
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addNewStudent(scanner);
                    break;
                case 2:
                    updateStudent(scanner);
                    break;
                case 3:
                    viewStudent(scanner);
                    break;
                case 4:
                    StudentManagement.displayAllStudents();
                    break;
                case 5:
                    System.out.println("\nExiting Student Record Management System...");
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
            }

        } while (choice != 5);

        scanner.close();
    }

    private static void displayWelcomeBanner() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   STUDENT RECORD MANAGEMENT SYSTEM v2.0  ║");
        System.out.println("║               Java Edition               ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    private static void displayMenu() {
        System.out.println("\n============ MAIN MENU ============");
        System.out.println("   1. Add New Student");
        System.out.println("   2. Update Student Information");
        System.out.println("   3. View Student Details");
        System.out.println("   4. Display All Students");
        System.out.println("   5. Exit");
        System.out.print("   Enter your choice: ");
    }

    private static void addNewStudent(Scanner scanner) {
        System.out.println("\n─── ADD NEW STUDENT ───");
        
        // Validate Student ID (numeric only)
        String id;
        while (true) {
            System.out.print("Enter Student ID (numbers only): ");
            id = scanner.nextLine();
            
            if (id.matches("\\d+")) {
                break;
            } else {
                System.out.println("Error: ID must contain only numbers.");
            }
        }
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        // Validate Age
        int age;
        while (true) {
            System.out.print("Enter Age: ");
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                if (age > 0 && age <= 120) {
                    break;
                } else {
                    System.out.println("Error: Age must be between 1 and 120.");
                }
            } else {
                System.out.println("Error: Age must be a number.");
                scanner.next();
            }
        }
        
        // Validate Grade
        double grade;
        while (true) {
            System.out.print("Enter Grade (0-100): ");
            if (scanner.hasNextDouble()) {
                grade = scanner.nextDouble();
                if (grade >= 0 && grade <= 100) {
                    break;
                } else {
                    System.out.println("Error: Grade must be between 0 and 100.");
                }
            } else {
                System.out.println("Error: Grade must be a number.");
                scanner.next();
            }
        }
        scanner.nextLine(); // Consume newline
        
        StudentManagement.addStudent(id, name, age, grade);
    }

    private static void updateStudent(Scanner scanner) {
        System.out.println("\n─── UPDATE STUDENT INFORMATION ───");
        
        // Validate Student ID
        String updateId;
        while (true) {
            System.out.print("Enter Student ID to update (numbers only): ");
            updateId = scanner.nextLine();
            
            if (updateId.matches("\\d+")) {
                break;
            } else {
                System.out.println("Error: ID must contain only numbers.");
            }
        }
        
        System.out.print("Enter new name (or press Enter to skip): ");
        String newName = scanner.nextLine();
        
        // Validate Age update
        int newAge;
        while (true) {
            System.out.print("Enter new age (-1 to skip): ");
            if (scanner.hasNextInt()) {
                newAge = scanner.nextInt();
                if (newAge == -1 || (newAge > 0 && newAge <= 120)) {
                    break;
                } else {
                    System.out.println("Error: Age must be 1–120 or -1 to skip.");
                }
            } else {
                System.out.println("Error: Age must be a number.");
                scanner.next();
            }
        }
        
        // Validate Grade update
        double newGrade;
        while (true) {
            System.out.print("Enter new grade (-1 to skip): ");
            if (scanner.hasNextDouble()) {
                newGrade = scanner.nextDouble();
                if (newGrade == -1 || (newGrade >= 0 && newGrade <= 100)) {
                    break;
                } else {
                    System.out.println("Error: Grade must be 0-100 or -1 to skip.");
                }
            } else {
                System.out.println("Error: Grade must be a number.");
                scanner.next();
            }
        }
        scanner.nextLine(); // Consume newline
        
        // If name was left empty, pass null to indicate skip
        if (newName.trim().isEmpty()) {
            newName = null;
        }
        
        StudentManagement.updateStudent(updateId, newName, newAge, newGrade);
    }

    private static void viewStudent(Scanner scanner) {
        System.out.println("\n─── VIEW STUDENT DETAILS ───");
        
        String viewId;
        while (true) {
            System.out.print("Enter Student ID (numbers only): ");
            viewId = scanner.nextLine();
            
            if (viewId.matches("\\d+")) {
                break;
            } else {
                System.out.println("Error: ID must contain only numbers.");
            }
        }
        
        StudentManagement.viewStudentDetails(viewId);
    }
}