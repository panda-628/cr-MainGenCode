import static org.junit.Assert.*;
import java.util.*;
public class UniqueSuppliersTest {

    @org.junit.Test
    public void testWarehouseWithMultipleSuppliers() {
        // Set up company and warehouse
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityE");
        warehouse.setSurface(350);
        warehouse.setAddress("123 Street");
        company.getWarehouses().add(warehouse);

        // Add product occupations with suppliers
        Supplier supplier1 = new Supplier();
        supplier1.setName("S6");
        Supplier supplier2 = new Supplier();
        supplier2.setName("S7");

        Product product1 = new Product();
        product1.setName("Item1");
        product1.setSupplier(supplier1);

        Product product2 = new Product();
        product2.setName("Item2");
        product2.setSupplier(supplier2);

        Product product3 = new Product();
        product3.setName("Item3");
        product3.setSupplier(supplier1); // Duplicate supplier

        ProductOccupation occupation1 = new ProductOccupation();
        occupation1.setProduct(product1);
        warehouse.getOccupations().add(occupation1);

        ProductOccupation occupation2 = new ProductOccupation();
        occupation2.setProduct(product2);
        warehouse.getOccupations().add(occupation2);

        ProductOccupation occupation3 = new ProductOccupation();
        occupation3.setProduct(product3);
        warehouse.getOccupations().add(occupation3);

        // Action
        List<Supplier> uniqueSuppliers = warehouse.getUniqueSuppliers();

        // Assertions
        assertEquals("Supplier count mismatch", 2, uniqueSuppliers.size());
        assertEquals("First supplier mismatch", "S6", uniqueSuppliers.get(0).getName());
        assertEquals("Second supplier mismatch", "S7", uniqueSuppliers.get(1).getName());
    }

    @org.junit.Test
    public void testWarehouseWithSingleProduct() {
        // Set up company and warehouse
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityF");
        warehouse.setSurface(250);
        warehouse.setAddress("456 Avenue");
        company.getWarehouses().add(warehouse);

        // Add product occupation with supplier
        Supplier supplier = new Supplier();
        supplier.setName("S8");

        Product product = new Product();
        product.setName("Item4");
        product.setSupplier(supplier);

        ProductOccupation occupation = new ProductOccupation();
        occupation.setProduct(product);
        warehouse.getOccupations().add(occupation);

        // Action
        List<Supplier> uniqueSuppliers = warehouse.getUniqueSuppliers();

        // Assertions
        assertEquals("Supplier count mismatch", 1, uniqueSuppliers.size());
        assertEquals("Supplier name mismatch", "S8", uniqueSuppliers.get(0).getName());
    }

    @org.junit.Test
    public void testEmptyWarehouse() {
        // Set up company and warehouse
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityG");
        warehouse.setSurface(150);
        warehouse.setAddress("789 Boulevard");
        company.getWarehouses().add(warehouse);

        // Action
        List<Supplier> uniqueSuppliers = warehouse.getUniqueSuppliers();

        // Assertions
        assertTrue("Supplier list should be empty", uniqueSuppliers.isEmpty());
    }

    @org.junit.Test
    public void testNonExistentWarehouse() {
        // Set up company without any warehouses
        Company company = new Company();

        // Action
        boolean warehouseExists = company.getWarehouses().stream()
                .anyMatch(w -> w.getCity().equals("W10"));

        // Assertions
        assertFalse("Warehouse should not exist", warehouseExists);
    }

    @org.junit.Test
    public void testWarehouseWithProductsFromSameSupplier() {
        // Set up company and warehouse
        Company company = new Company();
        Warehouse warehouse = new Warehouse();
        warehouse.setCity("CityH");
        warehouse.setSurface(300);
        warehouse.setAddress("321 Alley");
        company.getWarehouses().add(warehouse);

        // Add product occupations with the same supplier
        Supplier supplier = new Supplier();
        supplier.setName("S9");

        Product product1 = new Product();
        product1.setName("A1");
        product1.setSupplier(supplier);

        Product product2 = new Product();
        product2.setName("A2");
        product2.setSupplier(supplier);

        ProductOccupation occupation1 = new ProductOccupation();
        occupation1.setProduct(product1);
        warehouse.getOccupations().add(occupation1);

        ProductOccupation occupation2 = new ProductOccupation();
        occupation2.setProduct(product2);
        warehouse.getOccupations().add(occupation2);

        // Action
        List<Supplier> uniqueSuppliers = warehouse.getUniqueSuppliers();

        // Assertions
        assertEquals("Supplier count mismatch", 1, uniqueSuppliers.size());
        assertEquals("Supplier name mismatch", "S9", uniqueSuppliers.get(0).getName());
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