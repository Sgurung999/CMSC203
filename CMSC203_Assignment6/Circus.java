/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Circus stores the animals, persons and buildings in ArrayLists.
 *   It can display them, sort the animals and search for an animal.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java 21
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Samik Gurung
 */

import java.util.ArrayList;
import java.util.List;

/**
 * Manages the animals, persons and buildings of Bob's Circus.
 */
public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;

    /** Creates a circus with empty lists. */
    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
    }

    /**
     * Adds a building.
     * @param building the building to add
     */
    public void addBuilding(Building building) {
        buildings.add(building);
    }

    /** Displays all buildings. */
    public void displayAllBuildings() {
        if (buildings.isEmpty()) {
            System.out.println("No buildings to display.");
        }
        for (Building building : buildings) {
            System.out.println(building);
        }
    }

    /**
     * Adds a person.
     * @param person the person to add
     */
    public void addPerson(Person person) {
        persons.add(person);
    }

    /** Displays all persons. */
    public void displayAllPersons() {
        if (persons.isEmpty()) {
            System.out.println("No persons to display.");
        }
        for (Person person : persons) {
            System.out.println(person);
            System.out.println();
        }
    }

    /**
     * Adds an animal.
     * @param animal the animal to add
     */
    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    /** Displays all animals using their toString() method. */
    public void displayAllAnimals() {
        if (animals.isEmpty()) {
            System.out.println("No animals to display.");
        }
        for (Animal animal : animals) {
            System.out.println(animal.toString());
        }
    }

    /** Sorts the animals from youngest to oldest using selection sort. */
    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
                    minIndex = j;
                }
            }
            // swap
            Animal temp = animals.get(i);
            animals.set(i, animals.get(minIndex));
            animals.set(minIndex, temp);
        }
    }

    /** Sorts the animals by name (A to Z) using selection sort. */
    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getName().compareToIgnoreCase(animals.get(minIndex).getName()) < 0) {
                    minIndex = j;
                }
            }
            // swap
            Animal temp = animals.get(i);
            animals.set(i, animals.get(minIndex));
            animals.set(minIndex, temp);
        }
    }

    /**
     * Searches for an animal by name (sequential search) and prints the result.
     * @param name the name to look for
     * @return the animal found, or null if there is no animal with that name
     */
    public Animal searchAnimalByName(String name) {
        for (Animal animal : animals) {
            if (animal.getName().equalsIgnoreCase(name)) {
                System.out.println("Animal found: " + animal);
                return animal;
            }
        }
        System.out.println("Animal with name " + name + " not found.");
        return null;
    }

    /**
     * Gets the list of animals.
     * @return the animals
     */
    public List<Animal> getAnimals() {
        return animals;
    }

    /**
     * Gets the list of persons.
     * @return the persons
     */
    public List<Person> getPersons() {
        return persons;
    }

    /**
     * Gets the list of buildings.
     * @return the buildings
     */
    public List<Building> getBuildings() {
        return buildings;
    }
}