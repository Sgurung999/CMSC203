/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: DayOfWeek lists the days of the week. Each day has a discount.
 *   Weekdays have a 10% discount and weekends have no discount.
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
 * Days of the week with their ticket discount.
 */
public enum DayOfWeek {
    MONDAY(0.10),
    TUESDAY(0.10),
    WEDNESDAY(0.10),
    THURSDAY(0.10),
    FRIDAY(0.10),
    SATURDAY(0.0),
    SUNDAY(0.0);

    private final double discount; // instance variable

    // Constructor for the DayOfWeek enum
    DayOfWeek(double discount) {
        this.discount = discount;
    }

    /**
     * Gets the discount for this day.
     * @return the discount, for example 0.10 for 10%
     */
    public double getDiscount() {
        return discount;
    }
}