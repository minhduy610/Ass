/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package l01; // Specifies the package name, organizing the class under the LQ1 namespace

// Import necessary Java libraries
import java.io.BufferedReader; // Imports BufferedReader for efficient reading of text from a file
import java.io.BufferedWriter; // Imports BufferedWriter for efficient writing of text to a file
import java.io.FileReader;     // Imports FileReader for opening a file for reading
import java.io.FileWriter;     // Imports FileWriter for opening a file for writing
import java.io.IOException;    // Imports IOException for handling input/output exceptions
import java.util.ArrayList;    // Imports ArrayList for storing dynamic lists of Student objects
import java.util.Collections;  // Imports Collections for sorting lists
import java.util.Comparator;   // Imports Comparator for defining custom sorting logic
import java.util.HashMap;      // Imports HashMap for storing key-value pairs (used in report generation)
import java.util.HashSet;      // Imports HashSet for storing unique ID-name-semester-course combinations
import java.util.InputMismatchException; // Imports InputMismatchException for handling invalid scanner inputs
import java.util.Scanner;      // Imports Scanner for reading user input from the console

/**
 * L01 - title: Create a Java console program to manage students
 *
 * @Author: Ho Minh Duy - CE190378
 * @since : 2025-06-15
 */
public class StudentManager { // Defines the StudentManager class to manage student records

    private ArrayList<Student> students; // Declares an ArrayList to store all Student objects
    private Scanner sc = new Scanner(System.in); // Initializes a Scanner object for reading console input
    private HashSet<String> studentKeySet; // Declares a HashSet to store unique ID-name-semester-course combinations
    private String fileName = "InfStudent.txt"; // Specifies the file name for storing student data

    /**
     * Constructor for StudentManager class Initializes student list and unique
     * ID-semester-course set
     */
    public StudentManager() { // Constructor for the StudentManager class
        this.students = new ArrayList<>(); // Initializes an empty ArrayList to store Student objects
        this.studentKeySet = new HashSet<>(); // Initializes an empty HashSet for unique combinations
    }

    /**
     * Method to check if the student name contains invalid characters
     *
     * @param name Student name to validate
     * @return true if name is valid, false otherwise
     */
    public boolean checkError(String name) { // Method to validate a student's name
        name = name.trim(); // Removes leading and trailing whitespace from the name
        if (name.contains("  ")) { // Checks for multiple consecutive spaces in the name
            return false; // Returns false if multiple spaces are found (invalid name)
        }
        for (int i = 0; i < name.length(); i++) { // Iterates through each character in the name
            char ch = name.charAt(i); // Retrieves the character at the current index
            if (!Character.isLetter(ch) && ch != ' ') { // Checks if the character is neither a letter nor a single space
                return false; // Returns false if invalid characters (e.g., numbers, special characters) are found
            }
        }
        return true; // Returns true if the name is valid (contains only letters and single spaces)
    }

    /**
     * Method to check if a student ID already exists but is associated with a
     * different name
     *
     * @param id Student ID to check
     * @param name Student name to compare
     * @return true if ID is valid or matches existing name; false if name
     * differs
     */
    public boolean isIdExistsWithDifferentName(String id, String name) { // Method to ensure ID-name consistency
        for (Student s : students) { // Iterates through all students in the list
            if (s.getId().equalsIgnoreCase(id) && !s.getName().equalsIgnoreCase(name)) { // Checks if ID exists with a different name (case-insensitive)
                return false; // Returns false if the ID is associated with a different name
            }
        }
        return true; // Returns true if the ID is new or matches the same name
    }

