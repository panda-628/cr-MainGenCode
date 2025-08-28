import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;

// Test class for the provided functional Java code
public class SupplierVolumeTest {

    @Test
    public void tc1_SupplierWithMultipleProducts() {
        // Test Case 1: Supplier with multiple products
        
        // Setting up Supplier "S10"
        Supplier supplierS10 = new Supplier();
        supplierS10.setName("S10");

        // Setting up Product "P1" and "P2"
        Product productP1 = new Product();
        productP1.setName("P1");
        productP1.setToxic(false);
        productP1.setSupplier(supplierS10);

        Product productP2 = new Product();
        productP2.setName("P2");
        productP2.setToxic(false);
        productP2.setSupplier(supplierS10);

        // Setting up ProductOccupations
        ProductOccupation occupationP1 = new ProductOccupation();
        occupationP1.setProduct(productP1);
        occupationP1.setVolume(5);

        ProductOccupation occupationP2 = new ProductOccupation();
        occupationP2.setProduct(productP2);
        occupationP2.setVolume(10);

        // Setting up Warehouses
        Warehouse warehouseW12 = new Warehouse();
        warehouseW12.setCity("City1");
        warehouseW12.setAddress("W12");
        warehouseW12.setOccupations(Collections.singletonList(occupationP1));

        Warehouse warehouseW13 = new Warehouse();
        warehouseW13.setCity("City2");
        warehouseW13.setAddress("W13");
        warehouseW13.setOccupations(Collections.singletonList(occupationP2));

        // Setting up Company
        Company companyC1 = new Company();
        companyC1.setWarehouses(Arrays.asList(warehouseW12, warehouseW13));

        // Action
        double actualVolume = companyC1.countTotalVolumeBySupplier("S10");

        // Assertion
        assertEquals("Volume mismatch for supplier with multiple products", 15.0, actualVolume, 0.01);
    }

    @Test
    public void tc2_SupplierWithNoProducts() {
        // Test Case 2: Supplier with no products
        
        // Setting up Supplier "S11"
        Supplier supplierS11 = new Supplier();
        supplierS11.setName("S11");

        // Setting up Company C2 without warehouses
        Company companyC2 = new Company();
        companyC2.setWarehouses(Collections.emptyList());

        // Action
        double actualVolume = companyC2.countTotalVolumeBySupplier("S11");

        // Assertion
        assertEquals("Volume mismatch for supplier with no products", 0.0, actualVolume, 0.01);
    }

    @Test
    public void tc3_NonExistentSupplier() {
        // Test Case 3: Non-existent supplier
        
        // Setting up Supplier "S10" and "S12"
        Supplier supplierS10 = new Supplier();
        supplierS10.setName("S10");

        Supplier supplierS12 = new Supplier();
        supplierS12.setName("S12");

        // Setting up Product "P1" and "P2"
        Product productP1 = new Product();
        productP1.setName("P1");
        productP1.setToxic(false);
        productP1.setSupplier(supplierS10);

        Product productP2 = new Product();
        productP2.setName("P2");
        productP2.setToxic(false);
        productP2.setSupplier(supplierS10);

        // Setting up ProductOccupations
        ProductOccupation occupationP1 = new ProductOccupation();
        occupationP1.setProduct(productP1);
        occupationP1.setVolume(5);

        ProductOccupation occupationP2 = new ProductOccupation();
        occupationP2.setProduct(productP2);
        occupationP2.setVolume(10);

        // Setting up Warehouse
        Warehouse warehouseW12 = new Warehouse();
        warehouseW12.setCity("City1");
        warehouseW12.setAddress("W12");
        warehouseW12.setOccupations(Arrays.asList(occupationP1, occupationP2));

        // Setting up Company
        Company companyC1 = new Company();
        companyC1.setWarehouses(Collections.singletonList(warehouseW12));

        // Action
        double actualVolume = companyC1.countTotalVolumeBySupplier("S13");

        // Assertion
        assertEquals("Volume mismatch for non-existent supplier", 0.0, actualVolume, 0.01);
    }

    @Test
    public void tc4_SupplierWithSingleProduct() {
        // Test Case 4: Supplier with single product
        
        // Setting up Supplier "S14"
        Supplier supplierS14 = new Supplier();
        supplierS14.setName("S14");

        // Setting up Product "P3"
        Product productP3 = new Product();
        productP3.setName("P3");
        productP3.setToxic(false);
        productP3.setSupplier(supplierS14);

        // Setting up ProductOccupation
        ProductOccupation occupationP3 = new ProductOccupation();
        occupationP3.setProduct(productP3);
        occupationP3.setVolume(8);

        // Setting up Warehouse
        Warehouse warehouseW14 = new Warehouse();
        warehouseW14.setCity("City3");
        warehouseW14.setAddress("W14");
        warehouseW14.setOccupations(Collections.singletonList(occupationP3));

        // Setting up Company
        Company companyC3 = new Company();
        companyC3.setWarehouses(Collections.singletonList(warehouseW14));

        // Action
        double actualVolume = companyC3.countTotalVolumeBySupplier("S14");

        // Assertion
        assertEquals("Volume mismatch for supplier with single product", 8.0, actualVolume, 0.01);
    }

    @Test
    public void tc5_SupplierWithProductsInMultipleWarehouses() {
        // Test Case 5: Supplier with products in multiple warehouses
        
        // Setting up Supplier "S15"
        Supplier supplierS15 = new Supplier();
        supplierS15.setName("S15");

        // Setting up Product "X1", "X2", "X3"
        Product productX1 = new Product();
        productX1.setName("X1");
        productX1.setToxic(false);
        productX1.setSupplier(supplierS15);

        Product productX2 = new Product();
        productX2.setName("X2");
        productX2.setToxic(false);
        productX2.setSupplier(supplierS15);

        Product productX3 = new Product();
        productX3.setName("X3");
        productX3.setToxic(false);
        productX3.setSupplier(supplierS15);

        // Setting up ProductOccupations
        ProductOccupation occupationX1 = new ProductOccupation();
        occupationX1.setProduct(productX1);
        occupationX1.setVolume(3);

        ProductOccupation occupationX2 = new ProductOccupation();
        occupationX2.setProduct(productX2);
        occupationX2.setVolume(7);

        ProductOccupation occupationX3 = new ProductOccupation();
        occupationX3.setProduct(productX3);
        occupationX3.setVolume(2);

        // Setting up Warehouses
        Warehouse warehouseW15 = new Warehouse();
        warehouseW15.setCity("City4");
        warehouseW15.setAddress("W15");
        warehouseW15.setOccupations(Arrays.asList(occupationX1, occupationX3));

        Warehouse warehouseW16 = new Warehouse();
        warehouseW16.setCity("City5");
        warehouseW16.setAddress("W16");
        warehouseW16.setOccupations(Collections.singletonList(occupationX2));

        // Setting up Company
        Company companyC4 = new Company();
        companyC4.setWarehouses(Arrays.asList(warehouseW15, warehouseW16));

        // Action
        double actualVolume = companyC4.countTotalVolumeBySupplier("S15");

        // Assertion
        assertEquals("Volume mismatch for supplier with products in multiple warehouses", 12.0, actualVolume, 0.01);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.018

OK (5 tests)


*/