import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;
public class InhabitantMailListingTest {
    private GeographicalArea mainStreet;
    private GeographicalArea marketSquare;
    private GeographicalArea oldTown;
    private GeographicalArea newDistrict;

    @Before
    public void setUp() {
        mainStreet = new GeographicalArea();
        marketSquare = new GeographicalArea();
        oldTown = new GeographicalArea();
        newDistrict = new GeographicalArea();
    }

    @Test
    public void testListMultipleMailItemsForInhabitant() {
        // SetUp
        Mailman aaron = new Mailman();
        mainStreet.addMailman(aaron);
        Inhabitant zoe = new Inhabitant();
        mainStreet.addInhabitant(zoe);

        Letter letter10 = new Letter();
        letter10.setAddressee(zoe);
        Parcel parcel6 = new Parcel();
        parcel6.setAddressee(zoe);

        zoe.getRegisteredMail().add(letter10);
        zoe.getRegisteredMail().add(parcel6);

        mainStreet.assignRegisteredMailDeliver(aaron, zoe, letter10);
        mainStreet.assignRegisteredMailDeliver(aaron, zoe, parcel6);

        // Action
        List<RegisteredMail> result = zoe.listRegisteredMail();

        // Assert
        assertNotNull("Should not return null for existing mail", result);
        assertEquals("Should return 2 mail items", 2, result.size());
        assertTrue("Should contain Letter10", result.contains(letter10));
        assertTrue("Should contain Parcel6", result.contains(parcel6));
    }

    @Test
    public void testListMailForInhabitantWithNoMail() {
        // SetUp
        Inhabitant mia = new Inhabitant();
        marketSquare.addInhabitant(mia);

        // Action
        List<RegisteredMail> result = mia.listRegisteredMail();

        // Assert
        assertNull("Should return null for no mail items", result);
    }

    @Test
    public void testListMailForNonExistentInhabitant() {
        // SetUp
        Inhabitant noah = new Inhabitant(); // Not added to any area

        // Action
        List<RegisteredMail> result = noah.listRegisteredMail();

        // Assert
        assertNull("Should return null for non-existent inhabitant", result);
    }

    @Test
    public void testListOnlyAssignedMailForInhabitant() {
        // SetUp
        Mailman peter = new Mailman();
        oldTown.addMailman(peter);
        Inhabitant ella = new Inhabitant();
        oldTown.addInhabitant(ella);

        Letter letter11 = new Letter();
        letter11.setAddressee(ella);
        Letter letter12 = new Letter();
        letter12.setAddressee(ella);

        ella.getRegisteredMail().add(letter11);
        ella.getRegisteredMail().add(letter12);

        oldTown.assignRegisteredMailDeliver(peter, ella, letter12);

        // Action
        List<RegisteredMail> result = ella.listRegisteredMail();

        // Assert
        assertNotNull("Should not return null", result);
        assertEquals("Should return 2 mail items (both assigned and unassigned)",
                2, result.size());
        assertTrue("Should contain Letter11", result.contains(letter11));
        assertTrue("Should contain Letter12", result.contains(letter12));
    }

    @Test
    public void testListMailForInhabitantWithMixedMailTypes() {
        // SetUp
        Mailman ruby = new Mailman();
        newDistrict.addMailman(ruby);
        Inhabitant luke = new Inhabitant();
        newDistrict.addInhabitant(luke);

        Letter letter12 = new Letter();
        letter12.setAddressee(luke);
        Parcel parcel7 = new Parcel();
        parcel7.setAddressee(luke);
        Letter letter13 = new Letter();
        letter13.setAddressee(luke);

        luke.getRegisteredMail().add(letter12);
        luke.getRegisteredMail().add(parcel7);
        luke.getRegisteredMail().add(letter13);

        newDistrict.assignRegisteredMailDeliver(ruby, luke, letter12);
        newDistrict.assignRegisteredMailDeliver(ruby, luke, parcel7);
        newDistrict.assignRegisteredMailDeliver(ruby, luke, letter13);

        // Action
        List<RegisteredMail> result = luke.listRegisteredMail();

        // Assert
        assertNotNull("Should not return null", result);
        assertEquals("Should return 3 mail items", 3, result.size());
        assertTrue("Should contain Letter12", result.contains(letter12));
        assertTrue("Should contain Parcel7", result.contains(parcel7));
        assertTrue("Should contain Letter13", result.contains(letter13));
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.01

OK (5 tests)


*/