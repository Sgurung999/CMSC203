/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Lion is a circus animal. It implements the Animal interface.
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
 * A Lion in the circus.
 */
public class Lion implements Animal {
    // instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    /**
     * Creates a Lion.
     * @param name the name
     * @param age the age
     * @param species the species
     * @param color the color
     */
    public Lion(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    /** Prints how the Lion moves. */
    @Override
    public void move() {
        System.out.println(name + " prowls around the cage.");
    }

    /** Prints the sound the Lion makes. */
    @Override
    public void makeSound() {
        System.out.println(name + " says: Roar!");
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
     * Checks if two Lions have the same name, age, species and color.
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
        Lion other = (Lion) obj;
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
     * Shows the Lion's information.
     * @return the Lion as text
     */
    @Override
    public String toString() {
        return String.format("Lion - Name: %s, Age: %d, Species: %s, Color: %s",
                name, age, species, color);
    }
}