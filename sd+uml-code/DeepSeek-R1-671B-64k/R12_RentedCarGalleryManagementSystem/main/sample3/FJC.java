import java.util.*;
import java.util.stream.Collectors;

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
        boolean wasActive = this.backDate == null;
        boolean nowActive = backDate == null;
        if (wasActive && !nowActive) {
            customer.setRentedCarPlate(null);
        } else if (!wasActive && nowActive) {
            customer.setRentedCarPlate(car.getPlate());
        }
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

    public void sendNoticeTo(Customer customer) {
        this.customer = customer;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

import java.util.*;

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotice> notices = new ArrayList<>();

    /**
     * Identifies available cars in the store. A car is available if it is not currently rented.
     * The list is sorted by the car's daily price in ascending order.
     *
     * @return A list of available cars sorted by daily price. Returns an empty list if no cars are available.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = cars.stream()
                .filter(car -> rentals.stream()
                        .noneMatch(r -> r.getCar().equals(car) && r.getBackDate() == null))
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
        return availableCars;
    }

    /**
     * Calculates the total revenue generated from all rentals in the store.
     *
     * @return The total revenue as a double. Returns 0.0 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(Rental::getTotalPrice)
                .sum();
    }

    /**
     * Lists customers who have overdue rentals. A rental is overdue if the back date is null
     * and the current date is after the due date.
     *
     * @param currentDate The current date to check against due dates.
     * @return A list of customers with overdue rentals. Returns an empty list if there are none.
     */
    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        return rentals.stream()
                .filter(r -> r.getBackDate() == null && currentDate.after(r.getDueDate()))
                .map(Rental::getCustomer)
                .collect(Collectors.toList());
    }

    /**
     * Determines the average daily price of all cars in the store.
     *
     * @return The average daily price. Returns 0.0 if there are no cars.
     */
    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) return 0.0;
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .getAsDouble();
    }

    /**
     * Counts the number of cars rented per customer.
     *
     * @return A map where keys are customers and values are the count of rentals. Returns an empty map if no rentals exist.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> countMap = new HashMap<>();
        rentals.forEach(r -> countMap.merge(r.getCustomer(), 1, Integer::sum));
        return countMap;
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
        if (rental.getBackDate() == null) {
            rental.getCustomer().setRentedCarPlate(rental.getCar().getPlate());
        }
    }

    public void returnRental(Rental rental, Date backDate) {
        rental.setBackDate(backDate);
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:51:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:101: 错误: 需要 class、interface、enum 或 record
import java.util.Date;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:192: 错误: 需要 class、interface、enum 或 record
import java.util.*;
^
2 个错误
=== END COMPILE LOG ===*/
