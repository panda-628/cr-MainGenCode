import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class StoreTestScenarios {

        @Test
        public void tc1_SingleOverdueRental() {
                // Setup
                Store store = new Store();
                Customer customerA = new Customer();
                Tape tape = new Tape(10.0);
                Rental rental = new Rental(customerA, tape, createDate(2023, 11, 14));
                store.getRentals().add(rental);

                // Method under test
                List<Customer> overdueCustomers = store.findOverdueCustomers(createDate(2023, 11, 15));

                // Assertions
                assertNotNull("Expected non-null list of overdue customers", overdueCustomers);
                assertEquals("Expected one overdue customer", 1, overdueCustomers.size());
                assertEquals("Expected CustomerA to be overdue", customerA, overdueCustomers.get(0));

                // Verify notification was created
                assertEquals("Expected one notification", 1, store.getNotifications().size());
                assertEquals("Notification should be for the overdue rental",
                                rental, store.getNotifications().get(0).getRental());
        }

        @Test
        public void tc2_MixedStatusRentals() {
                // Setup
                Store store = new Store();
                Customer customerA = new Customer();
                Customer customerB = new Customer();
                Customer customerC = new Customer();

                Tape tape1 = new Tape(10.0);
                Tape tape2 = new Tape(15.0);
                Tape tape3 = new Tape(20.0);

                Rental overdueRental = new Rental(customerA, tape1, createDate(2023, 11, 14));
                store.getRentals().add(overdueRental);
                store.getRentals().add(new Rental(customerB, tape2, createDate(2023, 11, 16)));
                Rental returnedRental = new Rental(customerC, tape3, createDate(2023, 11, 14));
                returnedRental.setActualReturnDate(createDate(2023, 11, 14));
                store.getRentals().add(returnedRental);

                // Method under test
                List<Customer> overdueCustomers = store.findOverdueCustomers(createDate(2023, 11, 15));

                // Assertions
                assertNotNull("Expected non-null list of overdue customers", overdueCustomers);
                assertEquals("Expected one overdue customer", 1, overdueCustomers.size());
                assertEquals("Expected CustomerA to be overdue", customerA, overdueCustomers.get(0));

                // Verify notification was created only for the overdue rental
                assertEquals("Expected one notification", 1, store.getNotifications().size());
                assertEquals("Notification should be for the overdue rental",
                                overdueRental, store.getNotifications().get(0).getRental());
        }

        @Test
        public void tc3_EdgeCaseDueToday() {
                // Setup
                Store store = new Store();
                Customer customerD = new Customer();
                Tape tape = new Tape(10.0);
                Rental rental = new Rental(customerD, tape, createDate(2023, 11, 15));
                store.getRentals().add(rental);

                // Method under test
                List<Customer> overdueCustomers = store.findOverdueCustomers(createDate(2023, 11, 15));

                // Assertions
                assertNull("Expected null when no rentals are overdue", overdueCustomers);
                assertEquals("Expected no notifications for rentals due today",
                                0, store.getNotifications().size());
        }

        @Test
        public void tc4_MultipleOverdueFromSameCustomer() {
                // Setup
                Store store = new Store();
                Customer customerX = new Customer();
                Customer customerY = new Customer();

                Tape tape1 = new Tape(10.0);
                Tape tape2 = new Tape(15.0);
                Tape tape3 = new Tape(20.0);
                Tape tape4 = new Tape(25.0);

                Rental rental1 = new Rental(customerX, tape1, createDate(2023, 11, 10));
                Rental rental2 = new Rental(customerX, tape2, createDate(2023, 11, 12));
                Rental rental3 = new Rental(customerX, tape3, createDate(2023, 11, 14));
                Rental rental4 = new Rental(customerY, tape4, createDate(2023, 11, 13));

                store.getRentals().add(rental1);
                store.getRentals().add(rental2);
                store.getRentals().add(rental3);
                store.getRentals().add(rental4);

                // Method under test
                List<Customer> overdueCustomers = store.findOverdueCustomers(createDate(2023, 11, 15));

                // Assertions
                assertNotNull("Expected non-null list of overdue customers", overdueCustomers);
                assertEquals("Expected both customers with overdue rentals", 2, overdueCustomers.size());
                assertTrue("Expected CustomerX to be overdue", overdueCustomers.contains(customerX));
                assertTrue("Expected CustomerY to be overdue", overdueCustomers.contains(customerY));

                // Verify notifications were created for all overdue rentals
                assertEquals("Expected three notifications (one per overdue rental)",
                                4, store.getNotifications().size());
                assertTrue("Notification should exist for rental1",
                                store.getNotifications().stream().anyMatch(n -> n.getRental().equals(rental1)));
                assertTrue("Notification should exist for rental2",
                                store.getNotifications().stream().anyMatch(n -> n.getRental().equals(rental2)));
                assertTrue("Notification should exist for rental3",
                                store.getNotifications().stream().anyMatch(n -> n.getRental().equals(rental3)));
        }

        @Test
        public void tc5_NoOverdueScenario() {
                // Setup
                Store store = new Store();
                Customer customer1 = new Customer();
                Customer customer2 = new Customer();

                Tape tape1 = new Tape(10.0);
                Tape tape2 = new Tape(15.0);

                Rental rental1 = new Rental(customer1, tape1, createDate(2023, 11, 14));
                rental1.setActualReturnDate(createDate(2023, 11, 14));
                store.getRentals().add(rental1);

                Rental rental2 = new Rental(customer2, tape2, createDate(2023, 11, 16));
                store.getRentals().add(rental2);

                // Method under test
                List<Customer> overdueCustomers = store.findOverdueCustomers(createDate(2023, 11, 15));

                // Assertions
                assertNull("Expected null when no rentals are overdue", overdueCustomers);
                assertEquals("Expected no notifications when no rentals are overdue",
                                0, store.getNotifications().size());
        }

        private Date createDate(int year, int month, int day) {
                Calendar calendar = Calendar.getInstance();
                calendar.set(year, month - 1, day, 0, 0, 0);
                calendar.set(Calendar.MILLISECOND, 0);
                return calendar.getTime();
        }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.035

OK (5 tests)


*/