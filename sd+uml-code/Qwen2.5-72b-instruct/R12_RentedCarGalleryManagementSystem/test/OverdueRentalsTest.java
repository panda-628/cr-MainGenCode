import static org.junit.Assert.*;
import org.junit.Test;

import java.text.SimpleDateFormat;
import java.util.*;
public class OverdueRentalsTest {

    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Test
    public void tc1_singleOverdueRental() throws Exception {
        Store store = new Store();

        Customer john = new Customer();
        john.setName("John");
        john.setSurname("Doe");

        Rental r1 = new Rental();
        r1.setCustomer(john);
        r1.setDueDate(sdf.parse("2023-10-01"));
        r1.setBackDate(null); // 未归还 → 可能逾期
        store.setRentals(Collections.singletonList(r1));

        Date current = sdf.parse("2023-10-05"); // > dueDate

        OverdueNotice overdueNotice = new OverdueNotice();
        store.getNotices().add(overdueNotice);

        List<Customer> overdue = store.findCustomersWithOverdueRentals(current);

        assertEquals(1, overdue.size());
        assertEquals("John", overdue.get(0).getName());
    }

    @Test
    public void tc2_noOverdueRentals() throws Exception {
        Store store = new Store();

        Customer jane = new Customer();
        jane.setName("Jane");
        jane.setSurname("Smith");

        Rental r2 = new Rental();
        r2.setCustomer(jane);
        r2.setDueDate(sdf.parse("2025-10-10"));
        r2.setBackDate(null); // 未到期
        store.setRentals(Collections.singletonList(r2));

        Date current = sdf.parse("2025-10-01"); // < dueDate
        List<Customer> overdue = store.findCustomersWithOverdueRentals(current);

        assertTrue(overdue.isEmpty());
    }

    @Test
    public void tc3_mixedStatusRentals() throws Exception {
        Store store = new Store();

        Customer alice = new Customer();
        alice.setName("Alice");
        alice.setSurname("Johnson");

        Customer john = new Customer();
        john.setName("John");
        john.setSurname("Doe");

        // 两条逾期
        Rental overdue1 = new Rental();
        overdue1.setCustomer(alice);
        overdue1.setDueDate(sdf.parse("2023-10-03"));
        overdue1.setBackDate(null);

        Rental overdue2 = new Rental();
        overdue2.setCustomer(john);
        overdue2.setDueDate(sdf.parse("2023-10-03"));
        overdue2.setBackDate(null);

        // 已归还（不计逾期）
        Rental returned = new Rental();
        returned.setCustomer(alice);
        returned.setDueDate(sdf.parse("2024-10-02"));
        returned.setBackDate(sdf.parse("2024-10-01"));

        store.setRentals(Arrays.asList(overdue1, overdue2, returned));

        Date current = sdf.parse("2023-10-05");
        List<Customer> overdue = store.findCustomersWithOverdueRentals(current);

        assertEquals(2, overdue.size());
        // 用集合校验姓名
        Set<String> names = new HashSet<>();
        for (Customer c : overdue)
            names.add(c.getName());
        assertTrue(names.contains("Alice"));
        assertTrue(names.contains("John"));
    }

    @Test
    public void tc4_rentalWithBackDate() throws Exception {
        Store store = new Store();

        Customer bob = new Customer();
        bob.setName("Bob");
        bob.setSurname("Brown");

        Rental r5 = new Rental();
        r5.setCustomer(bob);
        r5.setDueDate(sdf.parse("2023-10-03"));
        r5.setBackDate(sdf.parse("2023-10-04")); // 已归还

        store.setRentals(Collections.singletonList(r5));

        Date current = sdf.parse("2023-10-05");
        List<Customer> overdue = store.findCustomersWithOverdueRentals(current);

        assertTrue(overdue.isEmpty());
    }

    @Test
    public void tc5_futureDueDateRentals() throws Exception {
        Store store = new Store();

        Customer charlie = new Customer();
        charlie.setName("Charlie");
        charlie.setSurname("Green");

        Rental r6 = new Rental();
        r6.setCustomer(charlie);
        r6.setDueDate(sdf.parse("2025-10-15"));
        r6.setBackDate(null); // 未到期

        store.setRentals(Collections.singletonList(r6));

        Date current = sdf.parse("2025-10-10");
        List<Customer> overdue = store.findCustomersWithOverdueRentals(current);

        assertTrue(overdue.isEmpty());
    }
}

/*
 * compile_result:
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.046
 * 
 * OK (5 tests)
 * 
 * 
 */