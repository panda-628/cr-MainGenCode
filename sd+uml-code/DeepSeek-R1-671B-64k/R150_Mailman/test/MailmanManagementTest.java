import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;
public class MailmanManagementTest {
        private GeographicalArea centralDistrict;
        private GeographicalArea northQuarter;
        private GeographicalArea southEnd;
        private GeographicalArea eastHaven;
        private GeographicalArea westRidge;

        @Before
        public void setUp() {
                centralDistrict = new GeographicalArea();
                northQuarter = new GeographicalArea();
                southEnd = new GeographicalArea();
                eastHaven = new GeographicalArea();
                westRidge = new GeographicalArea();
        }

        @Test
        public void testComplexMailmanRemovalWithMultipleReassignments() {
                // SetUp
                Mailman alice = new Mailman();
                centralDistrict.addMailman(alice);
                Mailman bob = new Mailman();
                centralDistrict.addMailman(bob);
                Mailman charlie = new Mailman();
                centralDistrict.addMailman(charlie);

                Inhabitant david = new Inhabitant();
                centralDistrict.addInhabitant(david);
                Inhabitant eve = new Inhabitant();
                centralDistrict.addInhabitant(eve);
                Inhabitant frank = new Inhabitant();
                centralDistrict.addInhabitant(frank);

                // Create and assign mail
                Letter letter1 = new Letter();
                letter1.setAddressee(david);
                david.getRegisteredMail().add(letter1);
                letter1.setCarrier(alice);
                alice.getDeliveredMails().add(letter1);

                Parcel parcel1 = new Parcel();
                parcel1.setAddressee(eve);
                eve.getRegisteredMail().add(parcel1);
                parcel1.setCarrier(bob);
                bob.getDeliveredMails().add(parcel1);

                Letter letter2 = new Letter();
                letter2.setAddressee(frank);
                frank.getRegisteredMail().add(letter2);
                letter2.setCarrier(charlie);
                charlie.getDeliveredMails().add(letter2);

                Parcel parcel2 = new Parcel();
                parcel2.setAddressee(eve);
                eve.getRegisteredMail().add(parcel2);
                parcel2.setCarrier(alice);
                alice.getDeliveredMails().add(parcel2);

                Letter letter3 = new Letter();
                letter3.setAddressee(david);
                david.getRegisteredMail().add(letter3);
                letter3.setCarrier(bob);
                bob.getDeliveredMails().add(letter3);

                // Pre-check Bob's original deliveries
                assertEquals("Bob should initially have 2 deliveries",
                                2, bob.getDeliveredMails().size());

                // Action
                boolean result = centralDistrict.removeMailman(alice, bob);

                // Assert
                assertTrue("Alice should be removed successfully", result);
                assertFalse("Alice should no longer be in centralDistrict",
                                centralDistrict.getMailmen().contains(alice));

                // Verify reassignments
                assertTrue("Letter1 should be reassigned to Bob",
                                bob.getDeliveredMails().contains(letter1));
                assertTrue("Parcel2 should be reassigned to Bob",
                                bob.getDeliveredMails().contains(parcel2));
                assertEquals("Bob should now have 4 deliveries (original 2 + reassigned 2)",
                                4, bob.getDeliveredMails().size());
                assertEquals("Charlie's assignments should remain unchanged",
                                1, charlie.getDeliveredMails().size());
        }

        @Test
        public void testCascadingMailmanRemovalWithDependencies() {
                // SetUp
                Mailman xavier = new Mailman();
                northQuarter.addMailman(xavier);
                Mailman yvonne = new Mailman();
                northQuarter.addMailman(yvonne);
                Mailman zack = new Mailman();
                northQuarter.addMailman(zack);

                Inhabitant walter = new Inhabitant();
                northQuarter.addInhabitant(walter);

                // Create and assign 10 mail items
                for (int i = 0; i < 5; i++) {
                        Letter l = new Letter();
                        l.setAddressee(walter);
                        walter.getRegisteredMail().add(l);
                        l.setCarrier(xavier);
                        xavier.getDeliveredMails().add(l);
                }
                for (int i = 0; i < 3; i++) {
                        Parcel p = new Parcel();
                        p.setAddressee(walter);
                        walter.getRegisteredMail().add(p);
                        p.setCarrier(yvonne);
                        yvonne.getDeliveredMails().add(p);
                }
                for (int i = 0; i < 2; i++) {
                        Letter l = new Letter();
                        l.setAddressee(walter);
                        walter.getRegisteredMail().add(l);
                        l.setCarrier(zack);
                        zack.getDeliveredMails().add(l);
                }

                // Action 1: Remove Yvonne
                boolean result1 = northQuarter.removeMailman(yvonne, xavier);

                // Action 2: Remove Xavier
                boolean result2 = northQuarter.removeMailman(xavier, zack);

                // Assert
                assertTrue("First removal should succeed", result1);
                assertTrue("Second removal should succeed", result2);

                // Verify final state
                assertEquals("Only Zack should remain", 1, northQuarter.getMailmen().size());
                assertEquals("Zack should have all 10 deliveries",
                                10, zack.getDeliveredMails().size());
        }

