/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Horse is a circus animal. It implements the Animal interface.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java 21
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Samik Gurung
 */

import java.util.Objects;

/**
 * A Horse in the circus.
 */
public class Horse implements Animal {
    // instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    /**
     * Creates a Horse.
     * @param name the name
     * @param age the age
     * @param species the species
     * @param color the color
     */
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    /** Prints how the Horse moves. */
    @Override
    public void move() {
        System.out.println(name + " gallops around the ring.");
    }

    /** Prints the sound the Horse makes. */
    @Override
    public void makeSound() {
        System.out.println(name + " says: Neigh!");
    }

    /**
     * Gets the name.
     * @return the name
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Gets the age.
     * @return the age
     */
    @Override
    public int getAge() {
        return age;
    }

    /**
     * Gets the species.
     * @return the species
     */
    public String getSpecies() {
        return species;
    }

    /**
     * Gets the color.
     * @return the color
     */
    public String getColor() {
        return color;
    }

    /**
     * Checks if two Horses have the same name, age, species and color.
     * @param obj the object to compare
     * @return true if they are equal
     */
    @Override
    public boolean equals(Object obj) {
        // Check for reference equality
        if (this == obj) {
            return true;
        }
        // Check for null or different class
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        // Compare fields for logical equality
        Horse other = (Horse) obj;
        return age == other.age
                && Objects.equals(name, other.name)
                && Objects.equals(species, other.species)
                && Objects.equals(color, other.color);
    }

    /**
     * Makes a hash code that matches equals().
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, age, species, color);
    }

    /**
     * Shows the Horse's information.
     * @return the Horse as text
     */
    @Override
    public String toString() {
        return String.format("Horse - Name: %s, Age: %d, Species: %s, Color: %s",
                name, age, species, color);
    }
}