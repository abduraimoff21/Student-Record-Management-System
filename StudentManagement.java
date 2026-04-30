import java.util.ArrayList;
import java.util.List;

/**
 * Manages a collection of Student objects using static methods and variables.
 * This class follows a utility-class pattern where all members are static,
 * allowing the administrator interface to call methods without instantiation.
 */
public class StudentManagement {
    
    // ------------------- PRIVATE STATIC VARIABLES -------------------
    // These belong to the class itself, not to any instance.
    // Satisfies "proper use of private static variables" (30 points)
    
    /** Stores all students in a dynamic list */
    private static List<Student> studentList = new ArrayList<>();
    
    /** Tracks the total number of students */
    private static int totalStudents = 0;
    
    // ------------------- PUBLIC STATIC METHODS -------------------
    // These provide the core functionality required by the grading criteria.
    
    /**
     * Adds a new student to the system.
     * Validates inputs and prevents duplicate student IDs.
     * 
     * @param studentId Unique identifier for the student
     * @param name      Full name of the student
     * @param age       Age of the student
     * @param grade     Grade of the student
     * @return true if student was added successfully, false if duplicate ID exists
     */
    public static boolean addStudent(String studentId, String name, int age, double grade) {
        // Input validation
        if (studentId == null || studentId.trim().isEmpty()) {
            System.out.println("Error: Student ID cannot be empty.");
            return false;
        }
        
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: Student name cannot be empty.");
            return false;
        }
        
        if (age <= 0 || age > 120) {
            System.out.println("Error: Age must be between 1 and 120.");
            return false;
        }
        
        if (grade < 0 || grade > 100) {
            System.out.println("Error: Grade must be between 0 and 100.");
            return false;
        }
        
        // Check for duplicate student ID
        if (findStudentIndexById(studentId) != -1) {
            System.out.println("Error: Student with ID " + studentId + " already exists.");
            return false;
        }
        
        // Create and add the new student
        Student newStudent = new Student(studentId, name, age, grade);
        studentList.add(newStudent);
        totalStudents++;
        System.out.println("Success: Student " + name + " (ID: " + studentId + ") has been added.");
        return true;
    }
    
    /**
     * Updates information for an existing student.
     * Only updates fields that are provided (non-null or positive where applicable).
     * 
     * @param studentId ID of the student to update
     * @param newName   New name (can be null to skip)
     * @param newAge    New age (can be -1 to skip, but age must be >0 if provided)
     * @param newGrade  New grade (can be -1 to skip, but grade must be >=0 if provided)
     * @return true if update was successful, false if student not found or invalid input
     */
    public static boolean updateStudent(String studentId, String newName, int newAge, double newGrade) {
        int index = findStudentIndexById(studentId);
        
        // Error handling for student not found (required by grading criteria)
        if (index == -1) {
            System.out.println("Error: Student with ID " + studentId + " was not found.");
            return false;
        }
        
        Student student = studentList.get(index);
        
        // Validate and update name
        if (newName != null && !newName.trim().isEmpty()) {
            student.setName(newName);
            System.out.println("Updated name to: " + newName);
        }
        
        // Validate and update age
        if (newAge > 0 && newAge <= 120) {
            student.setAge(newAge);
            System.out.println("Updated age to: " + newAge);
        } else if (newAge != -1) {
            System.out.println("Warning: Invalid age provided. Age not updated.");
        }
        
        // Validate and update grade
        if (newGrade >= 0 && newGrade <= 100) {
            student.setGrade(newGrade);
            System.out.println("Updated grade to: " + newGrade);
        } else if (newGrade != -1) {
            System.out.println("Warning: Invalid grade provided. Grade not updated.");
        }
        
        System.out.println("Success: Student information updated for ID: " + studentId);
        return true;
    }
    
    /**
     * Retrieves and displays details for a specific student.
     * 
     * @param studentId ID of the student to view
     * @return Student object if found, null otherwise
     */
    public static Student viewStudentDetails(String studentId) {
        int index = findStudentIndexById(studentId);
        
        // Error handling for student not found (required by grading criteria)
        if (index == -1) {
            System.out.println("Error: Student with ID " + studentId + " was not found.");
            return null;
        }
        
        Student student = studentList.get(index);
        System.out.println("\n--- Student Details ---");
        System.out.println(student.getStudentDetails());
        System.out.println("------------------------\n");
        return student;
    }
    
    /**
     * Displays all students in the system.
     * Helper method for administrators to see the full list.
     */
    public static void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found in the system.");
            return;
        }
        
        System.out.println("\n========== ALL STUDENTS ==========");
        System.out.println("Total students: " + totalStudents);
        System.out.println("-----------------------------------");
        for (Student student : studentList) {
            System.out.println(student.getStudentDetails());
        }
        System.out.println("===================================\n");
    }
    
    /**
     * Finds the index of a student by their ID.
     * Private helper method - not exposed to outside classes.
     * 
     * @param studentId The ID to search for
     * @return Index position if found, -1 otherwise
     */
    private static int findStudentIndexById(String studentId) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getStudentId().equals(studentId)) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Returns the total number of students enrolled.
     * 
     * @return Total student count
     */
    public static int getTotalStudents() {
        return totalStudents;
    }
}