    /**
     * Method to create new student records by reading from the console
     */
    public void createStudent() { // Method to create new student records via console input
        System.out.println("\n--- Create Student Records ---"); // Prints a header for the create student section

        while (true) { // Starts an infinite loop to allow multiple student creations
            String id; // Declares variable to store the student ID
            String name; // Declares variable to store the student name

            while (true) { // Starts a loop to validate student ID input
                System.out.print("Enter student ID (e.g., SV1, SV12345): "); // Prompts user to enter a student ID
                id = sc.nextLine().trim().toUpperCase(); // Reads the ID, trims whitespace, and converts to uppercase
                if (id.isEmpty()) { // Checks if the ID is empty
                    System.out.println("Invalid ID! ID cannot be empty."); // Prints error message for empty ID
                    continue; // Continues the loop to re-prompt for ID
                }
                if (!id.matches("^SV\\d{1,5}$")) { // Checks if ID matches the pattern SV followed by 1-5 digits
                    System.out.println("Student ID must start with 'SV' followed by 1 to 5 digits."); // Prints error for invalid ID format
                    continue; // Continues the loop to re-prompt for ID
                }
                break; // Breaks the loop if the ID is valid
            }

            while (true) { // Starts a loop to validate student name input
                System.out.print("Enter student name: "); // Prompts user to enter a student name
                name = sc.nextLine().trim(); // Reads the name and trims whitespace
                if (name.isEmpty()) { // Checks if the name is empty
                    System.out.println("Student name must not be empty."); // Prints error message for empty name
                    continue; // Continues the loop to re-prompt for name
                }
                if (!checkError(name)) { // Validates name using checkError method (checks for invalid characters)
                    System.out.println("Student name cannot contain multiple spaces, numbers or special characters."); // Prints error for invalid characters
                    continue; // Continues the loop to re-prompt for name
                }
                if (!name.matches("^[A-Z][a-z]*( [A-Z][a-z]*)*$")) { // Checks if each word in the name starts with a capital letter
                    System.out.println("Each word in the name must start with a capital letter."); // Prints error for incorrect capitalization
                    continue; // Continues the loop to re-prompt for name
                }
                break; // Breaks the loop if the name is valid
            }

            if (!isIdExistsWithDifferentName(id, name)) { // Checks if the ID already exists with a different name
                System.out.println("This ID already exists but with a different name! Please re-enter."); // Prints error for ID-name mismatch
                continue; // Continues the outer loop to re-enter ID and name
            }

            while (true) { // Starts a loop to allow multiple semester-course entries for the same student
                int semester; // Declares variable to store the semester
                String course; // Declares variable to store the course name

                while (true) { // Starts a loop to validate semester input
                    System.out.print("Enter semester (1-9): "); // Prompts user to enter a semester
                    String input = sc.nextLine().trim(); // Reads the input and trims whitespace
                    if (input.isEmpty()) { // Checks if the semester input is empty
                        System.out.println("Semester must not be empty."); // Prints error for empty input
                        continue; // Continues the loop to re-prompt for semester
                    }
                    try { // Attempts to parse the input as an integer
                        semester = Integer.parseInt(input); // Converts the input to an integer
                        if (semester >= 1 && semester <= 9) { // Checks if the semester is between 1 and 9
                            break; // Breaks the loop if the semester is valid
                        } else { // If the semester is out of range
                            System.out.println("Semester must be between 1 and 9."); // Prints error for invalid range
                        }
                    } catch (NumberFormatException e) { // Catches non-integer input
                        System.out.println("Invalid input! Please enter a number."); // Prints error for invalid input
                    }
                }

                // --- Nhập course ---
                while (true) { // Starts a loop to validate course input
                    System.out.print("Enter course name (Java, .Net, C/C++): "); // Prompts user to enter a course name
                    course = sc.nextLine().trim(); // Reads the course name and trims whitespace
                    if (course.isEmpty()) { // Checks if the course input is empty
                        System.out.println("Course must not be empty."); // Prints error for empty input
                        continue; // Continues the loop to re-prompt for course
                    }
                    if (!course.matches("Java|\\.Net|C/C\\+\\+")) { // Checks if the course is one of Java, .Net, or C/C++
                        System.out.println("Course must be 'Java', '.Net', or 'C/C++'."); // Prints error for invalid course
                        continue; // Continues the loop to re-prompt for course
                    }
                    break; // Breaks the loop if the course is valid
                }

                String key = String.format("%s;%s;%d;%s", id, name, semester, course); // Creates a unique key for ID-name-semester-course combination
                if (studentKeySet.contains(key)) { // Checks if the combination already exists in the HashSet
                    System.out.printf("Error: Student %s (ID: %s) is already registered for %s in semester %d%n",
                            name, id, course, semester); // Prints error if the combination is a duplicate
                    break; // Breaks the inner loop to stop adding semester-course entries for this student
                } else { // If the combination is unique
                    Student student = new Student(id, name, semester, course); // Creates a new Student object with the provided details
                    students.add(student); // Adds the Student object to the students list
                    studentKeySet.add(key); // Adds the unique key to the HashSet
                    System.out.printf("Student %s (ID: %s) added successfully.%n", name, id); // Prints success message
                }

                System.out.print("Do you want to add another semester & course for this student? (Y/N): "); // Prompts user to add another semester-course entry
                String choice = sc.nextLine().trim().toLowerCase(); // Reads the choice, trims whitespace, and converts to lowercase
                if (choice.equals("y")) { // If user chooses 'Y' to add another entry
                    continue; // Continues the loop to add another semester-course
                } else if (choice.equals("n")) { // If user chooses 'N' to stop
                    break; // Breaks the loop to finish entries for this student
                } else { // If the input is invalid
                    System.out.println("Invalid input!"); // Prints error for invalid input
                    break; // Breaks the loop to avoid infinite prompting
                }
            }

            if (students.size() < 10) { // Checks if fewer than 10 students have been created
                System.out.println("You need to create at least 10 students. Continue creating..."); // Informs user they must create at least 10 students
            } else { // If at least 10 students have been created
                while (true) { // Starts a loop to validate the stop/continue choice
                    System.out.print("Do you want to stop creating students now? (Y/N): "); // Prompts user to stop creating students
                    String stop = sc.nextLine().trim().toLowerCase(); // Reads the choice, trims whitespace, and converts to lowercase
                    if (stop.equals("y")) { // If user chooses 'Y' to stop
                        return; // Exits the method, stopping student creation
                    } else if (stop.equals("n")) { // If user chooses 'N' to continue
                        break; // Breaks the loop to continue creating a new student
                    } else { // If the input is invalid
                        System.out.println("Invalid input! Please enter Y or N."); // Prints error for invalid input
                    }
                }
            }
        }
    }

