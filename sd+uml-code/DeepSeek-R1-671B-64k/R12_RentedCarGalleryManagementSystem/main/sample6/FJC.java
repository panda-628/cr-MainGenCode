import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private List<Rental> rentals = new ArrayList<>();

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
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
    private String rentedCarPlate;
    private List<Rental> rentals = new ArrayList<>();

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

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}

import java.util.Date;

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
        if (backDate != null && customer != null) {
            customer.setRentedCarPlate(null);
        }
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
        if (this.car != null) {
            this.car.getRentals().remove(this);
        }
        this.car = car;
        if (this.car != null) {
            if (!this.car.getRentals().contains(this)) {
                this.car.getRentals().add(this);
            }
        }
        if (customer != null && backDate == null) {
            customer.setRentedCarPlate(car != null ? car.getPlate() : null);
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.getRentals().remove(this);
            if (backDate == null) {
                this.customer.setRentedCarPlate(null);
            }
        }
        this.customer = customer;
        if (this.customer != null) {
            if (!this.customer.getRentals().contains(this)) {
                this.customer.getRentals().add(this);
            }
            if (backDate == null) {
                this.customer.setRentedCarPlate(car != null ? car.getPlate() : null);
            }
        }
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
     * Sends an overdue notice to the specified customer.
     * @param customer The customer to send the notice to.
     * @return A message confirming the notice dispatch.
     */
    public String sendNoticeTo(Customer customer) {
        this.customer = customer;
        return "Overdue notice sent to " + customer.getName() + " " + customer.getSurname();
    }
}

import java.util.*;

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotice> notices = new ArrayList<>();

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

    /**
     * Identifies available cars not currently rented.
     * @return A list of available cars sorted by daily price.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> available = new ArrayList<>();
        for (Car car : cars) {
            boolean isRented = rentals.stream().anyMatch(r -> 
                r.getCar() != null && r.getCar().equals(car) && r.getBackDate() == null);
            if (!isRented) available.add(car);
        }
        available.sort(Comparator.comparingDouble(Car::getDailyPrice));
        return available;
    }

    /**
     * Calculates total revenue from all rentals.
     * @return Total revenue as double.
     */
    public double calculateTotalRevenue() {
        return rentals.stream().mapToDouble(Rental::getTotalPrice).sum();
    }

    /**
     * Finds customers with overdue rentals based on current date.
     * @param currentDate Date to check for overdue.
     * @return List of customers with overdue rentals.
     */
    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        Set<Customer> overdue = new HashSet<>();
        for (Rental r : rentals) {
            if (r.getBackDate() == null && currentDate.after(r.getDueDate())) {
                overdue.add(r.getCustomer());
            }
        }
        return new ArrayList<>(overdue);
    }

    /**
     * Calculates average daily price of all cars.
     * @return Average price or 0.0 if no cars.
     */
    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) return 0.0;
        double sum = cars.stream().mapToDouble(Car::getDailyPrice).sum();
        return sum / cars.size();
    }

    /**
     * Counts number of rentals per customer.
     * @return Map with customers as keys and rental counts as values.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> counts = new HashMap<>();
        for (Rental r : rentals) {
            Customer c = r.getCustomer();
            if (c != null) counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:52:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:97: 错误: 需要 class、interface、enum 或 record
import java.util.Date;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:215: 错误: 需要 class、interface、enum 或 record
import java.util.*;
^
2 个错误
=== END COMPILE LOG ===*/
