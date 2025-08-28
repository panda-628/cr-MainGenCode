import java.util.*;
import java.util.stream.Collectors;

class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotice> notices = new ArrayList<>();

    public List<Car> getCars() { return cars; }
    public void setCars(List<Car> cars) { this.cars = cars; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    public List<OverdueNotice> getNotices() { return notices; }
    public void setNotices(List<OverdueNotice> notices) { this.notices = notices; }

    /**
     * Identifies available cars in the store that are not currently rented and returns them sorted by daily price.
     * A car is considered available if there is no active rental (back date is null) associated with it.
     * @return A list of available cars sorted by their daily price in ascending order. Returns an empty list if no cars are available.
     */
    public List<Car> identifyAvailableCars() {
        return cars.stream()
                .filter(car -> rentals.stream()
                        .noneMatch(rental -> rental.getCar().equals(car) && rental.getBackDate() == null))
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    /**
     * Calculates the total revenue generated from all completed rentals.
     * @return Total revenue as a double. Returns 0.0 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(Rental::getTotalPrice)
                .sum();
    }

    /**
     * Finds customers with overdue rentals based on the current date.
     * A rental is overdue if the back date is null and the current date is after the due date.
     * @param currentDate The current date to check against due dates.
     * @return A list of unique customers with overdue rentals. Returns an empty list if none exist.
     */
    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        return rentals.stream()
                .filter(rental -> rental.getBackDate() == null && currentDate.after(rental.getDueDate()))
                .map(Rental::getCustomer)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Determines the average daily price of all cars in the store.
     * @return The average daily price as a double. Returns 0.0 if there are no cars.
     */
    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Counts the number of cars rented per customer.
     * @return A map where keys are customers and values are the count of their rentals. Returns an empty map if no rentals exist.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        return rentals.stream()
                .collect(Collectors.groupingBy(
                        Rental::getCustomer,
                        Collectors.summingInt(r -> 1)
                ));
    }
}

class Car {
    private String plate;
    private String model;
    private double dailyPrice;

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
    private String rentedCarPlate;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getRentedCarPlate() { return rentedCarPlate; }
    public void setRentedCarPlate(String rentedCarPlate) { this.rentedCarPlate = rentedCarPlate; }
}

class Rental {
    private Date rentalDate;
    private Date dueDate;
    private Date backDate;
    private double totalPrice;
    private String leasingTerms;
    private Car car;
    private Customer customer;

    public Date getRentalDate() { return rentalDate; }
    public void setRentalDate(Date rentalDate) { this.rentalDate = rentalDate; }
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getBackDate() { return backDate; }
    public void setBackDate(Date backDate) { this.backDate = backDate; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public String getLeasingTerms() { return leasingTerms; }
    public void setLeasingTerms(String leasingTerms) { this.leasingTerms = leasingTerms; }
    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}

class OverdueNotice {
    private Customer customer;

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    /**
     * Sends an overdue notice to the associated customer.
     * @return A message indicating the notice has been sent.
     */
    public String sendNotice() {
        return "Overdue notice sent to " + customer.getName() + " " + customer.getSurname() + " at " + customer.getAddress();
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:52:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
