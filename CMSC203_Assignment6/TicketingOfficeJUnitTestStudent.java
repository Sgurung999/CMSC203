/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit tests for the TicketingOffice class.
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

/** Student tests for TicketingOffice. */
public class TicketingOfficeJUnitTestStudent {

    private TicketingOffice building;

    @BeforeEach
    void setUp() {
        building = new TicketingOffice("Yellow", 80.0, 40.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Yellow", building.getColor());
        assertEquals(80.0, building.getLength(), 0.001);
        assertEquals(40.0, building.getWidth(), 0.001);
        assertEquals("Ticketing Office", building.getBuildingType());
    }

    @Test
    void testSetSize() {
        building.setSize(0.0, 0.0);
        assertEquals(0.0, building.getLength(), 0.001);
        assertEquals(0.0, building.getWidth(), 0.001);
    }

    @Test
    void testSetColorAndType() {
        building.setColor("Purple");
        building.setBuildingType("Storage");
        assertEquals("Purple", building.getColor());
        assertEquals("Storage", building.getBuildingType());
    }

    @Test
    void testToString() {
        assertEquals("Building Type: Ticketing Office, Color: Yellow, Length: 80.00, Width: 40.00",
                building.toString());
    }
}