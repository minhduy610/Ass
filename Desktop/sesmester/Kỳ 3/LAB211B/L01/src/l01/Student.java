/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package l01;

/**
 * L01 - Student Manager
 * 
 * This class represents a student record in the student management system.
 * It stores detailed information about each student, including the student ID,
 * name, semester, and course name. It also provides methods for accessing,
 * modifying, and displaying student information in a standardized format.
 * 
 * The class includes full documentation for each field, constructor, getter,
 * setter, and the overridden toString method.
 * 
 * @author Ho Minh Duy - CE190378
 * @since 2025-05-29
 */
public class Student {
    // The unique identifier for the student (e.g., "SV12345")
    private String id;

    // The full name of the student (e.g., "Nguyen Van A")
    private String name;

    // The semester number in which the student is currently enrolled (1 to 9)
    private int semester;

    // The name of the course that the student is taking (e.g., "Java", ".Net", or "C/C++")
    private String courseName;

    /**
     * Constructor for the Student class.
     * Initializes a student record with the provided ID, name, semester, and course name.
     * 
     * @param id The student's ID (must be a non-null, unique identifier string)
     * @param name The student's full name (e.g., "Nguyen Van A")
     * @param semester The semester number (should be between 1 and 9)
     * @param courseName The name of the course the student is taking (e.g., "Java", ".Net", or "C/C++")
     */
    public Student(String id, String name, int semester, String courseName) {
        this.id = id;                // Assign the student's ID
        this.name = name;            // Assign the student's name
        this.semester = semester;    // Assign the student's semester number
        this.courseName = courseName; // Assign the student's course name
    }

    /**
     * Retrieves the student's ID.
     * 
     * @return The student's ID as a String.
     */
    public String getId() {
        return id;
    }

    /**
     * Retrieves the student's full name.
     * 
     * @return The student's name as a String.
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the student's current semester.
     * 
     * @return The semester number as an integer.
     */
    public int getSemester() {
        return semester;
    }

    /**
     * Retrieves the name of the course the student is taking.
     * 
     * @return The course name as a String.
     */
    public String getCourseName() {
        return courseName;
    }

    /**
     * Updates the student's ID.
     * 
     * @param id The new student ID to set.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Updates the student's full name.
     * 
     * @param name The new student name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Updates the student's semester number.
     * 
     * @param semester The new semester number to set (should be between 1 and 9).
     */
    public void setSemester(int semester) {
        this.semester = semester;
    }

    /**
     * Updates the student's course name.
     * 
     * @param courseName The new course name to set (e.g., "Java", ".Net", or "C/C++").
     */
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    /**
     * Returns a string representation of the student object.
     * The format is: ID;Name;Semester;CourseName
     * 
     * Example output: "SV12345;Nguyen Van A;3;Java"
     * 
     * @return A formatted string containing the student's details.
     */
    @Override
    public String toString() {
        return String.format("%s;%s;%d;%s", 
                this.id,         // Student ID
                this.name,       // Student Name
                this.semester,   // Semester Number
                this.courseName  // Course Name
        );
    }
}
