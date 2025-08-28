import static org.junit.Assert.*;
import java.util.List;
public class CountRentedVehiclesTest {

    @org.junit.Test
    public void tc1_CountRentedVehiclesWithNoRentedVehicles() {
        // Test logic (implement test case 1 set up)
        Company company = new Company("FastDeliveryInc");
        company.addVehicle(new OwnedVehicle("ABC123"));
        company.addVehicle(new OwnedVehicle("XYZ789"));
        company.addVehicle(new OwnedVehicle("LMN456"));

        // Assertions
        assertEquals("Rented vehicle count incorrect", 0, company.getRentedVehicleCount());
    }

    @org.junit.Test
    public void tc2_CountRentedVehiclesWithOneRentedVehicle() {
        // Test logic (implement test case 2 set up)
        Company company = new Company("QuickEats");
        company.addVehicle(new OwnedVehicle("GHI101"));
        company.addVehicle(new RentedVehicle("JKL202"));
        company.addVehicle(new OwnedVehicle("MNO303"));
        company.addVehicle(new RentedVehicle("PQR404"));

        // Assertions
        assertEquals("Rented vehicle count incorrect", 2, company.getRentedVehicleCount());
    }

    @org.junit.Test
    public void tc3_CountRentedVehiclesAllRented() {
        // Test logic (implement test case 3 set up)
        Company company = new Company("FoodExpress");
        company.addVehicle(new RentedVehicle("STU505"));
        company.addVehicle(new RentedVehicle("VWX606"));
        company.addVehicle(new RentedVehicle("YZA707"));
        company.addVehicle(new RentedVehicle("BCD808"));
        company.addVehicle(new RentedVehicle("EFG909"));

        // Assertions
        assertEquals("Rented vehicle count incorrect", 5, company.getRentedVehicleCount());
    }

    @org.junit.Test
    public void tc4_CountRentedVehiclesWithMixedVehicleTypes() {
        // Test logic (implement test case 4 set up)
        Company company = new Company("DailyDeliveries");
        company.addVehicle(new OwnedVehicle("HIJ010"));
        company.addVehicle(new RentedVehicle("KLM111"));
        company.addVehicle(new OwnedVehicle("NOP222"));
        company.addVehicle(new RentedVehicle("QRS333"));
        company.addVehicle(new OwnedVehicle("TUV444"));
        company.addVehicle(new OwnedVehicle("WXY555"));

        // Assertions
        assertEquals("Rented vehicle count incorrect", 2, company.getRentedVehicleCount());
    }

    @org.junit.Test
    public void tc5_CountRentedVehiclesWithNoVehicles() {
        // Test logic (implement test case 5 set up)
        Company company = new Company("DeliveriesRUs");
        // No vehicles added

        // Assertions
        assertEquals("Rented vehicle count incorrect", 0, company.getRentedVehicleCount());
    }
}
