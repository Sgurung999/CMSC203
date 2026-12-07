/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit tests for the CustomInputMismatchException class.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java 21
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Samik Gurung
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Student tests for CustomInputMismatchException. */
public class CustomInputMismatchExceptionJUnitTestStudent {

    @Test
    void testMessage() {
        CustomInputMismatchException e = new CustomInputMismatchException("Bad input");
        assertEquals("Bad input", e.getMessage());
    }

    @Test
    void testIsInputMismatchException() {
        CustomInputMismatchException e = new CustomInputMismatchException("Bad input");
        assertTrue(e instanceof java.util.InputMismatchException);
    }
}