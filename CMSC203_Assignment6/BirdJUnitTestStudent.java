/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit tests for the Bird class.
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

/** Student tests for Bird. */
public class BirdJUnitTestStudent {

    private Bird animal;

    @BeforeEach
    void setUp() {
        animal = new Bird("Polly", 1, "Parrot", "Green");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Polly", animal.getName());
        assertEquals(1, animal.getAge());
        assertEquals("Parrot", animal.getSpecies());
        assertEquals("Green", animal.getColor());
    }

    @Test
    void testEqualsSameFields() {
        assertEquals(animal, new Bird("Polly", 1, "Parrot", "Green"));
    }

    @Test
    void testNotEqualsDifferentFields() {
        assertNotEquals(animal, new Bird("Other", 1, "Parrot", "Green"));
        assertNotEquals(animal, new Bird("Polly", 2, "Parrot", "Green"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Polly");
    }

    @Test
    void testToStringContainsFields() {
        String text = animal.toString();
        assertTrue(text.contains("Polly"));
        assertTrue(text.contains("1"));
        assertTrue(text.contains("Parrot"));
        assertTrue(text.contains("Green"));
    }

    @Test
    void testIsAnAnimal() {
        assertTrue(animal instanceof Animal);
    }
}