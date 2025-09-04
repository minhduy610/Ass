/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package l01;

/**
 * L01 - Title: Java console program for student management
 *
 * This is the main class that starts the program. It creates a StudentManager
 * object and runs the application.
 *
 * @author Ho Minh Duy - CE190378
 * @since 2025-06-15
 */
public class L01 {

    /**
     * Main method - Entry point of the program.
     *
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        StudentManager stu = new StudentManager(); // Create StudentManager object
        stu.run(); // Start the student management program
    }
}
