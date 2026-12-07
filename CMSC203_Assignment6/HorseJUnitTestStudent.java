/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit tests for the Horse class.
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

/** Student tests for Horse. */
public class HorseJUnitTestStudent {

    private Horse animal;

    @BeforeEach
    void setUp() {
        animal = new Horse("Thunder", 7, "Arabian", "Black");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Thunder", animal.getName());
        assertEquals(7, animal.getAge());
        assertEquals("Arabian", animal.getSpecies());
        assertEquals("Black", animal.getColor());
    }

    @Test
    void testEqualsSameFields() {
        assertEquals(animal, new Horse("Thunder", 7, "Arabian", "Black"));
    }

    @Test
    void testNotEqualsDifferentFields() {
        assertNotEquals(animal, new Horse("Other", 7, "Arabian", "Black"));
        assertNotEquals(animal, new Horse("Thunder", 8, "Arabian", "Black"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Thunder");
    }

    @Test
    void testToStringContainsFields() {
        String text = animal.toString();
        assertTrue(text.contains("Thunder"));
        assertTrue(text.contains("7"));
        assertTrue(text.contains("Arabian"));
        assertTrue(text.contains("Black"));
    }

    @Test
    void testIsAnAnimal() {
        assertTrue(animal instanceof Animal);
    }
}