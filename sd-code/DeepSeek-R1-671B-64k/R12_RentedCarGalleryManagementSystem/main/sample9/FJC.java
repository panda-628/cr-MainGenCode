import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * Represents a car in the store's gallery.
 */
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(plate, car.plate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(plate);
    }
}

/**
 * Represents a customer who rents cars.
 */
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(name, customer.name) &&
                Objects.equals(surname, customer.surname) &&
                Objects.equals(address, customer.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, address);
    }
}

/**
 * Represents a car rental transaction.
 */
class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate backDate;
    private String leasingTerms;

public Rental() {
    }
    public Rental(Car car, Customer customer, LocalDate startDate, LocalDate dueDate, String leasingTerms) {
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.leasingTerms = leasingTerms;
    }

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

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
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

    public String getLeasingTerms() {
        return leasingTerms;
    }

    public void setLeasingTerms(String leasingTerms) {
        this.leasingTerms = leasingTerms;
    }
}

/**
 * Represents a car rental store with inventory and rental management.
 */
 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    /**
     * Adds a new car to the store.
     * @param car Car to be added
     */
public Store() {
    }
    public void addCar(Car car) {
        cars.add(car);
    }

    /**
     * Adds a new customer to the store.
     * @param customer Customer to be added
     */
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Gets all cars in the store.
     * @return List of all cars
     */
    public List<Car> getCars() {
        return cars;
    }

    /**
     * Gets all customers in the store.
     * @return List of all customers
     */
    public List<Customer> getCustomers() {
        return customers;
    }

    /**
     * Gets all rental transactions.
     * @return List of all rentals
     */
    public List<Rental> getRentals() {
        return rentals;
    }

    /**
     * Rents a car to a customer.
     * @param car Car to be rented
     * @param customer Customer renting the car
     * @param startDate Rental start date
     * @param dueDate Rental due date
     * @param leasingTerms Leasing terms
     */
    public void rentCar(Car car, Customer customer, LocalDate startDate, LocalDate dueDate, String leasingTerms) {
        Rental rental = new Rental(car, customer, startDate, dueDate, leasingTerms);
        rentals.add(rental);
    }

    /**
     * Returns a rented car and updates rental status.
     * @param car Car being returned
     * @param returnDate Date of return
     * @throws IllegalStateException if car is not currently rented
     */
    public void returnCar(Car car, LocalDate returnDate) {
        Rental activeRental = rentals.stream()
            .filter(r -> r.getCar().equals(car) && r.getBackDate() == null)
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Car is not currently rented"));
        activeRental.setBackDate(returnDate);
    }

    /**
     * Identifies available cars in the store sorted by daily price.
     * A car is available if it doesn't have an active rental (backDate is null).
     * @return List of available cars sorted by daily price (ascending)
     */
    public List<Car> identifyAvailableCars() {
        Set<Car> rentedCars = new HashSet<>();
        for (Rental rental : rentals) {
            if (rental.getBackDate() == null) {
                rentedCars.add(rental.getCar());
            }
        }
        
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (!rentedCars.contains(car)) {
                availableCars.add(car);
            }
        }
        
        availableCars.sort(Comparator.comparingDouble(Car::getDailyPrice));
        return availableCars;
    }

    /**
     * Calculates total revenue generated from all rentals.
     * Revenue = (number of rental days) * (car's daily price).
     * For ongoing rentals, calculates until current date.
     * @return Total revenue amount
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        LocalDate today = LocalDate.now();
        
        for (Rental rental : rentals) {
            long daysRented;
            if (rental.getBackDate() != null) {
                daysRented = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getBackDate());
            } else {
                daysRented = ChronoUnit.DAYS.between(rental.getStartDate(), today);
            }
            totalRevenue += daysRented * rental.getCar().getDailyPrice();
        }
        
        return totalRevenue;
    }

    /**
     * Lists customers with overdue rentals.
     * Overdue = backDate is null and current date is after dueDate.
     * @return List of customers with overdue rentals (distinct)
     */
    public List<Customer> listCustomersWithOverdueRentals() {
        LocalDate today = LocalDate.now();
        Set<Customer> overdueCustomers = new HashSet<>();
        
        for (Rental rental : rentals) {
            if (rental.getBackDate() == null && today.isAfter(rental.getDueDate())) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        
        return new ArrayList<>(overdueCustomers);
    }

    /**
     * Calculates average daily price of all cars in the store.
     * @return Average price or 0.0 if no cars exist
     */
    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        
        double totalPrice = 0.0;
        for (Car car : cars) {
            totalPrice += car.getDailyPrice();
        }
        
        return totalPrice / cars.size();
    }

    /**
     * Counts number of cars rented per customer.
     * @return Map with customers as keys and rental counts as values
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> rentalCounts = new HashMap<>();
        
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            rentalCounts.put(customer, rentalCounts.getOrDefault(customer, 0) + 1);
        }
        
        return rentalCounts;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:34:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
