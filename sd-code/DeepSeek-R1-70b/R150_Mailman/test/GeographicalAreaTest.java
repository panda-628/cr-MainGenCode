import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
public class GeographicalAreaTest {
    private GeographicalArea northDistrict;
    private GeographicalArea eastDistrict;
    private GeographicalArea westDistrict;
    private GeographicalArea centralDistrict;
    private GeographicalArea southDistrict;
    private GeographicalArea downtown;

    private Mailman john;
    private Mailman mike;
    private Mailman peter;
    private Mailman sarah;
    private Mailman tom;
    private Mailman jerry;

    private Inhabitant alice;
    private Inhabitant bob;
    private Inhabitant carol;
    private Inhabitant eve;

    @Before
    public void setUp() {
        // Initialize geographical areas
        northDistrict = new GeographicalArea();
        eastDistrict = new GeographicalArea();
        westDistrict = new GeographicalArea();
        centralDistrict = new GeographicalArea();
        southDistrict = new GeographicalArea();
        downtown = new GeographicalArea();

        // Initialize mailmen
        john = new Mailman();
        mike = new Mailman();
        peter = new Mailman();
        sarah = new Mailman();
        tom = new Mailman();
        jerry = new Mailman();

        // Initialize inhabitants
        alice = new Inhabitant();
        bob = new Inhabitant();
        carol = new Inhabitant();
        eve = new Inhabitant();
    }

    @Test
    public void testAssignMailmanToLetterInSameArea() {
        // SetUp
        northDistrict.addMailman(john);
        northDistrict.addInhabitant(alice);
        Letter letter1 = new Letter();
        letter1.setAddressee(alice);
        alice.getRegisteredMail().add(letter1);

        // Action
        boolean result = northDistrict.assignRegisteredMailDeliver(john, alice, letter1);

        // Assert
        assertTrue("Should successfully assign mailman to letter in same area", result);
    }

    @Test
    public void testAssignMailmanToParcelInDifferentArea() {
        // SetUp
        eastDistrict.addMailman(mike);
        westDistrict.addInhabitant(bob);
        Parcel parcel1 = new Parcel();
        parcel1.setAddressee(bob);
        bob.getRegisteredMail().add(parcel1);

        // Action
        boolean result = eastDistrict.assignRegisteredMailDeliver(mike, bob, parcel1);

        // Assert
        assertFalse("Should fail when assigning mailman from different area", result);
    }

    @Test
    public void testAssignNonExistentMailman() {
        // SetUp
        centralDistrict.addInhabitant(carol);
        Letter letter2 = new Letter();
        letter2.setAddressee(carol);
        carol.getRegisteredMail().add(letter2);

        // Action
        boolean result = centralDistrict.assignRegisteredMailDeliver(peter, carol, letter2);

        // Assert
        assertFalse("Should fail when assigning non-existent mailman", result);
    }

    @Test
    public void testAssignMailmanToMailForNonExistentInhabitant() {
        // SetUp
        Inhabitant dave = new Inhabitant(); // Not added to area
        southDistrict.addMailman(sarah);
        Parcel parcel2 = new Parcel();
        parcel2.setAddressee(dave);
        dave.getRegisteredMail().add(parcel2);

        // Action
        boolean result = southDistrict.assignRegisteredMailDeliver(sarah, dave, parcel2);

        // Assert
        assertFalse("Should fail when addressee doesn't exist in area", result);
    }

    @Test
    public void testReassignMailmanToAlreadyAssignedMail() {
        // SetUp
        downtown.addMailman(tom);
        downtown.addMailman(jerry);
        downtown.addInhabitant(eve);
        Letter letter3 = new Letter();
        letter3.setAddressee(eve);
        eve.getRegisteredMail().add(letter3);

        // First assignment
        downtown.assignRegisteredMailDeliver(tom, eve, letter3);

        // Action: Try to reassign
        boolean result1 = downtown.assignRegisteredMailDeliver(jerry, eve, letter3);

        // Assert
        assertFalse("Should fail when reassigning already assigned mail", result1);

        Inhabitant ieril = new Inhabitant();
        Letter letter4 = new Letter();
        letter4.setAddressee(ieril);
        ieril.getRegisteredMail().add(letter4);

        // Action
        boolean result2 = downtown.assignRegisteredMailDeliver(tom, ieril, letter4);

        // Assert
        assertFalse("Should fail when assigning to inhabitant in different area", result2);
    }
}