        @Test
        public void testFailedRemovalEdgeCases() {
                // SetUp
                Mailman paul = new Mailman();
                southEnd.addMailman(paul);
                Mailman quinn = new Mailman();
                southEnd.addMailman(quinn);

                Inhabitant rachel = new Inhabitant();
                southEnd.addInhabitant(rachel);

                Letter letter1 = new Letter();
                letter1.setAddressee(rachel);
                rachel.getRegisteredMail().add(letter1);
                letter1.setCarrier(paul);
                paul.getDeliveredMails().add(letter1);

                // Actions & Assertions
                // 1. Normal case
                assertTrue("Should remove Paul successfully",
                                southEnd.removeMailman(paul, quinn));

                // 2. Attempt remove last mailman
                assertFalse("Should not remove last mailman",
                                southEnd.removeMailman(quinn, quinn));
        }

        @Test
        public void testMixedSuccessfulAndFailedOperations() {
                // SetUp
                Mailman mario = new Mailman();
                eastHaven.addMailman(mario);
                Mailman luigi = new Mailman();
                eastHaven.addMailman(luigi);

                Inhabitant peach = new Inhabitant();
                eastHaven.addInhabitant(peach);
                Inhabitant bowser = new Inhabitant();
                eastHaven.addInhabitant(bowser);

                // Create 15 mail items
                for (int i = 0; i < 10; i++) {
                        Letter l = new Letter();
                        l.setAddressee(peach);
                        peach.getRegisteredMail().add(l);
                        l.setCarrier(mario);
                        mario.getDeliveredMails().add(l);
                }
                for (int i = 0; i < 5; i++) {
                        Parcel p = new Parcel();
                        p.setAddressee(bowser);
                        bowser.getRegisteredMail().add(p);
                        p.setCarrier(luigi);
                        luigi.getDeliveredMails().add(p);
                }

                // Procedure & Assertions
                // 1. Add duplicate
                assertFalse("Should reject duplicate mailman",
                                eastHaven.addMailman(mario));

                // 2. Remove Mario
                assertTrue("Should remove Mario successfully",
                                eastHaven.removeMailman(mario, luigi));

                // 3. Verify Luigi's deliveries
                assertEquals("Luigi should have 15 deliveries",
                                15, luigi.getDeliveredMails().size());

                // 4. Attempt remove last mailman
                assertFalse("Should not remove last mailman",
                                eastHaven.removeMailman(luigi, luigi));

                // 5. Add new mailman
                Mailman toad = new Mailman();
                assertTrue("Should add Toad successfully",
                                eastHaven.addMailman(toad));

                // 6. Remove Luigi
                assertTrue("Should remove Luigi successfully",
                                eastHaven.removeMailman(luigi, toad));
        }

        @Test
        public void testStressTestWithMaximumReassignments() {
                // SetUp
                Mailman alpha = new Mailman();
                westRidge.addMailman(alpha);
                Mailman beta = new Mailman();
                westRidge.addMailman(beta);
                Mailman gamma = new Mailman();
                westRidge.addMailman(gamma);

                // Add 10 inhabitants
                for (int i = 0; i < 10; i++) {
                        Inhabitant inhabitant = new Inhabitant();
                        westRidge.addInhabitant(inhabitant);

                        // Create and assign 3 mail items per inhabitant
                        for (int j = 0; j < 3; j++) {
                                RegisteredMail mail = (j % 2 == 0) ? new Letter() : new Parcel();
                                mail.setAddressee(inhabitant);
                                inhabitant.getRegisteredMail().add(mail);

                                Mailman carrier = (j == 0) ? alpha : (j == 1) ? beta : gamma;
                                mail.setCarrier(carrier);
                                carrier.getDeliveredMails().add(mail);
                        }
                }

                // Actions
                boolean result1 = westRidge.removeMailman(alpha, beta);
                boolean result2 = westRidge.removeMailman(beta, gamma);

                // Assertions
                assertTrue("First removal should succeed", result1);
                assertTrue("Second removal should succeed", result2);
                assertEquals("Gamma should have all 30 deliveries",
                                30, gamma.getDeliveredMails().size());
                assertEquals("Only Gamma should remain",
                                1, westRidge.getMailmen().size());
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