import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private List<Rental> rentals = new ArrayList<>();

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

    public List<Rental> getRentals() {
        return new ArrayList<>(rentals);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    /**
     * Checks if the car is available for rent.
     * A car is available if it has no active rental (i.e., no rental with backDate null).
     * @return true if available, false otherwise.
     */
    public boolean isAvailable() {
        return rentals.stream().noneMatch(r -> r.getBackDate() == null);
    }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentals = new ArrayList<>();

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

    public List<Rental> getRentals() {
        return new ArrayList<>(rentals);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }
}

 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate backDate;
    private double rentedPrice;

public Rental() {
    }
    public Rental(Car car, Customer customer, LocalDate startDate, LocalDate dueDate) {
        setCar(car);
        setCustomer(customer);
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.rentedPrice = car.getDailyPrice();
    }

    public Car getCar() {
        return car;
    }

    /**
     * Sets the car for this rental and updates bidirectional relationships.
     * If replacing an existing car, removes this rental from the old car's list.
     * Adds this rental to the new car's list if not null.
     * @param car The car to associate with this rental.
     */
    public void setCar(Car car) {
        if (this.car == car) {
            return;
        }
        Car oldCar = this.car;
        this.car = car;
        if (oldCar != null) {
            oldCar.removeRental(this);
        }
        if (car != null) {
            car.addRental(this);
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer for this rental and updates bidirectional relationships.
     * If replacing an existing customer, removes this rental from the old customer's list.
     * Adds this rental to the new customer's list if not null.
     * @param customer The customer to associate with this rental.
     */
    public void setCustomer(Customer customer) {
        if (this.customer == customer) {
            return;
        }
        Customer oldCustomer = this.customer;
        this.customer = customer;
        if (oldCustomer != null) {
            oldCustomer.removeRental(this);
        }
        if (customer != null) {
            customer.addRental(this);
        }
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

    public double getRentedPrice() {
        return rentedPrice;
    }

    public void setRentedPrice(double rentedPrice) {
        this.rentedPrice = rentedPrice;
    }

    /**
     * Checks if the rental is overdue.
     * A rental is overdue if it hasn't been returned (backDate is null) and the current date is past the due date.
     * @return true if overdue, false otherwise.
     */
    public boolean isOverdue() {
        return backDate == null && LocalDate.now().isAfter(dueDate);
    }

    /**
     * Calculates the revenue generated from this rental.
     * Revenue is calculated as rentedPrice multiplied by the number of days rented.
     * If the car hasn't been returned, revenue is 0.
     * @return Revenue for this rental.
     */
    public double getRevenue() {
        if (backDate == null) {
            return 0.0;
        }
        long days = ChronoUnit.DAYS.between(startDate, backDate);
        return days * rentedPrice;
    }
}

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

public Store() {
    }
    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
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

    /**
     * Removes a rental and updates bidirectional relationships.
     * Sets the car and customer references in the rental to null, which triggers removal from their lists.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        rentals.remove(rental);
        rental.setCar(null);
        rental.setCustomer(null);
    }

    /**
     * Identifies available cars in the store.
     * Available cars are those not currently rented (no active rental). The list is sorted by daily price in ascending order.
     * @return A sorted list of available cars. Returns an empty list if none are available.
     */
    public List<Car> identifyAvailableCars() {
        return cars.stream()
                .filter(Car::isAvailable)
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    /**
     * Calculates total revenue from all completed rentals.
     * Revenue for each rental is computed based on the rented price and rental duration.
     * @return Total revenue. Returns 0.0 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(Rental::getRevenue)
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * A rental is overdue if not returned and the current date is past the due date.
     * @return List of distinct customers with overdue rentals. Returns an empty list if none.
     */
    public List<Customer> listCustomersWithOverdueRentals() {
        return rentals.stream()
                .filter(Rental::isOverdue)
                .map(Rental::getCustomer)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Computes the average daily price of all cars in the store.
     * @return Average daily price. Returns 0.0 if there are no cars.
     */
    public double calculateAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double sum = cars.stream().mapToDouble(Car::getDailyPrice).sum();
        return sum / cars.size();
    }

    /**
     * Counts the number of rentals per customer.
     * @return Map where keys are customers and values are their rental counts. Returns an empty map if no rentals.
     */
    public Map<Customer, Long> countCarsRentedPerCustomer() {
        return rentals.stream()
                .collect(Collectors.groupingBy(Rental::getCustomer, Collectors.counting()));
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:41:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