    /**
     * Method to search for students by name and display them sorted
     * alphabetically
     */
    public void findAndSortStudent() { // Method to search for students by name and display them sorted
        if (students == null || students.isEmpty()) { // Checks if the students list is null or empty
            System.out.println("No students available! Please create students first."); // Prints error if no students exist
            return; // Exits the method if no students are available
        }

        System.out.println("Enter student name to search: "); // Prompts user to enter a search name
        String searchName = sc.nextLine().trim(); // Reads the search name and trims whitespace

        ArrayList<Student> matchingStudents = new ArrayList<>(); // Creates a list to store students matching the search

        // Search for students whose name starts with the search input
        for (Student student : students) { // Iterates through all students
            if (student.getName().toLowerCase().startsWith(searchName.toLowerCase())) { // Checks if student name starts with search term (case-insensitive)
                matchingStudents.add(student); // Adds matching student to the list
            }
        }

        if (matchingStudents.isEmpty()) { // Checks if no students matched the search
            System.out.println("No students found with name containing '" + searchName + "'."); // Prints message if no matches are found
            return; // Exits the method if no matches
        }

        // Sort matching students alphabetically by name
        Collections.sort(matchingStudents, new Comparator<Student>() { // Sorts the matching students list using a custom Comparator
            @Override
            public int compare(Student s1, Student s2) { // Defines the comparison logic
                return s1.getName().compareToIgnoreCase(s2.getName()); // Compares student names case-insensitively
            }
        });

        // Display header of the table
        System.out.println("\n--- Matching Students (Sorted by Name) ---"); // Prints header for the search results
        System.out.println("+-----+----------------------+--------+---------+"); // Prints table header border
        System.out.println("| No. | Student name         | Course | Semester|"); // Prints table column headers
        System.out.println("+-----+----------------------+--------+---------+"); // Prints table separator

        // Display each matching student in formatted row
        int index = 1; // Initializes row number for the table
        for (Student student : matchingStudents) { // Iterates through matching students
            System.out.printf("| %-3d | %-20s | %-6s | %-7d |%n",
                    index++, student.getName(), student.getCourseName(), student.getSemester()); // Prints formatted row with index, name, course, and semester
        }

        System.out.println("+-----+----------------------+--------+---------+"); // Prints table footer border
        System.out.println("--- End of List ---"); // Prints footer for the search results
    }

