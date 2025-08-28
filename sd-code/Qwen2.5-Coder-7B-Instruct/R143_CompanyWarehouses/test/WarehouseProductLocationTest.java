import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class WarehouseProductLocationTest {
    // Test Case 1: "Product in multiple warehouses"
    @Test
    public void testProductInMultipleWarehouses() {
        // Set up company and warehouses
        Company company = new Company();
        Warehouse warehouse1 = new Warehouse();
        warehouse1.setCity("CityM");
        warehouse1.setAddress("W22_addr");
        Warehouse warehouse2 = new Warehouse();
        warehouse2.setCity("CityN");
        warehouse2.setAddress("W23_addr");

        // Add product "MaterialX" to both warehouses
        Product product1 = new Product();
        product1.setName("MaterialX");
        ProductOccupation occupation1 = new ProductOccupation();
        occupation1.setProduct(product1);
        warehouse1.getOccupations().add(occupation1);

        ProductOccupation occupation2 = new ProductOccupation();
        occupation2.setProduct(product1);
        warehouse2.getOccupations().add(occupation2);

        // Add warehouses to company
        company.getWarehouses().add(warehouse1);
        company.getWarehouses().add(warehouse2);

        // Action: Find locations of "MaterialX" in C1
        List<Map.Entry<String, String>> productLocations = company.findProductLocations("MaterialX");

        // Assertions
        assertEquals("Incorrect number of warehouses", 2, productLocations.size());
        assertEquals("Missing CityM entry", "CityM", productLocations.get(0).getKey());
        assertEquals("Missing W22_addr entry", "W22_addr", productLocations.get(0).getValue());
        assertEquals("Missing CityN entry", "CityN", productLocations.get(1).getKey());
        assertEquals("Missing W23_addr entry", "W23_addr", productLocations.get(1).getValue());
    }

    // Test Case 2: "Product in single warehouse"
    @Test
    public void testProductInSingleWarehouse() {
        // Set up company and warehouse
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityO");
        warehouse.setAddress("W24_addr");

        // Add product "DeviceY" to warehouse
        Product product = new Product();
        product.setName("DeviceY");
        ProductOccupation occupation = new ProductOccupation();
        occupation.setProduct(product);
        warehouse.getOccupations().add(occupation);

        // Add warehouse to company
        company.getWarehouses().add(warehouse);

        // Action: Find locations of "DeviceY" in C1
        List<Map.Entry<String, String>> productLocations = company.findProductLocations("DeviceY");

        // Assertions
        assertEquals("Incorrect number of warehouses", 1, productLocations.size());
        assertEquals("Missing CityO entry", "CityO", productLocations.get(0).getKey());
        assertEquals("Missing W24_addr entry", "W24_addr", productLocations.get(0).getValue());
    }

    // Test Case 3: "Non-existent product"
    @Test
    public void testProductNotExists() {
        // Set up company and warehouse
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityR");
        warehouse.setAddress("W25_addr");

        // Add product "PartZ" to warehouse
        Product product = new Product();
        product.setName("PartZ");
        ProductOccupation occupation = new ProductOccupation();
        occupation.setProduct(product);
        warehouse.getOccupations().add(occupation);

        // Add warehouse to company
        company.getWarehouses().add(warehouse);

        // Action: Find locations of "ToolW" in C1
        List<Map.Entry<String, String>> productLocations = company.findProductLocations("ToolW");

        // Assertions
        assertEquals("Expecting no product locations", 0, productLocations.size());
    }

    // Test Case 4: "Product in no warehouses"
    @Test
    public void testProductInNoWarehouses() {
        // Set up company with empty warehouses
        Company company = new Company();
        Warehouse warehouse1 = new Warehouse();
        warehouse1.setCity("CityS");
        warehouse1.setAddress("W26_addr");
        Warehouse warehouse2 = new Warehouse();
        warehouse2.setCity("CityT");
        warehouse2.setAddress("W27_addr");

        // Add warehouses to company
        company.getWarehouses().add(warehouse1);
        company.getWarehouses().add(warehouse2);

        // Action: Find locations of "ItemV" in C1
        List<Map.Entry<String, String>> productLocations = company.findProductLocations("ItemV");

        // Assertions
        assertEquals("Expecting no product locations", 0, productLocations.size());
    }

    // Test Case 5: "Product in all warehouses"
    @Test
    public void testProductInAllWarehouses() {
        // Set up company and warehouses
        Company company = new Company();
        Warehouse warehouse1 = new Warehouse();
        warehouse1.setCity("CityP");
        warehouse1.setAddress("W28_addr");
        Warehouse warehouse2 = new Warehouse();
        warehouse2.setCity("CityQ");
        warehouse2.setAddress("W29_addr");

        // Add product "CommonPart" to both warehouses
        Product product = new Product();
        product.setName("CommonPart");
        ProductOccupation occupation1 = new ProductOccupation();
        occupation1.setProduct(product);
        warehouse1.getOccupations().add(occupation1);

        ProductOccupation occupation2 = new ProductOccupation();
        occupation2.setProduct(product);
        warehouse2.getOccupations().add(occupation2);

        // Add warehouses to company
        company.getWarehouses().add(warehouse1);
        company.getWarehouses().add(warehouse2);

        // Action: Find locations of "CommonPart" in C1
        List<Map.Entry<String, String>> productLocations = company.findProductLocations("CommonPart");

        // Assertions
        assertEquals("Incorrect number of warehouses", 2, productLocations.size());
        assertEquals("Missing CityP entry", "CityP", productLocations.get(0).getKey());
        assertEquals("Missing W28_addr entry", "W28_addr", productLocations.get(0).getValue());
        assertEquals("Missing CityQ entry", "CityQ", productLocations.get(1).getKey());
        assertEquals("Missing W29_addr entry", "W29_addr", productLocations.get(1).getValue());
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
 * Time: 0.017
 * 
 * OK (5 tests)
 * 
 * 
 */