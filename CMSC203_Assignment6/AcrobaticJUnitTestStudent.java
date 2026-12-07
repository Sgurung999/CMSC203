/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit tests for the Acrobatic class.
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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Student tests for Acrobatic. */
public class AcrobaticJUnitTestStudent {

    private Acrobatic worker;

    @BeforeEach
    void setUp() {
        worker = new Acrobatic("Sam Lee", 28, 4, "Juggler");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Sam Lee", worker.getName());
        assertEquals(28, worker.getAge());
        assertEquals(4, worker.getYearsWorked());
        assertEquals("Juggler", worker.getJob());
    }

    @Test
    void testZeroYearsWorked() {
        Acrobatic newWorker = new Acrobatic("Ana Ruiz", 18, 0, "Helper");
        assertEquals(0, newWorker.getYearsWorked());
    }

    @Test
    void testToString() {
        String expected = "Name: Sam Lee\nAge: 28\nYears Worked: 4\nJob: Juggler";
        assertEquals(expected, worker.toString());
    }

    @Test
    void testIsAPerson() {
        assertTrue(worker instanceof Person);
    }
}