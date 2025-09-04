package L01;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The `MyLibrary` class provides a collection of utility methods for input
 * validation and data manipulation, primarily designed for use within a student
 * management system. It encapsulates various input-related functionalities,
 * ensuring that user inputs meet specific criteria, such as format, content,
 * and logical constraints (e.g., date ranges). This class aims to centralize
 * common validation logic, promoting code reusability and maintainability
 * across the application.
 *
 * @author Vo Anh Ben - CE190709
 * <L01>
 */
public class MyLibrary {

    /**
     * A static `Scanner` object used for reading input from the console. This
     * ensures that only one `Scanner` instance is created and shared across all
     * methods in this utility class, preventing resource leaks and potential
     * issues with multiple `Scanner` instances.
     */
    private static final Scanner sc = new Scanner(System.in);

    /**
     * Prompts the user to enter an option and validates that the input is not
     * empty. This method repeatedly prompts the user until a non-empty string
     * is provided. It handles potential input errors by displaying an error
     * message.
     *
     * @param msg The message to display to the user, prompting for their
     * choice.
     * @param errorMsg The error message to display if the user's input is empty
     * or if an unexpected exception occurs during input.
     * @return The non-empty option entered by the user. The input is trimmed
     * (leading/trailing whitespace removed) but not converted to any specific
     * case.
     */
    public static String checkOption(String msg, String errorMsg) {
        String res = ""; // Initializes an empty string to store the user's input.
        while (true) { // Loops indefinitely until a valid (non-empty) input is received.
            try {
                System.out.print(msg); // Displays the provided prompt message to the console.
                res = sc.nextLine().trim(); // Reads the entire line of input from the console and trims whitespace.
                if (res.isEmpty()) { // Checks if the trimmed input string is empty.
                    // If empty, prints a specific error message for empty input.
                    System.out.println(">>> Choose cannot be empty! <<<");
                } else {
                    break; // If the input is not empty, it's valid, so break out of the loop.
                }
            } catch (Exception ex) {
                // Catches any unexpected exceptions that might occur during input reading
                // (e.g., issues with Scanner).
                // Prints a general error message provided as a parameter.
                System.out.println(errorMsg);
            }
        }
        return res; // Returns the validated, non-empty input string.
    }

    /**
     * Prompts the user to enter information for an update operation and
     * validates that the input is not empty. The input is converted to
     * uppercase and trimmed. This method is typically used when updating a
     * specific field, and the error message can dynamically include the name of
     * the field being updated.
     *
     * @param msg The message to display to the user, prompting for the
     * information.
     * @param errorMsg The general error message to display if an unexpected
     * exception occurs during input.
     * @param checkEmpty The specific field name (e.g., "Student Name",
     * "Semester") to be embedded in the "cannot be empty" error message.
     * @return The non-empty, uppercase, and trimmed information entered by the
     * user.
     */
    public static String checkInfoUpdate(String msg, String errorMsg, String checkEmpty) {
        String res = ""; // Initializes an empty string to store the user's input.
        while (true) { // Loops indefinitely until a valid (non-empty) input is received.
            try {
                System.out.print(msg); // Displays the provided prompt message to the console.
                res = sc.nextLine().toUpperCase().trim(); // Reads the input, converts to uppercase, and trims
                // whitespace.
                if (res.isEmpty()) { // Checks if the trimmed input string is empty.
                    // If empty, prints a formatted error message indicating which field cannot be
                    // empty.
                    System.out.println(String.format(">>> %s cannot be empty! <<<", checkEmpty));
                } else {
                    break; // If the input is not empty, it's valid, so break out of the loop.
                }
            } catch (Exception ex) {
                // Catches any unexpected exceptions that might occur during input reading.
                // Prints a general error message provided as a parameter.
                System.out.println(errorMsg);
            }
        }
        return res; // Returns the validated, non-empty, uppercase, and trimmed input string.
    }

