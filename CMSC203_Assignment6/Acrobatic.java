/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Acrobatic is a circus worker. It extends Person and adds a job.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java 21
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Samik Gurung
 */

/**
 * An Acrobatic who works at the circus.
 */
public class Acrobatic extends Person {
    private String job;

    /**
     * Creates an Acrobatic.
     * @param name the person's name
     * @param age the person's age
     * @param yearsWorked years worked at the circus
     * @param job the person's job
     */
    public Acrobatic(String name, int age, int yearsWorked, String job) {
        super(name, age, yearsWorked);
        this.job = job;
    }

    /**
     * Gets the job.
     * @return the job
     */
    public String getJob() {
        return job;
    }

    /**
     * Shows the person's information on separate lines.
     * @return the person as text
     */
    @Override
    public String toString() {
        return String.format("Name: %s\nAge: %d\nYears Worked: %d\nJob: %s",
                getName(), getAge(), getYearsWorked(), job);
    }
}