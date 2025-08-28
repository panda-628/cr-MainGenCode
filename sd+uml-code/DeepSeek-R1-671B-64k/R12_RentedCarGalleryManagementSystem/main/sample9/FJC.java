import java.util.*;

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;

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

 class Customer {
    private String name;
    private String surname;
    private String address;
    private String rentedCarPlate;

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

    public String getRentedCarPlate() {
        return rentedCarPlate;
    }

    public void setRentedCarPlate(String rentedCarPlate) {
        this.rentedCarPlate = rentedCarPlate;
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

 class Rental {
    private Date rentalDate;
    private Date dueDate;
    private Date backDate;
    private double totalPrice;
    private String leasingTerms;
    private Car car;
    private Customer customer;

    public Date getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Date getBackDate() {
        return backDate;
    }

    public void setBackDate(Date backDate) {
        this.backDate = backDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getLeasingTerms() {
        return leasingTerms;
    }

    public void setLeasingTerms(String leasingTerms) {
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
}

 class OverdueNotice {
    private Customer customer;

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Sends an overdue notice to the associated customer.
     * @return A confirmation message indicating the notice was sent.
     */
    public String sendNoticeTo() {
        return "Overdue notice sent to " + customer.getName() + " " + customer.getSurname() + " at " + customer.getAddress();
    }
}

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotice> notices = new ArrayList<>();

    /**
     * Identifies available cars in the store, sorted by their daily price.
     * A car is available if it is not currently rented (i.e., no active rental with a null back date).
     * @return A list of available cars sorted by daily price in ascending order. Returns an empty list if no cars are available.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            boolean isRented = rentals.stream()
                    .anyMatch(rental -> rental.getCar().equals(car) && rental.getBackDate() == null);
            if (!isRented) {
                availableCars.add(car);
            }
        }
        availableCars.sort(Comparator.comparingDouble(Car::getDailyPrice));
        return availableCars;
    }

    /**
     * Calculates the total revenue generated from all rentals.
     * @return The sum of total prices for all rentals.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(Rental::getTotalPrice)
                .sum();
    }

    /**
     * Finds customers with overdue rentals based on the current date.
     * A rental is overdue if the back date is null and the current date is after the due date.
     * @param currentDate The date to check for overdue rentals.
     * @return A list of customers with overdue rentals. Returns an empty list if none exist.
     */
    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getBackDate() == null && currentDate.after(rental.getDueDate())) {
                Customer customer = rental.getCustomer();
                if (!overdueCustomers.contains(customer)) {
                    overdueCustomers.add(customer);
                }
            }
        }
        return overdueCustomers;
    }

    /**
     * Determines the average daily price of all cars in the store.
     * @return The average daily price. Returns 0.0 if there are no cars.
     */
    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double sum = cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .sum();
        return sum / cars.size();
    }

    /**
     * Counts the number of cars rented per customer.
     * @return A map where keys are customers and values are the number of rentals. Returns an empty map if no rentals exist.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> countMap = new HashMap<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            countMap.put(customer, countMap.getOrDefault(customer, 0) + 1);
        }
        return countMap;
    }

    /**
     * Submits a new rental for a customer and car, ensuring the car is available.
     * @param customer The customer renting the car.
     * @param car The car to be rented.
     * @param rentalDate The start date of the rental.
     * @param dueDate The due date for returning the car.
     * @param leasingTerms The terms of the lease.
     * @return A message indicating success or failure.
     */
    public String submitRental(Customer customer, Car car, Date rentalDate, Date dueDate, String leasingTerms) {
        boolean isAvailable = !rentals.stream()
                .anyMatch(r -> r.getCar().equals(car) && r.getBackDate() == null);
        if (!isAvailable) {
            return "Car " + car.getPlate() + " is already rented.";
        }
        Rental rental = new Rental();
        rental.setCar(car);
        rental.setCustomer(customer);
        rental.setRentalDate(rentalDate);
        rental.setDueDate(dueDate);
        rental.setLeasingTerms(leasingTerms);
        rental.setBackDate(null);
        rentals.add(rental);
        customer.setRentedCarPlate(car.getPlate());
        return "Rental submitted successfully for car " + car.getPlate();
    }

    /**
     * Marks a rental as returned by setting the back date and clears the customer's rented car plate.
     * @param car The car being returned.
     * @param backDate The return date.
     * @return A message indicating success or failure.
     */
    public String returnCar(Car car, Date backDate) {
        for (Rental rental : rentals) {
            if (rental.getCar().equals(car) && rental.getBackDate() == null) {
                rental.setBackDate(backDate);
                Customer customer = rental.getCustomer();
                customer.setRentedCarPlate(null);
                return "Car " + car.getPlate() + " returned successfully.";
            }
        }
        return "No active rental found for car " + car.getPlate() + ".";
    }

    // Getters and setters for collections to allow testing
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

    public List<OverdueNotice> getNotices() {
        return notices;
    }

    public void setNotices(List<OverdueNotice> notices) {
        this.notices = notices;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:53:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
