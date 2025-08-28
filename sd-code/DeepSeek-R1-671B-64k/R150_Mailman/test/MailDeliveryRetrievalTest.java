import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;
public class MailDeliveryRetrievalTest {
    private GeographicalArea uptown;
    private GeographicalArea suburb;
    private GeographicalArea midtown;
    private GeographicalArea harbor;

    @Before
    public void setUp() {
        uptown = new GeographicalArea();
        suburb = new GeographicalArea();
        midtown = new GeographicalArea();
        harbor = new GeographicalArea();
    }

    @Test
    public void testRetrieveDeliveriesForBusyArea() {
        // SetUp
        Mailman james = new Mailman();
        uptown.addMailman(james);
        Inhabitant grace = new Inhabitant();
        uptown.addInhabitant(grace);
        Inhabitant henry = new Inhabitant();
        uptown.addInhabitant(henry);

        Letter letter1 = new Letter();
        letter1.setAddressee(grace);
        Parcel parcel1 = new Parcel();
        parcel1.setAddressee(henry);

        grace.getRegisteredMail().add(letter1);
        henry.getRegisteredMail().add(parcel1);

        uptown.assignRegisteredMailDeliver(james, grace, letter1);
        uptown.assignRegisteredMailDeliver(james, henry, parcel1);

        // Action
        List<RegisteredMail> deliveries = uptown.getAllDeliveries();

        // Assert
        assertEquals("Should retrieve 2 deliveries", 2, deliveries.size());
        assertTrue("Should contain Letter1", deliveries.contains(letter1));
        assertTrue("Should contain Parcel1", deliveries.contains(parcel1));
        assertEquals("Both should have James as carrier",
                james, letter1.getCarrier());
        assertEquals(james, parcel1.getCarrier());
    }

    @Test
    public void testRetrieveDeliveriesForEmptyArea() {
        // Action
        List<RegisteredMail> deliveries = suburb.getAllDeliveries();

        // Assert
        assertTrue("Should return empty list", deliveries.isEmpty());
    }

    @Test
    public void testRetrieveDeliveriesWithUnassignedMail() {
        // SetUp
        Inhabitant oscar = new Inhabitant();
        midtown.addInhabitant(oscar);
        Letter letter4 = new Letter();
        letter4.setAddressee(oscar);
        oscar.getRegisteredMail().add(letter4);

        // Action
        List<RegisteredMail> deliveries = midtown.getAllDeliveries();

        // Assert
        assertTrue("Should return empty list for unassigned mail",
                deliveries.isEmpty());
    }

    @Test
    public void testRetrieveDeliveriesWithMultipleMailmen() {
        // SetUp
        Mailman lucy = new Mailman();
        harbor.addMailman(lucy);
        Mailman rick = new Mailman();
        harbor.addMailman(rick);
        Inhabitant tina = new Inhabitant();
        harbor.addInhabitant(tina);

        Letter letter5 = new Letter();
        letter5.setAddressee(tina);
        Parcel parcel3 = new Parcel();
        parcel3.setAddressee(tina);

        tina.getRegisteredMail().add(letter5);
        tina.getRegisteredMail().add(parcel3);

        harbor.assignRegisteredMailDeliver(lucy, tina, letter5);
        harbor.assignRegisteredMailDeliver(rick, tina, parcel3);

        // Action
        List<RegisteredMail> deliveries = harbor.getAllDeliveries();

        // Assert
        assertEquals("Should retrieve 2 deliveries", 2, deliveries.size());
        assertTrue("Should contain Letter5", deliveries.contains(letter5));
        assertTrue("Should contain Parcel3", deliveries.contains(parcel3));
        assertEquals("Letter5 should have Lucy as carrier",
                lucy, letter5.getCarrier());
        assertEquals("Parcel3 should have Rick as carrier",
                rick, parcel3.getCarrier());
    }

    @Test
    public void testRetrieveDeliveriesForNonExistentArea() {
        // Note: This test is conceptually invalid in same JVM context
        // Alternative: Test area with no mailmen/inhabitants
        GeographicalArea mountainView = new GeographicalArea();

        // Action
        List<RegisteredMail> deliveries = mountainView.getAllDeliveries();

        // Assert
        assertTrue("Should return empty list for new area",
                deliveries.isEmpty());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.011

OK (5 tests)


*/