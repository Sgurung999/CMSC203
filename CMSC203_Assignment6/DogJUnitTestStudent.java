/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit tests for the Dog class.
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

/** Student tests for Dog. */
public class DogJUnitTestStudent {

    private Dog animal;

    @BeforeEach
    void setUp() {
        animal = new Dog("Rex", 3, "Beagle", "White");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Rex", animal.getName());
        assertEquals(3, animal.getAge());
        assertEquals("Beagle", animal.getSpecies());
        assertEquals("White", animal.getColor());
    }

    @Test
    void testEqualsSameFields() {
        assertEquals(animal, new Dog("Rex", 3, "Beagle", "White"));
    }

    @Test
    void testNotEqualsDifferentFields() {
        assertNotEquals(animal, new Dog("Other", 3, "Beagle", "White"));
        assertNotEquals(animal, new Dog("Rex", 4, "Beagle", "White"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Rex");
    }

    @Test
    void testToStringContainsFields() {
        String text = animal.toString();
        assertTrue(text.contains("Rex"));
        assertTrue(text.contains("3"));
        assertTrue(text.contains("Beagle"));
        assertTrue(text.contains("White"));
    }

    @Test
    void testIsAnAnimal() {
        assertTrue(animal instanceof Animal);
    }

    @Test
    void testClone() {
        Dog copy = animal.clone();
        assertNotSame(animal, copy);
        assertEquals(animal, copy);
    }
}