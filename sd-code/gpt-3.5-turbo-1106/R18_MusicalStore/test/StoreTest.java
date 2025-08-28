import static org.junit.Assert.*;
import java.util.*;
import org.junit.*;
public class StoreTest {

    private Store store;
    private Tape tapeA, tapeB, tapeX, tapeY, tapeZ, tapeM, tapeN, tape1;
    private Customer customer1, customer2;

    @Before
    public void setUp() {
        store = new Store();

        // Create sample tapes
        tapeA = new Tape(5.99);
        tapeB = new Tape(3.99);
        tapeX = new Tape(4.99);
        tapeY = new Tape(6.49);
        tapeZ = new Tape(2.99);
        tapeM = new Tape(7.99);
        tapeN = new Tape(4.49);
        tape1 = new Tape(3.49);

        // Create sample customers
        customer1 = new Customer();
        customer2 = new Customer();
    }

    @Test
    public void testFindMostRequestedTapes_ClearFavoriteTape() {
        // Add 5 requests for TapeA
        for (int i = 0; i < 5; i++) {
            store.getRequests().add(customer1.requestTape(tapeA));
        }

        // Add 2 requests for TapeB
        for (int i = 0; i < 2; i++) {
            store.getRequests().add(customer1.requestTape(tapeB));
        }

        List<Tape> result = store.findMostRequestedTapes();
        assertEquals(1, result.size());
        assertTrue(result.contains(tapeA));
    }

    @Test
    public void testFindMostRequestedTapes_MultipleTopTapes() {
        // Add 3 requests for TapeX
        for (int i = 0; i < 3; i++) {
            store.getRequests().add(customer1.requestTape(tapeX));
        }

        // Add 3 requests for TapeY
        for (int i = 0; i < 3; i++) {
            store.getRequests().add(customer1.requestTape(tapeY));
        }

        // Add 1 request for TapeZ
        store.getRequests().add(customer1.requestTape(tapeZ));

        List<Tape> result = store.findMostRequestedTapes();
        assertEquals(2, result.size());
        assertTrue(result.contains(tapeX));
        assertTrue(result.contains(tapeY));
    }

    @Test
    public void testFindMostRequestedTapes_NewStoreRequests() {
        // Store with no requests
        List<Tape> result = store.findMostRequestedTapes();
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testFindMostRequestedTapes_SingleRequestScenario() {
        // Add single request for Tape1
        store.getRequests().add(new TapeRequest(customer1, tape1));

        List<Tape> result = store.findMostRequestedTapes();
        assertEquals(1, result.size());
        assertTrue(result.contains(tape1));
    }

    @Test
    public void testFindMostRequestedTapes_RequestPatternChanges() {
        // Add 2 requests for TapeM (early)
        for (int i = 0; i < 2; i++) {
            store.getRequests().add(new TapeRequest(customer1, tapeM));
        }

        // Add 5 requests for TapeN (recent)
        for (int i = 0; i < 5; i++) {
            store.getRequests().add(new TapeRequest(customer2, tapeN));
        }

        List<Tape> result = store.findMostRequestedTapes();
        assertEquals(1, result.size());
        assertTrue(result.contains(tapeN));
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
 * Time: 0.013
 * 
 * OK (5 tests)
 * 
 * 
 */