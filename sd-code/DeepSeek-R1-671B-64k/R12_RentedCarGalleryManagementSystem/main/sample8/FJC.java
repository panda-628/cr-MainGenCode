import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private List<Rental> rentalHistory = new ArrayList<>();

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

    public List<Rental> getRentalHistory() {
        return new ArrayList<>(rentalHistory);
    }

    public void addRental(Rental rental) {
        if (!rentalHistory.contains(rental)) {
            rentalHistory.add(rental);
        }
    }

    public boolean isAvailable() {
        return rentalHistory.stream().noneMatch(r -> r.getBackDate() == null);
    }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentalHistory = new ArrayList<>();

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

    public List<Rental> getRentalHistory() {
        return new ArrayList<>(rentalHistory);
    }

    public void addRental(Rental rental) {
        if (!rentalHistory.contains(rental)) {
            rentalHistory.add(rental);
        }
    }
}

 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate backDate;
    private String leasingTerms;
    private double rentedDailyPrice;

public Rental() {
    }
    public Rental(Car car, Customer customer, LocalDate startDate, LocalDate dueDate, String leasingTerms) {
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.leasingTerms = leasingTerms;
        this.rentedDailyPrice = car.getDailyPrice();
        car.addRental(this);
        customer.addRental(this);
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

    public double getRentedDailyPrice() {
        return rentedDailyPrice;
    }

    public void setRentedDailyPrice(double rentedDailyPrice) {
        this.rentedDailyPrice = rentedDailyPrice;
    }
}

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

public Store() {
    }
    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public void addCar(Car car) {
        if (!cars.contains(car)) {
            cars.add(car);
        }
    }

    public void removeCar(Car car) {
        cars.remove(car);
    }

    public List<Customer> getCustomers() {
        return new ArrayList<>(customers);
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public void addCustomer(Customer customer) {
        if (!customers.contains(customer)) {
            customers.add(customer);
        }
    }

    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    public List<Rental> getRentals() {
        return new ArrayList<>(rentals);
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public void addRental(Rental rental) {
        if (!rentals.contains(rental)) {
            rentals.add(rental);
        }
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    /**
     * Identifies available cars in the store. A car is available if it is not currently rented.
     * The returned list is sorted by daily price in ascending order.
     * 
     * @return A list of available cars sorted by daily price. Returns an empty list if no cars are available.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = cars.stream()
            .filter(Car::isAvailable)
            .sorted(Comparator.comparingDouble(Car::getDailyPrice))
            .collect(Collectors.toList());
        return availableCars;
    }

    /**
     * Calculates the total revenue generated by all completed rentals in the store.
     * Revenue for a completed rental is calculated as: (rental period in days) * (daily price at rental time).
     * The rental period includes both the start and end dates.
     * 
     * @return Total revenue from all completed rentals. Returns 0.0 if no rentals have been completed.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            if (rental.getBackDate() != null) {
                long days = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getBackDate()) + 1;
                total += days * rental.getRentedDailyPrice();
            }
        }
        return total;
    }

    /**
     * Lists customers with overdue rentals. A rental is overdue if it has not been returned (backDate is null)
     * and the current date is after the due date.
     * 
     * @return A list of customers with overdue rentals. Returns an empty list if no overdue rentals exist.
     */
    public List<Customer> listOverdueCustomers() {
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
     * Calculates the average daily price of all cars in the store.
     * 
     * @return The average daily price. Returns 0.0 if there are no cars in the store.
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
     * 
     * @return A map where each key is a customer and the value is the number of rentals for that customer.
     *         Returns an empty map if no rentals exist.
     */
    public Map<Customer, Integer> countRentalsPerCustomer() {
        Map<Customer, Integer> rentalCountMap = new HashMap<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            rentalCountMap.put(customer, rentalCountMap.getOrDefault(customer, 0) + 1);
        }
        return rentalCountMap;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:45:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
