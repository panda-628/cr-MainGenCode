import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
public class InhabitantManagementTest {
        private GeographicalArea riverside;
        private GeographicalArea lakeside;
        private GeographicalArea hillside;
        private GeographicalArea beachfront;
        private GeographicalArea downtown;

        @Before
        public void setUp() {
                riverside = new GeographicalArea();
                lakeside = new GeographicalArea();
                hillside = new GeographicalArea();
                beachfront = new GeographicalArea();
                downtown = new GeographicalArea();
        }

        @Test
        public void testAddNewInhabitantToArea() {
                // SetUp
                Inhabitant linda = new Inhabitant();

                // Action
                boolean result = riverside.addInhabitant(linda);

                // Assert
                assertTrue("Should successfully add new inhabitant", result);
                assertTrue("Riverside should contain Linda",
                                riverside.getInhabitants().contains(linda));
        }

        @Test
        public void testRemoveInhabitantWithAssignedMail() {
                // SetUp
                Mailman ken = new Mailman();
                lakeside.addMailman(ken);
                Inhabitant paul = new Inhabitant();
                lakeside.addInhabitant(paul);

                Letter letter6 = new Letter();
                letter6.setAddressee(paul);
                paul.getRegisteredMail().add(letter6);
                lakeside.assignRegisteredMailDeliver(ken, paul, letter6);

                // Pre-check
                assertEquals("Ken should have 1 delivery before removal",
                                1, ken.getDeliveredMails().size());

                // Action
                boolean result = lakeside.removeInhabitant(paul);

                // Assert
                assertTrue("Should remove Paul successfully", result);
                assertFalse("Lakeside should not contain Paul",
                                lakeside.getInhabitants().contains(paul));
                assertEquals("Ken should have 0 deliveries after removal",
                                0, ken.getDeliveredMails().size());
        }

        @Test
        public void testAddMultipleInhabitantsToArea() {
                // SetUp
                Inhabitant linda = new Inhabitant();
                Inhabitant becy = new Inhabitant();

                // Action & Assert
                assertTrue("Should add Linda successfully",
                                downtown.addInhabitant(linda));
                assertTrue("Should add Becy successfully",
                                downtown.addInhabitant(becy));
                assertEquals("Downtown should have 2 inhabitants",
                                2, downtown.getInhabitants().size());

                // Remove one inhabitant
                assertTrue("Should remove Linda successfully",
                                downtown.removeInhabitant(linda));
                assertEquals("Downtown should have 1 inhabitant after removal",
                                1, downtown.getInhabitants().size());
                assertFalse("Downtown should not contain Linda after removal",
                                downtown.getInhabitants().contains(linda));
        }

        @Test
        public void testRemoveNonExistentInhabitant() {
                // SetUp
                Inhabitant victor = new Inhabitant(); // Not added to area

                // Action
                boolean result = hillside.removeInhabitant(victor);

                // Assert
                assertFalse("Should fail to remove non-existent inhabitant", result);
        }

        @Test
        public void testRemoveInhabitantWithMultipleMailItems() {
                // SetUp
                Mailman amy = new Mailman();
                beachfront.addMailman(amy);
                Inhabitant rachel = new Inhabitant();
                beachfront.addInhabitant(rachel);

                Letter letter7 = new Letter();
                letter7.setAddressee(rachel);
                Parcel parcel4 = new Parcel();
                parcel4.setAddressee(rachel);

                rachel.getRegisteredMail().add(letter7);
                rachel.getRegisteredMail().add(parcel4);

                beachfront.assignRegisteredMailDeliver(amy, rachel, letter7);
                beachfront.assignRegisteredMailDeliver(amy, rachel, parcel4);

                // Pre-check
                assertEquals("Amy should have 2 deliveries before removal",
                                2, amy.getDeliveredMails().size());

                // Action
                boolean result = beachfront.removeInhabitant(rachel);

                // Assert
                assertTrue("Should remove Rachel successfully", result);
                assertFalse("Beachfront should not contain Rachel",
                                beachfront.getInhabitants().contains(rachel));
                assertEquals("Amy should have 0 deliveries after removal",
                                0, amy.getDeliveredMails().size());
                assertTrue("Rachel's mail list should be empty",
                                rachel.getRegisteredMail().isEmpty());
        }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.008

OK (5 tests)


*/