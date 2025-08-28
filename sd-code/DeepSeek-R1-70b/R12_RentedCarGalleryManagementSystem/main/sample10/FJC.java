import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car in the store with plate, model, daily price, and rental history.
 */
class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private List<Rental> rentals;

public Car() {
        this.rentals = new ArrayList<>();
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public double getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
}

/**
 * Represents a customer with personal information and rental history.
 */
class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentals;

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
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
}

/**
 * Represents a rental agreement with dates and associated car and customer.
 */
class Rental {
    private LocalDate rentedDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private Car car;
    private Customer customer;

public Rental() {
        this.returnDate = null;
    }
    public Rental(LocalDate rentedDate, LocalDate dueDate, Car car, Customer customer) {
        this.rentedDate = rentedDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.car = car;
        this.customer = customer;
    }

    // Getters and Setters
    public LocalDate getRentedDate() { return rentedDate; }
    public void setRentedDate(LocalDate rentedDate) { this.rentedDate = rentedDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}

/**
 * Manages the store's operations, including cars, customers, and rentals.
 */
 class StoreAssistant {
    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    public StoreAssistant() {
        this.cars = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public List<Car> getCars() { return cars; }
    public void setCars(List<Car> cars) { this.cars = cars; }
    public List<Customer> getCustomers() { return customers; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    /**
     * Adds a new car to the store.
     * @param car The car to be added.
     */
    public void addCar(Car car) {
        this.cars.add(car);
    }

    /**
     * Adds a new customer to the store.
     * @param customer The customer to be added.
     */
    public void addCustomer(Customer customer) {
        this.customers.add(customer);
    }

    /**
     * Adds a new rental agreement to the store, updating all relevant parties.
     * @param rental The rental to be added.
     */
    public void addRental(Rental rental) {
        this.rentals.add(rental);
        rental.getCar().getRentals().add(rental);
        rental.getCustomer().getRentals().add(rental);
    }

    /**
     * Identify available cars in the store. A car is available if it is not currently rented.
     * @return A list of available cars sorted by daily price in ascending order.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : this.cars) {
            boolean isAvailable = true;
            for (Rental rental : car.getRentals()) {
                if (rental.getReturnDate() == null) {
                    isAvailable = false;
                    break;
                }
            }
            if (isAvailable) {
                availableCars.add(car);
            }
        }
        availableCars.sort(Comparator.comparingDouble(Car::getDailyPrice));
        return availableCars;
    }

    /**
     * Calculate the total revenue generated by all completed rentals.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : this.rentals) {
            if (rental.getReturnDate() != null) {
                LocalDate rentedDate = rental.getRentedDate();
                LocalDate returnDate = rental.getReturnDate();
                long days = ChronoUnit.DAYS.between(rentedDate, returnDate) + 1;
                total += rental.getCar().getDailyPrice() * days;
            }
        }
        return total;
    }

    /**
     * List customers with overdue rentals. A rental is overdue if it has not been returned and the due date has passed.
     * @return A list of customers with overdue rentals.
     */
    public List<Customer> listOverdueCustomers() {
        LocalDate today = LocalDate.now();
        Set<Customer> overdueCustomers = new HashSet<>();
        for (Rental rental : this.rentals) {
            if (rental.getReturnDate() == null && rental.getDueDate().isBefore(today)) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return new ArrayList<>(overdueCustomers);
    }

    /**
     * Determine the average daily price of cars in the store.
     * @return The average daily price, or 0.0 if there are no cars.
     */
    public double calculateAverageDailyPrice() {
        if (this.cars.isEmpty()) {
            return 0.0;
        }
        double total = this.cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .sum();
        return total / this.cars.size();
    }

    /**
     * Count the number of cars rented per customer.
     * @return A map of customers to their rental counts.
     */
    public Map<Customer, Long> countRentalsPerCustomer() {
        Map<Customer, Long> rentalCounts = new HashMap<>();
        for (Rental rental : this.rentals) {
            Customer customer = rental.getCustomer();
            rentalCounts.put(customer, rentalCounts.getOrDefault(customer, 0L) + 1);
        }
        return rentalCounts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:49:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:170: 错误: 程序包ChronoUnit不存在
                long days = ChronoUnit.DAYS.between(rentedDate, returnDate) + 1;
                                      ^
1 个错误
=== END COMPILE LOG ===*/