    /**
     * This method allows user to update or delete a student by ID. If the ID
     * exists, the user can choose to change the student's semester/course or
     * delete the student.
     */
    // Defines a public method to update or delete a student record
    public void updateOrDeleteStudent() {
        // Checks if the student list is null or empty
        if (students == null || students.isEmpty()) {
            // Prints a message if no students are available
            System.out.println("No students available! Please create students first.");
            // Exits the method if the condition is true
            return;
        }

        // Prints a header for the update/delete section
        System.out.println("\n--- Update or Delete Student ---");
        // Prompts the user to enter a student ID
        System.out.print("Enter student ID to find: ");
        // Reads the input ID and converts it to uppercase for consistency
        String idToFind = sc.nextLine().toUpperCase(); // Normalize input to uppercase

        // Creates an ArrayList to store indexes of students with matching IDs
        ArrayList<Integer> matchingIndexes = new ArrayList<>();
        // Iterates through the students list to find matching IDs
        for (int i = 0; i < students.size(); i++) {
            // Checks if the current student's ID matches the input ID (case-insensitive)
            if (students.get(i).getId().equalsIgnoreCase(idToFind)) {
                // Adds the index of the matching student to the list
                matchingIndexes.add(i);
            }
        }

        // Checks if no students were found with the given ID
        if (matchingIndexes.isEmpty()) {
            // Prints a message indicating the student was not found
            System.out.println("Student with ID '" + idToFind + "' not found.");
            // Exits the method if no matches are found
            return;
        }

        // Prints a header for displaying found students
        System.out.println("\nFound Students:");
        // Prints a formatted table header
        System.out.printf("+----+----------------------+----------+-----------+\n");
        System.out.printf("| No | Name                 | Semester | Course    |\n");
        System.out.printf("+----+----------------------+----------+-----------+\n");
        // Iterates through the matching student indexes to display their details
        for (int i = 0; i < matchingIndexes.size(); i++) {
            // Retrieves the student object at the matching index
            Student s = students.get(matchingIndexes.get(i));
            // Prints the student's details in a formatted table row
            System.out.printf("| %-2d | %-20s | %-8d | %-9s |\n",
                    i + 1, s.getName(), s.getSemester(), s.getCourseName());
        }
        // Prints the table footer
        System.out.printf("+----+----------------------+----------+-----------+\n");

        // Prompts the user to select a student by number
        System.out.print("Select the student number to Update/Delete: ");
        // Initializes a variable to store the selected index
        int selectedIndex = -1;
        // Loops until a valid selection is made
        while (true) {
            try {
                // Reads and parses the user's input as an integer, adjusting for 1-based input
                selectedIndex = Integer.parseInt(sc.nextLine().trim()) - 1;
                // Checks if the selected index is within valid bounds
                if (selectedIndex >= 0 && selectedIndex < matchingIndexes.size()) {
                    // Breaks the loop if the selection is valid
                    break;
                } else {
                    // Prints an error message for invalid selection
                    System.out.println("Invalid selection. Please enter a valid number.");
                }
            } catch (NumberFormatException e) {
                // Handles non-numeric input by printing an error message
                System.out.println("Invalid input! Please enter a number.");
            }
        }

        // Gets the actual index in the students list from the selected matching index
        int targetIndex = matchingIndexes.get(selectedIndex);
        // Retrieves the target student object
        Student targetStudent = students.get(targetIndex);

        // Displays the selected student's current information
        System.out.println("\nSelected Student:");
        System.out.println("ID: " + targetStudent.getId());
        System.out.println("Name: " + targetStudent.getName());
        System.out.println("Semester: " + targetStudent.getSemester());
        System.out.println("Course: " + targetStudent.getCourseName());

        // Loops to handle the user's choice to update or delete
        while (true) {
            // Prompts the user to choose between updating or deleting
            System.out.println("Do you want to Update (U) or Delete (D) this student?");
            // Reads the user's choice
            String choice = sc.nextLine();

            // Handles the update option
            if (choice.equalsIgnoreCase("u")) {
                // Creates a HashSet to track existing student records for duplicate checking
                HashSet<String> existingStudent = new HashSet<>();
                // Populates the HashSet with keys of all students except the target
                for (int i = 0; i < students.size(); i++) {
                    if (i != targetIndex) {
                        // Adds a unique key (ID-semester-course) to the HashSet
                        existingStudent.add(students.get(i).getId().toUpperCase() + "-"
                                + students.get(i).getSemester() + "-"
                                + students.get(i).getCourseName().toUpperCase());
                    }
                }

                // Initializes a variable for the new semester
                int newSemester;
                // Loops to validate the new semester input
                while (true) {
                    // Prompts for a new semester, allowing Enter to keep the current value
                    System.out.print("Enter new semester (1-9, press ENTER to keep current - Semester: " + targetStudent.getSemester() + "): ");
                    // Reads the input
                    String input = sc.nextLine().trim();
                    // Checks if the input is empty to retain the current semester
                    if (input.isEmpty()) {
                        newSemester = targetStudent.getSemester();
                        break;
                    }
                    try {
                        // Parses the input as an integer
                        newSemester = Integer.parseInt(input);
                        // Validates that the semester is between 1 and 9
                        if (newSemester >= 1 && newSemester <= 9) {
                            break;
                        } else {
                            // Prints an error for invalid semester range
                            System.out.println("Invalid semester! Must be an integer between 1 and 9. Please try again.");
                        }
                    } catch (NumberFormatException e) {
                        // Handles non-numeric input for semester
                        System.out.println("Invalid input! Please enter a number for semester or press Enter. Please try again.");
                    }
                }

                // Initializes a variable for the new course
                String newCourse;
                // Loops to validate the new course input
                while (true) {
                    // Prompts for a new course name
                    System.out.print("Enter course name (Java, .Net, C/C++): ");
                    // Reads the input
                    String input = sc.nextLine().trim();
                    // Checks if the input is empty to retain the current course
                    if (input.isEmpty()) {
                        newCourse = targetStudent.getCourseName();
                        break;
                    }
                    // Validates the course name against allowed values
                    if (!input.matches("Java|\\.Net|C/C\\+\\+")) {
                        // Prints an error for invalid course name
                        System.out.println("Invalid course name! Must be 'Java', '.Net', or 'C/C++'. Please try again.");
                        continue;
                    }
                    // Assigns the valid course name
                    newCourse = input;
                    break;
                }

                // Creates a key for the updated student to check for duplicates
                String updateStudent = targetStudent.getId().toUpperCase() + "-"
                        + newSemester + "-" + newCourse.toUpperCase();
                // Checks if the updated student already exists
                if (existingStudent.contains(updateStudent)) {
                    // Prints an error if the student is already registered
                    System.out.println("This student is already registered.");
                    continue;
                }

                // Updates the student record in the list
                students.set(targetIndex, new Student(targetStudent.getId(), targetStudent.getName(), newSemester, newCourse));
                // Creates the old key for removal from the HashSet
                String oldKey = targetStudent.getId().toUpperCase() + "-"
                        + targetStudent.getSemester() + "-" + targetStudent.getCourseName().toUpperCase();
                // Removes the old key from the HashSet
                studentKeySet.remove(oldKey);
                // Adds the new key to the HashSet
                studentKeySet.add(updateStudent);

                // Prints a success message for the update
                System.out.println("Student information updated successfully.");
                // Exits the method after successful update
                return;
            } else if (choice.equalsIgnoreCase("d")) {
                // Handles the delete option
                // Creates the key for the student to be deleted
                String keyToDelete = targetStudent.getId().toUpperCase() + "-"
                        + targetStudent.getSemester() + "-" + targetStudent.getCourseName().toUpperCase();
                // Removes the key from the HashSet
                studentKeySet.remove(keyToDelete);
                // Removes the student from the list
                students.remove(targetIndex);
                // Prints a success message for deletion
                System.out.println("Student with ID " + idToFind + " deleted successfully.");
                // Exits the method after successful deletion
                return;
            } else {
                // Handles invalid input for the update/delete choice
                System.out.println("Invalid choice! Please enter 'U' for Update or 'D' for Delete.");
            }
        }
    }