    /**
     * Prompts the user to enter a student ID and validates the input against
     * specific formatting and logical rules. The ID cannot be empty, must start
     * with "CE", must be followed by exactly 6 digits, and the embedded 'K'
     * year (first two digits after "CE") must not exceed the calculated maximum
     * 'K' value based on the current year.
     *
     * @param msg The message to display to the user, prompting for the student
     * ID.
     * @param errorMsg The general error message to display if an unexpected
     * exception occurs during input (e.g., `NumberFormatException` if year
     * parsing fails).
     * @return The valid student ID entered by the user. The ID is converted to
     * uppercase and trimmed.
     */
    public static String checkID(String msg, String errorMsg) {
        String id = ""; // Initializes an empty string to store the user's input ID.
        while (true) { // Loops indefinitely until a valid ID is entered.
            try {
                System.out.print(msg); // Displays the prompt message for the student ID.
                id = sc.nextLine().toUpperCase().trim(); // Reads input, converts to uppercase, and trims whitespace.

                if (id.isEmpty()) { // Checks if the ID is empty.
                    System.out.println(">>> Student ID cannot be empty or null! <<<");
                } else if (!id.startsWith("CE")) { // Checks if the ID starts with "CE".
                    System.out.println(">>> Student ID must start with 2 letters CE! <<<");
                } else if (id.substring(2, id.length()).length() != 6) { // Checks if the numeric part after "CE" has
                    // exactly 6 digits.
                    System.out.println(">>> Student code must be in the correct format CExxxxxx (x is integer)!<<<");
                } else {
                    // Defines a base year and base 'K' value for calculating the maximum allowed
                    // 'K'.
                    int baseYear = 2025;
                    int baseK = 20;
                    LocalDate now = LocalDate.now(); // Gets the current date.
                    int currentYear = now.getYear(); // Gets the current year.
                    // Calculates the maximum allowed 'K' value based on the current year relative
                    // to the base year.
                    int maxK = baseK + (currentYear - baseYear);
                    // Parses the 'K' year (first two digits after "CE") from the user's input ID.
                    int userK = Integer.parseInt(id.substring(2, 4));

                    if (userK <= maxK) { // Checks if the user's 'K' year is within the allowed range.
                        break; // If all validations pass, break out of the loop.
                    } else {
                        // If the user's 'K' year is too high, prints an informative error message.
                        System.out.println(">>> Current student code must be K" + maxK + " or lower <<<");
                    }
                }
            } catch (NumberFormatException ex) {
                // Catches any exceptions that might occur during parsing (e.g., if
                // substring(2,4) is not a valid number).
                // Prints a general error message provided as a parameter.
                System.out.println(errorMsg);
            }
        }
        return id; // Returns the valid student ID.
    }

    /**
     * Formats a given string by converting the first character of each word to
     * uppercase and the remaining characters to lowercase. Words are delimited
     * by one or more whitespace characters. This method is useful for
     * standardizing names or titles.
     *
     * @param s The input string to be formatted (e.g., "vO aNh bEn").
     * @return The formatted string (e.g., "Vo Anh Ben"), with each word's first
     * letter capitalized and the rest in lowercase, and leading/trailing spaces
     * removed.
     */
    public static String upperFirstCharacterName(String s) {
        StringBuilder sb = new StringBuilder(); // Initializes a StringBuilder for efficient string concatenation.
        String[] ss = s.split("\\s+"); // Splits the input string into an array of words, using one or more spaces as
        // delimiters.

        for (String x : ss) { // Iterates through each word in the array.
            // Appends the uppercase version of the first character of the current word to
            // the StringBuilder.
            sb.append(Character.toUpperCase(x.charAt(0)));
            for (int i = 1; i < x.length(); i++) { // Iterates from the second character of the current word.
                // Appends the lowercase version of the remaining characters to the
                // StringBuilder.
                sb.append(Character.toLowerCase(x.charAt(i)));
            }
            sb.append(" "); // Appends a space after each processed word to separate them.
        }
        return sb.toString().trim(); // Converts the StringBuilder content to a String and trims any leading/trailing
        // spaces before returning.
    }

    /**
     * Checks if a given full name string contains at least two words, typically
     * representing a first name and a last name. It splits the input string by
     * one or more whitespace characters and verifies the number of resulting
     * parts.
     *
     * @param fullName The string representing the full name to be checked.
     * @return {@code true} if the full name contains two or more words;
     * {@code false} otherwise (e.g., if it's empty, null, or contains only one
     * word).
     */
    public static boolean checkFullName(String fullName) {
        // Split the fullName string by one or more whitespace characters.
        // "\\s+" is a regular expression that matches one or more whitespace
        // characters.
        String[] ss = fullName.split("\\s+");
        // If the resulting array has fewer than 2 elements, it means the full name
        // does not contain at least two separate words (e.g., "John" or "John ").
        if (ss.length < 2) {
            return false;
        }
        // If there are 2 or more elements, the full name is considered valid.
        return true;
    }

