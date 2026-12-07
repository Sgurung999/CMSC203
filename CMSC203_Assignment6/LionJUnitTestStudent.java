/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit tests for the Lion class.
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

/** Student tests for Lion. */
public class LionJUnitTestStudent {

    private Lion animal;

    @BeforeEach
    void setUp() {
        animal = new Lion("Nala", 0, "Panthera leo", "Tan");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Nala", animal.getName());
        assertEquals(0, animal.getAge());
        assertEquals("Panthera leo", animal.getSpecies());
        assertEquals("Tan", animal.getColor());
    }

    @Test
    void testEqualsSameFields() {
        assertEquals(animal, new Lion("Nala", 0, "Panthera leo", "Tan"));
    }

    @Test
    void testNotEqualsDifferentFields() {
        assertNotEquals(animal, new Lion("Other", 0, "Panthera leo", "Tan"));
        assertNotEquals(animal, new Lion("Nala", 1, "Panthera leo", "Tan"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Nala");
    }

    @Test
    void testToStringContainsFields() {
        String text = animal.toString();
        assertTrue(text.contains("Nala"));
        assertTrue(text.contains("0"));
        assertTrue(text.contains("Panthera leo"));
        assertTrue(text.contains("Tan"));
    }

    @Test
    void testIsAnAnimal() {
        assertTrue(animal instanceof Animal);
    }
}