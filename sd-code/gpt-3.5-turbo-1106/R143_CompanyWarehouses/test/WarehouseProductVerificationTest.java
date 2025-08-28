import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class WarehouseProductVerificationTest {
    @Test
    public void testProductExistsInWarehouse() {
        // Setting up the warehouse
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityI");
        warehouse.setAddress("W17");

        // Adding ProductOccupation with a product
        Product product = new Product();
        product.setName("WidgetA");
        product.setToxic(false);

        ProductOccupation occupation = new ProductOccupation();
        occupation.setProduct(product);
        warehouse.setOccupations(Collections.singletonList(occupation));

        // Action: Verify product existence
        boolean result = warehouse.containsProduct("WidgetA");

        // Assertion
        assertEquals("Product should exist in the warehouse", true, result);
    }
    @Test
    public void testProductDoesNotExistInWarehouse() {
        // Setting up the warehouse
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityJ");
        warehouse.setAddress("W18");

        // Adding ProductOccupation with a different product
        Product product = new Product();
        product.setName("GadgetB");
        product.setToxic(false);

        ProductOccupation occupation = new ProductOccupation();
        occupation.setProduct(product);
        warehouse.setOccupations(Collections.singletonList(occupation));

        // Action: Verify non-existent product
        boolean result = warehouse.containsProduct("ToolC");

        // Assertion
        assertEquals("Product should not exist in the warehouse", false, result);
    }
    @Test
    public void testNonExistentWarehouse() {
        // Setting up the warehouse
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityK");
        warehouse.setAddress("W19");

        // Action: Verify product existence in uninitialized warehouse
        boolean result = warehouse.containsProduct("ItemX");

        // Assertion
        assertEquals("Product should not exist in a non-existent warehouse", false, result);
    }
    @Test
    public void testEmptyWarehouseCheck() {
        // Setting up the warehouse
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityK");
        warehouse.setAddress("W20");

        // Action: Verify product existence in an empty warehouse
        boolean result = warehouse.containsProduct("PartY");

        // Assertion
        assertEquals("Product should not exist in an empty warehouse", false, result);
    }
    @Test
    public void testMultipleProductsInWarehouse() {
        // Setting up the warehouse
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityL");
        warehouse.setAddress("W21");

        // Adding multiple products to the warehouse
        Product productA = new Product();
        productA.setName("CompA");

        Product productB = new Product();
        productB.setName("CompB");

        Product productC = new Product();
        productC.setName("CompC");

        ProductOccupation occupationA = new ProductOccupation();
        occupationA.setProduct(productA);

        ProductOccupation occupationB = new ProductOccupation();
        occupationB.setProduct(productB);

        ProductOccupation occupationC = new ProductOccupation();
        occupationC.setProduct(productC);

        warehouse.setOccupations(Arrays.asList(occupationA, occupationB, occupationC));

        // Action: Verify existence of CompB
        boolean result = warehouse.containsProduct("CompB");

        // Assertion
        assertEquals("Product CompB should exist in the warehouse", true, result);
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