    /**
     * Prompts the user to enter a student name and performs several validation
     * checks. The name must not be empty, cannot contain special characters
     * (other than spaces), cannot consist solely of numbers, and cannot contain
     * any numerical digits. Valid input is then formatted using
     * `upperFirstCharacterName`.
     *
     * @param msg The message displayed to the user to prompt for input.
     * @param errorMsg The general error message displayed if an unexpected
     * exception occurs during input.
     * @return The valid and formatted student name entered by the user.
     */
    public static String checkName(String msg, String errorMsg) {
        String name = ""; // Initializes an empty string to store the validated name.
        while (true) { // Loops indefinitely until a valid name is entered.
            try {
                System.out.print(msg); // Displays the prompt message for the student name.
                String nameInput = sc.nextLine().trim(); // Reads the input and trims whitespace.

                if (nameInput.isEmpty()) { // Checks if the input is empty.
                    System.out.println(">>> Name cannot be empty! <<<");
                } else if (checkSpecialCharacter(nameInput)) { // Checks if the input contains any special characters
                    // (excluding spaces).
                    System.out.println(">> Name not contain special character! <<<");
                } else if (checkNumber(nameInput)) { // Checks if the input consists *only* of numbers (e.g., "123").
                    System.out.println(">>> Name cannot only numbers! <<<");
                } else if (!checkOnlyName(nameInput)) { // Checks if the input contains *any* numerical digits (e.g.,
                    // "John123").
                    System.out.println(">>> Name cannot contain numbers <<< ");
                } else {
                    // If all validations pass, format the name using upperFirstCharacterName and
                    // store it.
                    name = upperFirstCharacterName(nameInput);
                    if (checkFullName(name)) {
                        break; // Break out of the loop as a valid name has been obtained.
                    } else {
                        System.out.println(">>> Name must be full name! <<<");
                        continue;
                    }

                }
            } catch (Exception ex) {
                // Catches any unexpected exceptions during the input process and prints the
                // general error message.
                System.out.println(errorMsg);
            }
        }
        return name; // Returns the valid and formatted student name.
    }

    /**
     * Prompts the user to enter a student name and validates it against several
     * criteria. The name must not be empty, cannot contain special characters.
     *
     * @param msg The message displayed to the user as a prompt for input.
     * @param errorMsg The error message displayed for general input exceptions
     * (though specific validation errors have their own messages).
     * @return The validated student name as a String.
     */
    public static String checkFindName(String msg, String errorMsg) {
        String name = ""; // Initializes an empty string to store the validated name.
        while (true) { // Loops indefinitely until a valid name is entered.
            try {
                System.out.print(msg); // Displays the prompt message for the student name.
                String nameInput = sc.nextLine().trim(); // Reads the input and trims whitespace.

                if (nameInput.isEmpty()) { // Checks if the input is empty.
                    System.out.println(">>> Name cannot be empty! <<<");
                } else if (checkSpecialCharacter(nameInput)) { // Checks if the input contains any special characters
                    // (excluding spaces).
                    System.out.println(">> Name not contain special character! <<<");
                } else {
                    name = nameInput; // Assigns the validated input to the 'name' variable.
                    break; // Break out of the loop as a valid name has been obtained.
                }
            } catch (Exception ex) {
                // Catches any unexpected exceptions during the input process and prints the
                // general error message.
                System.out.println(errorMsg);
            }
        }
        return name; // Returns the valid and formatted student name.
    }

    /**
     * Validates a given student name string against a set of rules. The name
     * must not be empty, cannot contain special characters (other than spaces),
     * cannot consist solely of numbers, and cannot contain numerical digits.
     * This method is intended for programmatic validation of existing name
     * strings, rather than direct user input. Error messages are printed to the
     * console if validation fails.
     *
     * @param name The student name string to be validated.
     * @return {@code true} if the name is valid according to the rules,
     * {@code false} otherwise.
     */
    public static boolean checkName(String name) {
        try {
            if (name.isEmpty()) { // Checks if the input name is empty.
                System.out.println(">>> Name cannot be empty! <<<");
                return false; // Returns false if empty.
            } else if (checkSpecialCharacter(name)) { // Checks for special characters.
                System.out.println(">> Name not contain special character! <<<");
                return false; // Returns false if special characters are found.
            } else if (checkNumber(name)) { // Checks if the name consists *only* of numbers.
                System.out.println(">>> Name cannot only numbers! <<<");
                return false; // Returns false if it's purely numeric.
            } else if (!checkOnlyName(name)) { // Checks if the name contains *any* digits.
                System.out.println(">>> Name cannot contain numbers <<< ");
                return false; // Returns false if digits are found.
            } else {
                if (checkFullName(name)) {
                    return true; // Returns true if all validation checks pass.
                } else {
                    System.out.println(">>> Name must be full name! <<<"); // If user input not full name
                    return false;
                }
            }
        } catch (Exception ex) {
            // Catches any unexpected exceptions during the validation process (e.g., null
            // name).
            return false; // Returns false if an exception occurs during validation.
        }
    }