    /**
     * This method loads student information from a file and populates the
     * students list. It ensures no duplicate ID-name-semester-course
     * combinations are added.
     */
    public void loadInfStudentFromFile() { // Method to load student data from the file
        students.clear(); // Clears the existing students list to avoid duplicates
        studentKeySet.clear(); // Clears the existing HashSet to avoid stale keys
        try { // Starts a try block to handle file I/O and parsing exceptions
            BufferedReader br = new BufferedReader(new FileReader(fileName)); // Opens the file for reading using BufferedReader
            String data; // Declares variable to store each line read from the file
            while ((data = br.readLine()) != null && !data.trim().isEmpty()) { // Reads lines until end of file or empty line
                String[] parts = data.split(";"); // Splits the line by semicolon delimiter
                if (parts.length == 4) { // Checks if the line has exactly 4 parts (ID, name, semester, course)
                    String id = parts[0].trim(); // Extracts and trims the student ID
                    String name = parts[1].trim(); // Extracts and trims the student name
                    int semester = Integer.parseInt(parts[2].trim()); // Parses and trims the semester as an integer
                    String course = parts[3].trim(); // Extracts and trims the course name

                    String key = String.format("%s;%s;%d;%s", id, name, semester, course); // Creates a unique key for the ID-name-semester-course combination

                    if (!studentKeySet.contains(key)) { // Checks if the combination is not already in the HashSet
                        students.add(new Student(id, name, semester, course)); // Adds a new Student object to the list
                        studentKeySet.add(key); // Adds the unique key to the HashSet
                    }
                }
            }
            br.close(); // Closes the BufferedReader to release resources
        } catch (IOException | NumberFormatException e) { // Catches file I/O or parsing exceptions
            System.out.println("Error loading student information from file: " + e.getMessage()); // Prints error message with exception details
        }
    }

