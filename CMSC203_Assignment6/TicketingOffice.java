/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: TicketingOffice is a circus building. It implements the Building interface.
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
 * The Ticketing Office building of the circus.
 */
public class TicketingOffice implements Building {
    // instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    /**
     * Creates a TicketingOffice.
     * @param color the color
     * @param length the length
     * @param width the width
     */
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    /**
     * Sets the size.
     * @param length the new length
     * @param width the new width
     */
    @Override
    public void setSize(double length, double width) {
        this.length = length;
        this.width = width;
    }

    /**
     * Gets the length.
     * @return the length
     */
    @Override
    public double getLength() {
        return length;
    }

    /**
     * Gets the width.
     * @return the width
     */
    @Override
    public double getWidth() {
        return width;
    }

    /**
     * Sets the color.
     * @param color the new color
     */
    @Override
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * Gets the color.
     * @return the color
     */
    @Override
    public String getColor() {
        return color;
    }

    /**
     * Sets the building type.
     * @param type the new building type
     */
    @Override
    public void setBuildingType(String type) {
        this.buildingType = type;
    }

    /**
     * Gets the building type.
     * @return the building type
     */
    @Override
    public String getBuildingType() {
        return buildingType;
    }

    /**
     * Shows the building's information.
     * @return the building as text
     */
    @Override
    public String toString() {
        return String.format("Building Type: %s, Color: %s, Length: %.2f, Width: %.2f",
                buildingType, color, length, width);
    }
}