    /**
     * Checks if a given string contains any special characters. Special
     * characters are defined as any characters that are not letters (a-z, A-Z)
     * or whitespace. This method uses regular expressions for pattern matching.
     *
     * @param s The input string to be checked.
     * @return {@code true} if the string contains one or more special
     * characters, {@code false} otherwise (i.e., it contains only letters and
     * spaces).
     */
    public static boolean checkSpecialCharacter(String s) {
        // Defines a regular expression pattern to match any character that is NOT an
        // English letter (a-z, A-Z) or a whitespace character (\s).
        Pattern p = Pattern.compile("[^a-zA-Z0-9\\s]");
        // Creates a Matcher object to apply the pattern to the input string 's'.
        Matcher matcher = p.matcher(s);
        // Returns true if the matcher finds any subsequence of the input sequence that
        // matches the pattern (i.e., a special character is found).
        // Otherwise, returns false.
        return matcher.find();
    }

    /**
     * Checks if a given string can be successfully parsed into an integer. This
     * method is useful for determining if a string represents a valid numerical
     * value.
     *
     * @param s The input string to check.
     * @return {@code true} if the string can be converted to an integer without
     * a `NumberFormatException`, {@code false} otherwise.
     */
    public static boolean checkNumber(String s) {
        try {
            Integer.parseInt(s); // Attempts to convert the input string 's' into an integer.
            return true; // If the conversion is successful, the string is a valid integer, so return
            // true.
        } catch (NumberFormatException ex) {
            // If a NumberFormatException occurs, it means the string cannot be parsed into
            // an integer.
            return false; // In this case, return false.
        }
    }

    /**
     * Checks if a given string contains only non-digit characters. It iterates
     * through each character of the string to determine if any character is a
     * digit.
     *
     * @param s The input string to check.
     * @return {@code true} if the string contains no digits, {@code false} if
     * it contains at least one digit.
     */
    public static boolean checkOnlyName(String s) {
        // Iterates through each character of the input string 's'.
        for (int i = 0; i < s.length(); i++) {
            // Checks if the character at the current index 'i' is a digit.
            if (Character.isDigit(s.charAt(i))) {
                return false; // If a digit is found, the string does not contain *only* non-digits, so return
                // false immediately.
            }
        }
        return true; // If the loop completes without finding any digits, it means the string
        // contains only non-digit characters, so return true.
    }