    /**
     * This method saves all current student information to a file. Each student
     * is saved in one line using the toString() format.
     */
    public void saveInfStudentFromFile() { // Method to save student data to the file
        try { // Starts a try block to handle file I/O exceptions
            FileWriter fw = new FileWriter(fileName); // Creates a FileWriter to write to the specified file
            BufferedWriter bw = new BufferedWriter(fw); // Wraps FileWriter with BufferedWriter for efficient writing
            for (int i = 0; i < students.size(); i++) { // Iterates through all students in the list
                bw.write(students.get(i).toString()); // Writes the student's toString() representation to the file
                bw.newLine(); // Adds a newline after each student record
            }
            bw.close(); // Closes the BufferedWriter to flush data and release resources
        } catch (IOException e) { // Catches file I/O exceptions
            System.out.println("Error saving information student to file."); // Prints error message for file writing failure
        }
    }

    /**
     * This method generates and displays a report summarizing student
     * enrollments. It shows how many times each student has registered for each
     * course.
     */
    public void generateReport() { // Method to generate a report of student course enrollments
        if (students == null || students.isEmpty()) { // Checks if the students list is null or empty
            System.out.println("No students available to generate a report. Please create students first."); // Prints error if no students exist
            return; // Exits the method if no students are available
        }

        HashMap<String, Integer> courseCounts = new HashMap<>(); // Creates a HashMap to count enrollments per ID-course pair
        HashMap<String, String> idToName = new HashMap<>(); // Creates a HashMap to map student IDs to names

        // Count enrollments per student ID and course, and map ID to name
        for (Student student : students) { // Iterates through all students
            String key = student.getId().toUpperCase() + "-" + student.getCourseName().toUpperCase(); // Creates a key using ID and course (uppercase for consistency)
            courseCounts.put(key, courseCounts.getOrDefault(key, 0) + 1); // Increments the count for the ID-course pair
            idToName.put(student.getId().toUpperCase(), student.getName()); // Maps the student ID to their name
        }

        System.out.println("\n--- Student Course Enrollment Report ---"); // Prints header for the report
        System.out.println("+-----+----------------------+--------+-----------------+"); // Prints table header border
        System.out.println("| No. | Student name         | Course | Total of course |"); // Prints table column headers (no ID as per requirement)
        System.out.println("+-----+----------------------+--------+-----------------+"); // Prints table separator

        ArrayList<String> counted = new ArrayList<>(); // Creates a list to track printed ID-course pairs
        int reportIndex = 1; // Initializes row number for the report

        // Generate report by iterating through unique ID-course pairs
        for (String key : courseCounts.keySet()) { // Iterates through all keys in courseCounts
            if (!counted.contains(key)) { // Checks if the ID-course pair has not been printed yet
                counted.add(key); // Adds the key to the printed list
                String[] parts = key.split("-"); // Splits the key into ID and course
                String id = parts[0]; // Extracts the student ID
                String course = parts[1]; // Extracts the course name
                String name = idToName.get(id); // Retrieves the student name using the ID
                int totalCourses = courseCounts.get(key); // Gets the total enrollments for this ID-course pair
                System.out.printf("| %-3d | %-20s | %-6s | %-15d |%n",
                        reportIndex++, name, course, totalCourses); // Prints formatted row with index, name, course, and count
            }
        }

        System.out.println("+-----+----------------------+--------+-----------------+"); // Prints table footer border
        checkStudentCourseOverLimit(); // Calls method to check for course limit violations
        System.out.println("--- End of Report ---"); // Prints footer for the report
    }

