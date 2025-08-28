
import static org.junit.Assert.*;
import org.junit.Test;

import java.util.Date;
public class DeliveryDepartmentWorkingHoursTest {

    @Test
    public void tc1_singleWorkerInDeliveryDepartment() {
        // Test Case 1: Single worker in delivery department

        // Setup
        Company company = new Company();
        Department deliveryDepartment = new Department(DepartmentType.DELIVERY);
        Worker worker = new ShiftWorker("Delivery", "John Doe", new Date(), "123456789", 40, 15.0, 5.0);

        deliveryDepartment.addEmployee(worker);
        company.addDepartment(deliveryDepartment);

        // Assertions
        assertEquals("Average working hours mismatch", 40.00, deliveryDepartment.calculateAverageWorkerWorkingHours(),
                0.01);
    }

    @Test
    public void tc2_multipleWorkersInDeliveryDepartmentSameHours() {
        // Test Case 2: Multiple workers in delivery department with same hours

        // Setup
        Company company = new Company();
        Department deliveryDepartment = new Department(DepartmentType.DELIVERY);
        Worker worker1 = new ShiftWorker("Delivery", "John Doe", new Date(), "123456789", 35, 15.0, 5.0);
        Worker worker2 = new ShiftWorker("Delivery", "Jane Roe", new Date(), "987654321", 35, 15.0, 5.0);
        Worker worker3 = new ShiftWorker("Delivery", "Alex Smith", new Date(), "192837465", 35, 15.0, 5.0);

        deliveryDepartment.addEmployee(worker1);
        deliveryDepartment.addEmployee(worker2);
        deliveryDepartment.addEmployee(worker3);
        company.addDepartment(deliveryDepartment);

        // Assertions
        assertEquals("Average working hours mismatch", 35.00, deliveryDepartment.calculateAverageWorkerWorkingHours(),
                0.01);
    }

    @Test
    public void tc3_multipleWorkersInDeliveryDepartmentDifferentHours() {
        // Test Case 3: Multiple workers in delivery department with different hours

        // Setup
        Company company = new Company();
        Department deliveryDepartment = new Department(DepartmentType.DELIVERY);
        Worker worker1 = new ShiftWorker("Delivery", "John Doe", new Date(), "123456789", 20, 15.0, 5.0);
        Worker worker2 = new ShiftWorker("Delivery", "Jane Roe", new Date(), "987654321", 30, 15.0, 5.0);

        deliveryDepartment.addEmployee(worker1);
        deliveryDepartment.addEmployee(worker2);
        company.addDepartment(deliveryDepartment);

        // Assertions
        assertEquals("Average working hours mismatch", 25.00, deliveryDepartment.calculateAverageWorkerWorkingHours(),
                0.01);
    }

    @Test
    public void tc4_deliveryDepartmentWithNoWorkers() {
        // Test Case 4: Delivery department with no workers

        // Setup
        Company company = new Company();
        Department deliveryDepartment = new Department(DepartmentType.DELIVERY);

        company.addDepartment(deliveryDepartment);

        // Assertions
        assertEquals("Average working hours mismatch", 0.00, deliveryDepartment.calculateAverageWorkerWorkingHours(),
                0.01);
    }

    @Test
    public void tc5_deliveryDepartmentMixedWithOtherDepartments() {
        // Test Case 5: Delivery department mixed with other departments

        // Setup
        Company company = new Company();
        Department deliveryDepartment = new Department(DepartmentType.DELIVERY);
        Worker worker1 = new ShiftWorker("Delivery", "John Doe", new Date(), "123456789", 25, 15.0, 5.0);
        Worker worker2 = new ShiftWorker("Delivery", "Jane Roe", new Date(), "987654321", 32, 15.0, 5.0);
        Worker worker3 = new ShiftWorker("Delivery", "Alex Smith", new Date(), "192837465", 28, 15.0, 5.0);

        deliveryDepartment.addEmployee(worker1);
        deliveryDepartment.addEmployee(worker2);
        deliveryDepartment.addEmployee(worker3);
        company.addDepartment(deliveryDepartment);

        Department productionDepartment = new Department(DepartmentType.PRODUCTION);
        Worker productionWorker = new ShiftWorker("Production", "Mike Johnson", new Date(), "555555555", 40, 20.0,
                10.0);
        productionDepartment.addEmployee(productionWorker);
        company.addDepartment(productionDepartment);

        Department controlDepartment = new Department(DepartmentType.CONTROL);
        Worker controlWorker = new ShiftWorker("Control", "Emily Williams", new Date(), "777777777", 45, 22.0, 12.0);
        controlDepartment.addEmployee(controlWorker);
        company.addDepartment(controlDepartment);

        // Assertions
        assertEquals("Average working hours mismatch for delivery department", 28.33,
                deliveryDepartment.calculateAverageWorkerWorkingHours(), 0.01);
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
 * Time: 0.012
 * 
 * OK (5 tests)
 * 
 * 
 */