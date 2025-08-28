import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car with its details.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean isRented;

    /**
     * Constructs a new car with the given details.
     * @param plate The plate number of the car.
     * @param model The model of the car.
     * @param dailyPrice The daily rental price of the car.
     */
public Car() {
        this.isRented = false;
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.isRented = false;
    }

    // Getters and Setters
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

    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean rented) {
        isRented = rented;
    }
}

/**
 * Represents a customer with their details and rental history.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentals;

    /**
     * Constructs a new customer with the given details.
     * @param name The name of the customer.
     * @param surname The surname of the customer.
     * @param address The address of the customer.
     */
public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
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

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }
}

/**
 * Represents a rental transaction.
 */
 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate rentalStartDate;
    private LocalDate dueDate;
    private LocalDate actualReturnDate;

    /**
     * Constructs a new rental with the given details.
     * @param car The car being rented.
     * @param customer The customer renting the car.
     * @param rentalStartDate The start date of the rental.
     * @param dueDate The due date of the rental.
     */
public Rental() {
        this.actualReturnDate = null;
    }
    public Rental(Car car, Customer customer, LocalDate rentalStartDate, LocalDate dueDate) {
        this.car = car;
        this.customer = customer;
        this.rentalStartDate = rentalStartDate;
        this.dueDate = dueDate;
        this.actualReturnDate = null;
        car.setRented(true);
        customer.addRental(this);
    }

    // Getters and Setters
    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LocalDate getRentalStartDate() {
        return rentalStartDate;
    }

    public void setRentalStartDate(LocalDate rentalStartDate) {
        this.rentalStartDate = rentalStartDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(LocalDate actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
        if (actualReturnDate != null) {
            car.setRented(false);
            customer.removeRental(this);
        }
    }
}

/**
 * Manages the car gallery and rental transactions.
 */
 class Store {
    private List<Car> cars;
    private List<Rental> rentals;

    /**
     * Constructs a new store with the given cars.
     * @param cars The list of cars in the gallery.
     */
public Store() {
        this.rentals = new ArrayList<>();
    }
    public Store(List<Car> cars) {
        this.cars = cars;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Identifies available cars in the store.
     * @return A list of available cars sorted by daily price.
     */
    public List<Car> identifyAvailableCars() {
        return cars.stream()
                .filter(car -> !car.isRented())
                .sorted(Comparator.comparing(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    /**
     * Calculates the total revenue generated by all rentals.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> {
                    if (rental.getActualReturnDate() != null) {
                        long daysRented = ChronoUnit.DAYS.between(rental.getRentalStartDate(), rental.getActualReturnDate());
                        return rental.getCar().getDailyPrice() * daysRented;
                    } else {
                        return 0.0;
                    }
                })
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * @return A list of customers with overdue rentals.
     */
    public List<Customer> listOverdueCustomers() {
        LocalDate today = LocalDate.now();
        return rentals.stream()
                .filter(rental -> rental.getActualReturnDate() == null && rental.getDueDate().isBefore(today))
                .map(Rental::getCustomer)
                .collect(Collectors.toList());
    }

    /**
     * Determines the average daily price of cars in the store.
     * @return The average daily price.
     */
    public double calculateAverageDailyPrice() {
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Counts the number of cars rented per customer.
     * @return A map of customers and their respective rental counts.
     */
    public Map<Customer, Integer> countRentalPerCustomer() {
        return rentals.stream()
                .collect(Collectors.groupingBy(Rental::getCustomer, Collectors.summingInt(rental -> 1)));
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:21:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:250: 错误: 程序包ChronoUnit不存在
                        long daysRented = ChronoUnit.DAYS.between(rental.getRentalStartDate(), rental.getActualReturnDate());
                                                    ^
1 个错误
=== END COMPILE LOG ===*/