    /**
     * This method checks if any student has taken the same course more than 3
     * times. If found, it asks whether to delete all their records from the
     * system and file.
     */
    public void checkStudentCourseOverLimit() { // Method to check for students exceeding course enrollment limits
        HashMap<String, Integer> courseCount = new HashMap<>(); // Creates a HashMap to count enrollments per ID-course pair
        HashMap<String, String> idToName = new HashMap<>(); // Creates a HashMap to map student IDs to names

        for (Student s : students) { // Iterates through all students
            String key = s.getId().toUpperCase() + "-" + s.getCourseName().toUpperCase(); // Creates a key using ID and course (uppercase for consistency)
            courseCount.put(key, courseCount.getOrDefault(key, 0) + 1); // Increments the count for the ID-course pair
            idToName.put(s.getId().toUpperCase(), s.getName()); // Maps the student ID to their name
        }

        ArrayList<String> toRemoveIDs = new ArrayList<>(); // Creates a list to store IDs of students to be removed
        boolean hasViolation = false; // Initializes flag to track if any violations are found

        for (String key : courseCount.keySet()) { // Iterates through all keys in courseCount
            if (courseCount.get(key) > 3) { // Checks if the student has taken the course more than 3 times
                hasViolation = true; // Sets the violation flag to true
                String[] parts = key.split("-"); // Splits the key into ID and course
                String id = parts[0]; // Extracts the student ID
                String course = parts[1]; // Extracts the course name
                String name = idToName.get(id); // Retrieves the student name using the ID

                System.out.println("⚠️  Warning: Student " + name + " (ID: " + id + ") has taken course " + course + " more than 3 times."); // Prints warning for violation
                System.out.print("Do you want to delete this student from the system? (Y/N): "); // Prompts user to confirm deletion
                String confirm = sc.nextLine().trim().toLowerCase(); // Reads confirmation input, trims, and converts to lowercase

                if (confirm.equals("y")) { // If user confirms deletion
                    toRemoveIDs.add(id); // Adds the student ID to the removal list
                }
            }
        }

        for (String id : toRemoveIDs) { // Iterates through IDs marked for removal
            students.removeIf(s -> s.getId().equalsIgnoreCase(id)); // Removes all student records with the matching ID
            studentKeySet.removeIf(key -> key.toLowerCase().startsWith(id.toLowerCase() + ";")); // Removes all corresponding keys from the HashSet
            System.out.println("Deleted all records of student ID: " + id); // Prints success message for deletion
        }

        if (!toRemoveIDs.isEmpty()) { // Checks if any students were removed
            saveInfStudentFromFile(); // Saves the updated student list to the file
        }

        if (!hasViolation) { // Checks if no violations were found
            System.out.println("No student has taken any course more than 3 times."); // Prints message indicating no violations
        }
    }

