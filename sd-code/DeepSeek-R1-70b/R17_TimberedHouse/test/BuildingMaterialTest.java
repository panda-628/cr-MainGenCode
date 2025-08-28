import static org.junit.Assert.*;
import org.junit.Test;
public class BuildingMaterialTest {

    private House house;

    @Test
    public void tc1_AddLogWithinLimit() {
        house = new House("H201", 2, 1, 7, 300, 1500);
        boolean result = house.addMaterial(new Log(), 1); // 传入 Log 实例
        assertTrue("Expected to add log successfully within limit", result);
        assertEquals("Log count mismatch after addition", 8, house.getLogs().size());
    }

    @Test
    public void tc2_AddLogsBeyondUpperLimit() {
        house = new House("H202", 2, 1, 5, 250, 1300);
        boolean result = house.addMaterial(new Log(), 6); // 传入 Log 实例
        assertFalse("Expected to fail adding logs beyond upper limit", result);
        assertEquals("Log count mismatch after failed addition", 5, house.getLogs().size());
    }

    @Test
    public void tc3_RemoveBricksBelowLowerLimit() {
        house = new House("H203", 2, 1, 5, 200, 1300);
        boolean result = house.removeMaterial(new Brick(), 50); // 传入 Brick 实例
        assertFalse("Expected to fail removing bricks below lower limit", result);
        assertEquals("Brick count mismatch after failed removal", 200, house.getBricks().size());
    }

    @Test
    public void tc4_AddNailsStayInsideRange() {
        house = new House("H204", 2, 1, 5, 200, 1300);
        boolean result = house.addMaterial(new Nail(), 400); // 传入 Nail 实例
        assertTrue("Expected to add nails successfully staying inside range", result);
        assertEquals("Nail count mismatch after addition", 1700, house.getNails().size());
    }

    @Test
    public void tc5_RemoveNailsDroppingUnderLimit() {
        house = new House("H205", 2, 1, 5, 200, 1300);
        boolean result = house.removeMaterial(new Nail(), 500); // 传入 Nail 实例
        assertFalse("Expected to fail removing nails dropping under limit", result);
        assertEquals("Nail count mismatch after failed removal", 1300, house.getNails().size());
    }
}