import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;

public Car() {
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
    }

    // Getters and setters
    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public double getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }
}

 class Customer {
    private String name;
    private String surname;
    private String address;

public Customer() {
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    // hashCode and equals for distinct customer identification
    @Override
    public int hashCode() {
        return Objects.hash(name, surname, address);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Customer other = (Customer) obj;
        return Objects.equals(name, other.name) &&
               Objects.equals(surname, other.surname) &&
               Objects.equals(address, other.address);
    }
}

 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate backDate;
    private double totalAmount;

    public Rental(Car car, Customer customer, LocalDate startDate, 
                  LocalDate dueDate, double totalAmount) {
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.totalAmount = totalAmount;
    }

    // Getters and setters
public Rental() {
    }
    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getBackDate() { return backDate; }
    public void setBackDate(LocalDate backDate) { this.backDate = backDate; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}

 class CarRentalStore {
    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    // Car management
public CarRentalStore() {
    }
    public void addCar(Car car) { cars.add(car); }
    public void removeCar(Car car) { cars.remove(car); }

    // Rental operations
    public void rentCar(Car car, Customer customer, LocalDate startDate, LocalDate dueDate) {
        long rentalDays = java.time.temporal.ChronoUnit.DAYS.between(startDate, dueDate);
        double totalAmount = rentalDays * car.getDailyPrice();
        rentals.add(new Rental(car, customer, startDate, dueDate, totalAmount));
    }

    public void returnCar(Car car, LocalDate backDate) {
        rentals.stream()
            .filter(r -> r.getCar().equals(car) && r.getBackDate() == null)
            .findFirst()
            .ifPresent(r -> r.setBackDate(backDate));
    }

    // Computational methods with Javadoc

    /**
     * Identifies available cars in the store (not currently rented). 
     * Cars are sorted by daily price in ascending order.
     * @return List of available cars. Returns empty list if no cars available.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> rentedCars = rentals.stream()
            .filter(r -> r.getBackDate() == null)
            .map(Rental::getCar)
            .collect(Collectors.toList());
            
        return cars.stream()
            .filter(car -> !rentedCars.contains(car))
            .sorted(Comparator.comparingDouble(Car::getDailyPrice))
            .collect(Collectors.toList());
    }

    /**
     * Calculates total revenue from all rentals.
     * @return Sum of total amounts from all rentals. Returns 0 if no rentals exist.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
            .mapToDouble(Rental::getTotalAmount)
            .sum();
    }

    /**
     * Lists customers with overdue rentals (back date not set and current date past due date).
     * @return Distinct list of customers with overdue rentals. Returns empty list if none.
     */
    public List<Customer> listCustomersWithOverdueRentals() {
        return rentals.stream()
            .filter(r -> r.getBackDate() == null)
            .filter(r -> LocalDate.now().isAfter(r.getDueDate()))
            .map(Rental::getCustomer)
            .distinct()
            .collect(Collectors.toList());
    }

    /**
     * Calculates average daily price of all cars in the store.
     * @return Average daily price. Returns 0.0 if no cars exist.
     */
    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) return 0.0;
        return cars.stream()
            .mapToDouble(Car::getDailyPrice)
            .average()
            .getAsDouble();
    }

    /**
     * Counts number of cars rented per customer.
     * @return Map with customers as keys and rental counts as values. 
     *         Returns empty map if no rentals exist.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        return rentals.stream()
            .collect(Collectors.groupingBy(
                Rental::getCustomer, 
                Collectors.collectingAndThen(Collectors.counting(), Long::intValue)
            ));
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:32:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
