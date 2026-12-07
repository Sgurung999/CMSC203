import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    void testAddBird() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(bird);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Tweety", animals.get(0).getName());
    }

    @Test
    void testDisplayAnimals() {
        circus.addAnimal(new Dog("Shila", 3, "Golden Retriever", "Brown"));
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));

        // Capture what is printed to the screen
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(output));
        circus.displayAllAnimals();
        System.setOut(original);

        String printed = output.toString();
        assertTrue(printed.contains("Shila"));
        assertTrue(printed.contains("Simba"));
    }

    @Test
    void testSortAnimalsByAge() {
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow"));
        circus.addAnimal(new Horse("Spirit", 4, "Mustang", "Brown"));
        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();
        assertEquals(2, animals.get(0).getAge());
        assertEquals(4, animals.get(1).getAge());
        assertEquals(6, animals.get(2).getAge());
    }

    @Test
    void testSortAnimalsByName() {
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow"));
        circus.addAnimal(new Dog("Buddy", 5, "Labrador", "Brown"));
        circus.sortAnimalsByName();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Buddy", animals.get(0).getName());
        assertEquals("Simba", animals.get(1).getName());
        assertEquals("Tweety", animals.get(2).getName());
    }

    @Test
    void testSearchAnimalByName() {
        Dog dog = new Dog("Buddy", 5, "Labrador", "Brown");
        circus.addAnimal(dog);
        assertEquals(dog, circus.searchAnimalByName("Buddy"));
        assertNull(circus.searchAnimalByName("Nemo"));
    }

    @Test
    void testAddAndDisplayTickets() {
        // 2 adult tickets on Saturday, lower level: 2 * 50 = 100
        assertEquals(100.0, CircusDriverApp.calculateTicketPrice(50.0, DayOfWeek.SATURDAY, 0.0, 1, 2), 0.001);
        // 1 child ticket on Monday, T-level: 50 * 2 * 0.90 * 0.90 = 81
        assertEquals(81.0, CircusDriverApp.calculateTicketPrice(50.0, DayOfWeek.MONDAY, 0.10, 2, 1), 0.001);
    }

}