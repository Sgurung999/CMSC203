/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: CustomInputMismatchException is thrown when the user types
 *   something that is not a whole number.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java 21
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Samik Gurung
 */

import java.util.InputMismatchException;

/**
 * Custom exception class for input mismatches.
 */
public class CustomInputMismatchException extends InputMismatchException {

    /**
     * Creates the exception with a message.
     * @param message the error message
     */
    public CustomInputMismatchException(String message) {
        super(message);
    }
}