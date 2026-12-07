import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
    void testSetSize() {
        arena.setSize(120.0, 60.0);
        assertEquals(120.0, arena.getLength(), 0.001);
        assertEquals(60.0, arena.getWidth(), 0.001);
    }

    @Test
    void testSetColor() {
        arena.setColor("Red");
        assertEquals("Red", arena.getColor());
    }

    @Test
    void testSetBuildingType() {
        arena.setBuildingType("Big Top");
        assertEquals("Big Top", arena.getBuildingType());
    }

    @Test
    void testToString() {
        String expected = "Building Type: Arena, Color: Blue, Length: 100.00, Width: 50.00";
        assertEquals(expected, arena.toString());
    }
    
    
}