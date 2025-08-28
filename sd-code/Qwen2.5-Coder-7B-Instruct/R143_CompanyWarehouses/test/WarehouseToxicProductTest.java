import static org.junit.Assert.*;
import java.util.*;
import org.junit.Test;
public class WarehouseToxicProductTest {

    // Testing: getToxicProductNames(): List<String>
    @Test
    public void tc1_WarehouseWithMultipleToxicProducts() {
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityA");
        warehouse.setAddress("W1");
        warehouse.setSurface(500);

        // Adding toxic product "ChemX"
        Product chemX = new Product();
        chemX.setName("ChemX");
        chemX.setToxic(true);
        Supplier supplier1 = new Supplier();
        supplier1.setName("S1");
        chemX.setSupplier(supplier1);
        ProductOccupation occupation1 = new ProductOccupation();
        occupation1.setProduct(chemX);
        occupation1.setVolume(10);

        // Adding toxic product "PaintY"
        Product paintY = new Product();
        paintY.setName("PaintY");
        paintY.setToxic(true);
        Supplier supplier2 = new Supplier();
        supplier2.setName("S2");
        paintY.setSupplier(supplier2);
        ProductOccupation occupation2 = new ProductOccupation();
        occupation2.setProduct(paintY);
        occupation2.setVolume(5);

        // Adding non-toxic product "ToolZ"
        Product toolZ = new Product();
        toolZ.setName("ToolZ");
        toolZ.setToxic(false);
        Supplier supplier3 = new Supplier();
        supplier3.setName("S3");
        toolZ.setSupplier(supplier3);
        ProductOccupation occupation3 = new ProductOccupation();
        occupation3.setProduct(toolZ);
        occupation3.setVolume(15);

        // Set Product Occupations
        warehouse.setOccupations(Arrays.asList(occupation1, occupation2, occupation3));
        company.setWarehouses(Collections.singletonList(warehouse));

        // Action
        List<String> toxicProducts = warehouse.getToxicProductNames();

        // Assertions
        assertEquals("Toxic product list size mismatch", 2, toxicProducts.size());
        assertTrue("Toxic product ChemX missing", toxicProducts.contains("ChemX"));
        assertTrue("Toxic product PaintY missing", toxicProducts.contains("PaintY"));
    }

    @Test
    public void tc2_WarehouseWithNoToxicProducts() {
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityB");
        warehouse.setAddress("W2");
        warehouse.setSurface(300);

        // Adding non-toxic product "BoxA"
        Product boxA = new Product();
        boxA.setName("BoxA");
        boxA.setToxic(false);
        Supplier supplier1 = new Supplier();
        supplier1.setName("S1");
        boxA.setSupplier(supplier1);
        ProductOccupation occupation1 = new ProductOccupation();
        occupation1.setProduct(boxA);
        occupation1.setVolume(8);

        // Adding non-toxic product "CableB"
        Product cableB = new Product();
        cableB.setName("CableB");
        cableB.setToxic(false);
        Supplier supplier4 = new Supplier();
        supplier4.setName("S4");
        cableB.setSupplier(supplier4);
        ProductOccupation occupation2 = new ProductOccupation();
        occupation2.setProduct(cableB);
        occupation2.setVolume(3);

        // Set Product Occupations
        warehouse.setOccupations(Arrays.asList(occupation1, occupation2));
        company.setWarehouses(Collections.singletonList(warehouse));

        // Action
        List<String> toxicProducts = warehouse.getToxicProductNames();

        // Assertions
        assertEquals("Toxic product list should be empty", 0, toxicProducts.size());
    }

    @Test
    public void tc3_EmptyWarehouse() {
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityC");
        warehouse.setAddress("W3");
        warehouse.setSurface(200);
        warehouse.setOccupations(Collections.emptyList());

        company.setWarehouses(Collections.singletonList(warehouse));

        // Action
        List<String> toxicProducts = warehouse.getToxicProductNames();

        // Assertions
        assertEquals("Toxic product list should be empty", 0, toxicProducts.size());
    }

    @Test
    public void tc4_NonExistentWarehouse() {
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityE");
        warehouse.setAddress("W4");
        warehouse.setSurface(300);
        warehouse.setOccupations(Collections.emptyList());

        company.setWarehouses(Collections.singletonList(warehouse));

        // Searching in a non-existent warehouse "W5"
        List<Warehouse> allWarehouses = company.getWarehouses();
        Warehouse searchedWarehouse = allWarehouses.stream()
                .filter(w -> "W5".equals(w.getAddress()))
                .findFirst()
                .orElse(null);

        // Action
        List<String> toxicProducts = (searchedWarehouse != null) ? searchedWarehouse.getToxicProductNames() : Collections.emptyList();

        // Assertions
        assertEquals("Toxic product list should be empty", 0, toxicProducts.size());
    }

    @Test
    public void tc5_WarehouseWithSingleToxicProduct() {
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityD");
        warehouse.setAddress("W6");
        warehouse.setSurface(400);

        // Adding toxic product "AcidK"
        Product acidK = new Product();
        acidK.setName("AcidK");
        acidK.setToxic(true);
        Supplier supplier5 = new Supplier();
        supplier5.setName("S5");
        acidK.setSupplier(supplier5);
        ProductOccupation occupation = new ProductOccupation();
        occupation.setProduct(acidK);
        occupation.setVolume(12);

        // Set Product Occupations
        warehouse.setOccupations(Collections.singletonList(occupation));
        company.setWarehouses(Collections.singletonList(warehouse));

        // Action
        List<String> toxicProducts = warehouse.getToxicProductNames();

        // Assertions
        assertEquals("Toxic product list size mismatch", 1, toxicProducts.size());
        assertTrue("Toxic product AcidK missing", toxicProducts.contains("AcidK"));
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.013

OK (5 tests)


*/