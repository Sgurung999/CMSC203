import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    void setUp() {
        office = new TicketingOffice("Green", 20.0, 10.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Green", office.getColor());
        assertEquals(20.0, office.getLength(), 0.001);
        assertEquals(10.0, office.getWidth(), 0.001);
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    @Test
    void testSetSize() {
        office.setSize(25.0, 12.5);
        assertEquals(25.0, office.getLength(), 0.001);
        assertEquals(12.5, office.getWidth(), 0.001);
    }

    @Test
    void testSetColor() {
        office.setColor("White");
        assertEquals("White", office.getColor());
    }

    @Test
    void testSetBuildingType() {
        office.setBuildingType("Box Office");
        assertEquals("Box Office", office.getBuildingType());
    }

    @Test
    void testToString() {
        String expected = "Building Type: Ticketing Office, Color: Green, Length: 20.00, Width: 10.00";
        assertEquals(expected, office.toString());
    }
	
}