import java.util.Scanner;

/**
 * Provides a menu-driven command-line interface for the student management system.
 * This class handles all user interaction, input validation, and calls to
 * the StudentManagement static methods.
 */
public class AdministratorInterface {
    
    /**
     * Main entry point of the application.
     * Displays the menu and processes user choices until exit.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        // Display welcome banner
        displayWelcomeBanner();
        
        // Main program loop
        do {
            displayMenu();
            choice = getIntegerInput(scanner, "Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addNewStudent(scanner);
                    break;
                case 2:
                    updateStudentInformation(scanner);
                    break;
                case 3:
                    viewStudentDetails(scanner);
                    break;
                case 4:
                    StudentManagement.displayAllStudents();
                    break;
                case 5:
                    System.out.println("\nExiting the Student Record Management System...");
                    System.out.println("Thank you for using the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        } while (choice != 5);
        
        scanner.close();
    }
    
    /**
     * Displays the application welcome banner.
     */
    private static void displayWelcomeBanner() {
        System.out.println("==============================================");
        System.out.println("   STUDENT RECORD MANAGEMENT SYSTEM");
        System.out.println("   Version 1.0 | Java Edition");
        System.out.println("==============================================");
    }
    
    /**
     * Displays the main menu options.
     */
    private static void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add New Student");
        System.out.println("2. Update Student Information");
        System.out.println("3. View Student Details");
        System.out.println("4. View All Students");
        System.out.println("5. Exit");
        System.out.println("================================");
    }
    
    /**
     * Handles the process of adding a new student.
     * Prompts the administrator for all required inputs and calls StudentManagement.addStudent().
     * 
     * @param scanner Scanner object for user input
     */
    private static void addNewStudent(Scanner scanner) {
        System.out.println("\n--- ADD NEW STUDENT ---");
        
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();
        
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        
        int age = getIntegerInput(scanner, "Enter Student Age: ");
        
        double grade = getDoubleInput(scanner, "Enter Student Grade (0-100): ");
        
        // Call the static method from StudentManagement
        StudentManagement.addStudent(studentId, name, age, grade);
    }
    
    /**
     * Handles the process of updating an existing student's information.
     * Allows partial updates (skip fields by pressing Enter).
     * 
     * @param scanner Scanner object for user input
     */
    private static void updateStudentInformation(Scanner scanner) {
        System.out.println("\n--- UPDATE STUDENT INFORMATION ---");
        
        System.out.print("Enter Student ID to update: ");
        String studentId = scanner.nextLine();
        
        System.out.print("Enter New Name (press Enter to skip): ");
        String newName = scanner.nextLine();
        if (newName.trim().isEmpty()) {
            newName = null;
        }
        
        System.out.print("Enter New Age (press Enter to skip): ");
        String ageInput = scanner.nextLine();
        int newAge = -1;
        if (!ageInput.trim().isEmpty()) {
            try {
                newAge = Integer.parseInt(ageInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid age format. Age will not be updated.");
            }
        }
        
        System.out.print("Enter New Grade (press Enter to skip): ");
        String gradeInput = scanner.nextLine();
        double newGrade = -1;
        if (!gradeInput.trim().isEmpty()) {
            try {
                newGrade = Double.parseDouble(gradeInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid grade format. Grade will not be updated.");
            }
        }
        
        // Call the static method from StudentManagement
        StudentManagement.updateStudent(studentId, newName, newAge, newGrade);
    }
    
    /**
     * Handles viewing details of a specific student.
     * 
     * @param scanner Scanner object for user input
     */
    private static void viewStudentDetails(Scanner scanner) {
        System.out.println("\n--- VIEW STUDENT DETAILS ---");
        
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();
        
        // Call the static method from StudentManagement
        StudentManagement.viewStudentDetails(studentId);
    }
    
    /**
     * Safely gets an integer input from the user with error handling.
     * 
     * @param scanner Scanner object
     * @param prompt  Message to display to the user
     * @return Valid integer entered by the user
     */
    private static int getIntegerInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }
    
    /**
     * Safely gets a double input from the user with error handling.
     * 
     * @param scanner Scanner object
     * @param prompt  Message to display to the user
     * @return Valid double entered by the user
     */
    private static double getDoubleInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}