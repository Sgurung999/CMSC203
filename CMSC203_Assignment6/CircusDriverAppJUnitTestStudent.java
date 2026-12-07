/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit tests for the CircusDriverApp ticket price calculation.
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

import org.junit.jupiter.api.Test;

/** Student tests for CircusDriverApp. */
public class CircusDriverAppJUnitTestStudent {

    @Test
    void testAdultWeekendLowerLevel() {
        // no discounts: 3 * 40 = 120
        assertEquals(120.0, CircusDriverApp.calculateTicketPrice(40.0, DayOfWeek.SUNDAY, 0.0, 1, 3), 0.001);
    }

    @Test
    void testSeniorWeekdayUpperLevel() {
        // 100 * 0.90 (weekday) * 0.95 (senior) * 0.95 (upper) = 81.225
        assertEquals(81.225, CircusDriverApp.calculateTicketPrice(100.0, DayOfWeek.TUESDAY, 0.05, 3, 1), 0.001);
    }

    @Test
    void testStudentTLevel() {
        // 20 * 2 (T-level) * 0.90 (student) = 36 each, 2 tickets = 72
        assertEquals(72.0, CircusDriverApp.calculateTicketPrice(20.0, DayOfWeek.SATURDAY, 0.10, 2, 2), 0.001);
    }

    @Test
    void testZeroTickets() {
        assertEquals(0.0, CircusDriverApp.calculateTicketPrice(50.0, DayOfWeek.MONDAY, 0.0, 1, 0), 0.001);
    }
}