    /**
     * Prompts the user to enter a semester and validates its format and logical
     * correctness. The semester must not be empty, must follow the "SPxx",
     * "SUxx", or "FAxx" format (where 'xx' are two digits representing the
     * year), and cannot represent a future semester relative to the current
     * date and time.
     *
     * @param msg The message to display to the user, prompting for the
     * semester.
     * @param errorMsg The general error message to display if an unexpected
     * exception occurs during input or the input is empty.
     * @return The valid and uppercase semester string entered by the user.
     */
    public static String checkSemester(String msg, String errorMsg) {
        String res = ""; // Initializes an empty string to store the validated semester.
        while (true) { // Loops indefinitely until a valid semester is entered.
            try {
                System.out.print(msg); // Displays the prompt message for the semester.
                res = sc.nextLine().toUpperCase().trim(); // Reads input, converts to uppercase, and trims whitespace.
                String p = "^(SU|SP|FA)(\\d{2})$"; // Regular expression pattern for valid semester format (e.g., SP25,
                // SU24, FA23).

                if (res.isEmpty()) { // Checks if the input string is empty.
                    System.out.println(errorMsg); // Prints the generic error message.
                    continue; // Continues to the next iteration of the loop to re-prompt.
                }
                if (!res.matches(p)) { // Checks if the input matches the defined semester pattern.
                    System.out.println(
                            ">>> Semester incorrect format, please input format semester SPxx, SUxx or FAxx! <<<");
                    continue; // Continues to the next iteration if the format is incorrect.
                }
                // --- Validate semester logic based on current date ---
                LinkedHashMap<String, Integer> mp = new LinkedHashMap<>(); // Map to associate semester prefixes with
                // numerical values for comparison.
                mp.put("SP", 1); // Spring semester (e.g., Jan-May)
                mp.put("SU", 2); // Summer semester (e.g., Jun-Aug)
                mp.put("FA", 3); // Fall semester (e.g., Sep-Dec)

                LocalDate now = LocalDate.now(); // Gets the current local date.
                int month = now.getMonthValue(); // Gets the current month as an integer (1-12).
                int currentYear = now.getYear() % 100; // Gets the last two digits of the current year (e.g., 25 for
                // 2025).
                // Determines the current semester based on the current month.
                String currentSemester = (month < 6) ? "SP" : (month < 9) ? "SU" : "FA";

                int userYear = Integer.parseInt(res.substring(2, 4)); // Parses the two-digit year from the user's
                // semester input.
                String userSemester = res.substring(0, 2); // Extracts the two-letter semester prefix from the user's
                // input.

                if (userYear > currentYear) { // Checks if the user entered a year greater than the current year.
                    System.out.println(String.format(">>> Do not enter a semester greater than %s%d! <<<",
                            currentSemester, currentYear));
                    continue; // Continues to the next iteration if the year is in the future.
                }
                // If the user's year is the same as the current year, perform further semester
                // comparison.
                if (userYear == currentYear) {
                    int currentSemesterValue = mp.get(currentSemester); // Gets the numerical value of the current
                    // semester.
                    int userSemesterValue = mp.get(userSemester); // Gets the numerical value of the user's semester.
                    if (userSemesterValue > currentSemesterValue) { // Checks if the user's semester is in the future
                        // within the current year.
                        System.out.println(">>> Cannot enter a future semester of the same year! <<<");
                        continue; // Continues to the next iteration if the semester is in the future.
                    }
                }
                break; // If all format and logical validations pass, break out of the loop.

            } catch (NumberFormatException ex) {
                // Catches NumberFormatException if the year part of the semester input is not a
                // valid number.
                // Prints the general error message provided as a parameter.
                System.out.println(errorMsg);
            } catch (Exception ex) {
                // Catches any other unexpected exceptions during the process.
                System.out.println(errorMsg);
            }
        }
        return res; // Returns the valid and uppercase semester string.
    }

    /**
     * Validates a given semester string for its format and logical correctness
     * without prompting the user. The semester must not be empty, must adhere
     * to the "SPxx", "SUxx", or "FAxx" pattern, and cannot represent a future
     * semester compared to the current date. Error messages are printed to the
     * console if validation fails.
     *
     * @param semester The semester string to be validated.
     * @return {@code true} if the semester string is valid, {@code false}
     * otherwise.
     */
    public static boolean checkSemester(String semester) {
        String p = "^(SU|SP|FA)(\\d{2})$"; // Regular expression pattern for valid semester format.
        if (semester.isEmpty()) { // Checks if the input semester string is empty.
            System.out.println(">>> Semester cannot be empty! <<<");
            return false; // Returns false if empty.
        }
        if (!semester.matches(p)) { // Checks if the semester string matches the defined format pattern.
            System.out.println(">>> Semester incorrect format, please input format semester SPxx, SUxx or FAxx! <<<");
            return false; // Returns false if the format is incorrect.
        }
        try {
            // --- Validate semester logic based on current date ---
            LinkedHashMap<String, Integer> mp = new LinkedHashMap<>(); // Map to associate semester prefixes with
            // numerical values.
            mp.put("SP", 1); // Spring semester
            mp.put("SU", 2); // Summer semester
            mp.put("FA", 3); // Fall semester

            LocalDate now = LocalDate.now(); // Gets the current local date.
            int month = now.getMonthValue(); // Gets the current month as an integer.
            int currentYear = now.getYear() % 100; // Gets the last two digits of the current year.
            // Determines the current semester based on the current month.
            String currentSemester = (month < 6) ? "SP" : (month < 9) ? "SU" : "FA";
            int userYear = Integer.parseInt(semester.substring(2, 4)); // Parses the two-digit year from the semester
            // string.
            String userSemester = semester.substring(0, 2); // Extracts the two-letter semester prefix from the semester
            // string.
            if (userYear > currentYear) { // Checks if the user's year is greater than the current year.
                System.out.println(String.format(">>> Do not enter a semester greater than %s%d! <<<", currentSemester,
                        currentYear));
                return false; // Returns false if the year is in the future.
            }
            // If the user's year is the same as the current year, perform further semester
            // comparison.
            if (userYear == currentYear) {
                int currentSemesterValue = mp.get(currentSemester); // Gets numerical value of current semester.
                int userSemesterValue = mp.get(userSemester); // Gets numerical value of user's semester.
                if (userSemesterValue > currentSemesterValue) { // Checks if the user's semester is in the future within
                    // the current year.
                    System.out.println(">>> Cannot enter a future semester of the same year! <<<");
                    return false; // Returns false if the semester is in the future.
                }
            }
            return true; // Returns true if all validations pass.

        } catch (NumberFormatException ex) {
            // Catches NumberFormatException if the year part of the semester string is not
            // a valid number.
            System.out.println(">>> Semester incorrect format! <<<");
            return false; // Returns false on parsing error.
        } catch (Exception ex) {
            // Catches any other unexpected exceptions during the process.
            System.out.println(">>> An unexpected error occurred during semester validation. <<<");
            return false;
        }
    }

