import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car with properties like plate, model, and daily price.
 */
class Car {
    private String plate;
    private String model;
    private double dailyPrice;

public Car() {
    }
    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }
}

/**
 * Represents a customer with properties like name, surname, address, and rented car.
 */
class Customer {
    private String name;
    private String surname;
    private String address;
    private Car rentedCar;

public Customer() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Car getRentedCar() {
        return rentedCar;
    }

    public void setRentedCar(Car rentedCar) {
        this.rentedCar = rentedCar;
    }

    public void rentCar(Car car) {
        this.rentedCar = car;
    }

    public void returnCar() {
        this.rentedCar = null;
    }
}

/**
 * Represents a rental with properties like customer, rented car, rent date, due date, and back date.
 */
class Rental {
    private Customer customer;
    private Car rentedCar;
    private LocalDate rentDate;
    private LocalDate dueDate;
    private LocalDate backDate;

public Rental() {
    }
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Car getRentedCar() {
        return rentedCar;
    }

    public void setRentedCar(Car rentedCar) {
        this.rentedCar = rentedCar;
    }

    public LocalDate getRentDate() {
        return rentDate;
    }

    public void setRentDate(LocalDate rentDate) {
        this.rentDate = rentDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getBackDate() {
        return backDate;
    }

    public void setBackDate(LocalDate backDate) {
        this.backDate = backDate;
    }
}

/**
 * Manages the collection of cars and rentals, providing methods to identify available cars, calculate revenue, list overdue customers, determine average daily price, and count rentals per customer.
 */
class Gallery {
    private List<Car> cars;
    private List<Rental> rentals;

    public Gallery() {
        this.cars = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void removeCar(Car car) {
        cars.remove(car);
    }

    public void rentCar(Customer customer, Car car, LocalDate rentDate, LocalDate dueDate) {
        customer.rentCar(car);
        Rental rental = new Rental();
        rental.setCustomer(customer);
        rental.setRentedCar(car);
        rental.setRentDate(rentDate);
        rental.setDueDate(dueDate);
        rentals.add(rental);
    }

    public void returnCar(Customer customer) {
        Customer rentedCustomer = rentals.stream()
                .filter(rental -> rental.getRentedCar().getPlate().equals(customer.getRentedCar().getPlate()))
                .map(Rental::getCustomer)
                .findFirst()
                .orElse(null);
        if (rentedCustomer != null) {
            rentals.removeIf(rental -> rental.getCustomer().equals(rentedCustomer));
            rentedCustomer.returnCar();
        }
    }

    public List<Car> identifyAvailableCars() {
        return cars.stream()
                .filter(car -> !rentals.stream()
                        .anyMatch(rental -> rental.getRentedCar().getPlate().equals(car.getPlate())))
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    public double calculateTotalRevenue() {
        return rentals.stream()
                .filter(rental -> rental.getBackDate() != null)
                .mapToDouble(rental -> (rental.getBackDate().minusDays(rental.getRentDate().toEpochDay()).getDays() + 1) * rental.getRentedCar().getDailyPrice())
                .sum();
    }

    public List<Customer> listOverdueCustomers() {
        LocalDate today = LocalDate.now();
        return rentals.stream()
                .filter(rental -> rental.getBackDate() == null && rental.getDueDate().isBefore(today))
                .map(Rental::getCustomer)
                .collect(Collectors.toList());
    }

    public double averageDailyPrice() {
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0);
    }

    public Map<Customer, Integer> countRentalPerCustomer() {
        Map<Customer, Integer> rentalCounts = new HashMap<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            rentalCounts.put(customer, rentalCounts.getOrDefault(customer, 0) + 1);
        }
        return rentalCounts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:21:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:192: 错误: 找不到符号
                .mapToDouble(rental -> (rental.getBackDate().minusDays(rental.getRentDate().toEpochDay()).getDays() + 1) * rental.getRentedCar().getDailyPrice())
                                                                                                         ^
  符号:   方法 getDays()
  位置: 类 LocalDate
1 个错误
=== END COMPILE LOG ===*/
