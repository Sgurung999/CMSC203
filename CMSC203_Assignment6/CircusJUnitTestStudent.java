/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit tests for the Circus class.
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

/** Student tests for Circus. */
public class CircusJUnitTestStudent {

    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testStartsEmpty() {
        assertEquals(0, circus.getAnimals().size());
        assertEquals(0, circus.getPersons().size());
        assertEquals(0, circus.getBuildings().size());
    }

    @Test
    void testAddPersonAndBuilding() {
        circus.addPerson(new Clerk("Amy Fox", 40, 15, "Cashier"));
        circus.addPerson(new Acrobatic("Leo Park", 22, 2, "Tightrope Walker"));
        circus.addBuilding(new Arena("Red", 100.0, 50.0));
        assertEquals(2, circus.getPersons().size());
        assertEquals(1, circus.getBuildings().size());
        assertEquals("Amy Fox", circus.getPersons().get(0).getName());
    }

    @Test
    void testSortByAgeAlreadySortedAndOneAnimal() {
        circus.addAnimal(new Dog("Rex", 3, "Beagle", "White"));
        circus.sortAnimalsByAge();
        assertEquals("Rex", circus.getAnimals().get(0).getName());

        circus.addAnimal(new Horse("Thunder", 7, "Arabian", "Black"));
        circus.sortAnimalsByAge();
        assertEquals(3, circus.getAnimals().get(0).getAge());
        assertEquals(7, circus.getAnimals().get(1).getAge());
    }

    @Test
    void testSortByNameIgnoresCase() {
        circus.addAnimal(new Bird("zazu", 1, "Hornbill", "Red"));
        circus.addAnimal(new Lion("Mufasa", 9, "Panthera leo", "Gold"));
        circus.addAnimal(new Dog("ace", 2, "Pug", "Tan"));
        circus.sortAnimalsByName();
        assertEquals("ace", circus.getAnimals().get(0).getName());
        assertEquals("Mufasa", circus.getAnimals().get(1).getName());
        assertEquals("zazu", circus.getAnimals().get(2).getName());
    }

    @Test
    void testSearch() {
        Lion lion = new Lion("Nala", 5, "Panthera leo", "Tan");
        circus.addAnimal(lion);
        assertEquals(lion, circus.searchAnimalByName("nala"));
        assertNull(circus.searchAnimalByName("Dumbo"));
    }

    @Test
    void testSearchEmptyCircus() {
        assertNull(circus.searchAnimalByName("Rex"));
    }
}