    /**
     * Prompts the user to enter a course name and validates that it is one of
     * the accepted values: "Java", ".Net", or "C/C++". The input is handled
     * case-insensitively during validation, but the returned value will be in
     * its canonical capitalized form.
     *
     * @param msg The message to display to the user, prompting for the course
     * name.
     * @param errorMsg The general error message to display if an unexpected
     * exception occurs during input or the input is empty.
     * @return The validated and correctly capitalized course name (e.g.,
     * "Java", ".Net", or "C/C++").
     */
    public static String checkCourseName(String msg, String errorMsg) {
        String res = ""; // Initializes an empty string to store the validated course name.
        while (true) { // Loops indefinitely until a valid course name is entered.
            try {
                System.out.print(msg); // Displays the prompt message for the course name.
                String input = sc.nextLine().toLowerCase().trim(); // Reads input, converts to lowercase, and trims
                // whitespace.

                if (input.isEmpty()) { // Checks if the input string is empty.
                    System.out.println(errorMsg); // Prints the generic error message.
                    continue; // Continues to the next iteration to re-prompt.
                }
                // Defines a HashMap to map lowercase user inputs to their canonical capitalized
                // course names.
                HashMap<String, String> mp = new HashMap<>();
                mp.put("java", "Java");
                mp.put(".net", ".Net");
                mp.put("c/c++", "C/C++");
                String s = mp.get(input); // Attempts to retrieve the canonical name based on the lowercase input.

                if (s != null) { // If a matching canonical name is found (input is valid).
                    res = s; // Assign the canonical name to 'res'.
                    break; // Break out of the loop as a valid course name has been obtained.
                } else {
                    // If no match is found, prints an error message indicating allowed course
                    // names.
                    System.out.println(">>> Course name must be Java, .Net, C/C++ <<<");
                }
            } catch (Exception ex) {
                // Catches any unexpected exceptions during the input process and prints the
                // general error message.
                System.out.println(errorMsg);
            }
        }
        return res; // Returns the validated and capitalized course name.
    }

    /**
     * Validates a given course name string against a predefined list of
     * acceptable course names: "Java", ".Net", or "C/C++". The validation is
     * case-insensitive. This method is for programmatic validation rather than
     * direct user input. Error messages are printed to the console if
     * validation fails.
     *
     * @param course The course name string to be validated.
     * @return {@code true} if the course name is valid, {@code false}
     * otherwise.
     */
    public static boolean checkCourseName(String course) {
        try {
            if (course.isEmpty()) { // Checks if the input course name is empty.
                System.out.println(">>> Course Name cannot be empty or null! <<<");
                return false; // Returns false if empty.
            }
            // Defines a HashMap to map lowercase user inputs to their canonical capitalized
            // course names.
            HashMap<String, String> mp = new HashMap<>();
            mp.put("java", "Java");
            mp.put(".net", ".Net");
            mp.put("c/c++", "C/C++");
            // Attempts to retrieve the canonical name based on the lowercase version of the
            // provided course name.
            String s = mp.get(course.toLowerCase());

            if (s != null) { // If a matching canonical name is found (course is valid).
                return true; // Returns true.
            } else {
                // If no match is found, prints an error message indicating allowed course
                // names.
                System.out.println(">>> Course name must be Java, .Net, C/C++ <<<");
                return false; // Returns false.
            }
        } catch (Exception ex) {
            // Catches any unexpected exceptions during the validation process (e.g., null
            // course name).
            System.out.println(">>> Course Name cannot be empty or null! <<<");
            return false; // Returns false on exception.
        }
    }

}