    /**
     * This method starts the Student Management System menu and handles user
     * interaction.
     */
    public void run() { // Method to run the main menu of the Student Management System
        loadInfStudentFromFile(); // Loads existing student data from the file before displaying the menu

        while (true) { // Starts an infinite loop to keep the menu running
            System.out.println("\n--- Welcome to Student Management System ---"); // Prints the main menu header
            System.out.println("1. Create Students"); // Prints option 1: Create students
            System.out.println("2. Find and Sort Students"); // Prints option 2: Find and sort students
            System.out.println("3. Update/Delete Student"); // Prints option 3: Update or delete student
            System.out.println("4. Report Students"); // Prints option 4: Generate report
            System.out.println("5. Exit"); // Prints option 5: Exit the program
            System.out.print("Please enter your choice: "); // Prompts user to enter a menu choice

            int choice = -1; // Initializes choice variable to an invalid value
            try { // Starts a try block to handle invalid input
                choice = sc.nextInt(); // Reads the user's menu choice as an integer
                sc.nextLine(); // Consumes the newline character left by nextInt()
            } catch (InputMismatchException e) { // Catches non-integer input
                System.out.println("Invalid input! Please enter a number between 1 and 5."); // Prints error for invalid input
                sc.nextLine(); // Clears the scanner buffer
                continue; // Restarts the loop to re-prompt for choice
            }

            if (choice >= 1 && choice <= 5) { // Checks if the choice is within the valid range
                switch (choice) { // Switches based on the user's choice
                    case 1: // If user selects option 1
                        createStudent(); // Calls method to create new students
                        saveInfStudentFromFile(); // Saves the updated student list to the file
                        break; // Breaks the switch case
                    case 2: // If user selects option 2
                        findAndSortStudent(); // Calls method to search and sort students
                        break; // Breaks the switch case
                    case 3: // If user selects option 3
                        updateOrDeleteStudent(); // Calls method to update or delete a student
                        saveInfStudentFromFile(); // Saves the updated student list to the file
                        break; // Breaks the switch case
                    case 4: // If user selects option 4
                        generateReport(); // Calls method to generate the enrollment report
                        break; // Breaks the switch case
                    case 5: // If user selects option 5
                        System.out.println("Exiting Student Management System. Goodbye!"); // Prints exit message
                        return; // Exits the method, terminating the program
                }
            } else { // If the choice is not between 1 and 5
                System.out.println("Invalid choice! Please enter a number between 1 and 5."); // Prints error for invalid choice
            }
        }
    }
}
