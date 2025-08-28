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
        return plate.equals(car.plate);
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
        if (this.backDate == null && backDate != null) {
            customer.setRentedCarPlate(null);
        } else if (this.backDate != null && backDate == null) {
            customer.setRentedCarPlate(car != null ? car.getPlate() : null);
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
        if (backDate == null) {
            if (this.car != null) {
                customer.setRentedCarPlate(car != null ? car.getPlate() : null);
            } else if (car != null) {
                customer.setRentedCarPlate(car.getPlate());
            }
        }
        this.car = car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (backDate == null) {
            if (this.customer != null) {
                this.customer.setRentedCarPlate(null);
            }
            if (car != null) {
                customer.setRentedCarPlate(car.getPlate());
            }
        }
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

    public void sendNoticeTo(Customer customer) {
        // Logic to send notice would be implemented here
    }
}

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
     * Identify available cars in the store.
     * A car is available if it is not currently rented.
     * @return A list of available cars sorted by daily price.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = cars.stream()
                .filter(car -> rentals.stream()
                        .noneMatch(rental -> rental.getCar().equals(car) && rental.getBackDate() == null))
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
        return availableCars;
    }

    /**
     * Calculate the total revenue generated by all rentals in the store.
     * @return Total revenue as a double.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(Rental::getTotalPrice)
                .sum();
    }

    /**
     * List customers with overdue rentals.
     * A rental is overdue if the back date is null and the current date is past the due date.
     * @param currentDate The current date to check against due dates.
     * @return A list of customers with overdue rentals, or an empty list if none.
     */
    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        return rentals.stream()
                .filter(rental -> rental.getBackDate() == null && currentDate.after(rental.getDueDate()))
                .map(Rental::getCustomer)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Determine the average daily price of cars in the store.
     * @return The average daily price, or 0.0 if no cars are present.
     */
    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) return 0.0;
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Count the number of cars rented per customer.
     * @return A map where keys are customers and values are their rental counts.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        return rentals.stream()
                .collect(Collectors.groupingBy(Rental::getCustomer, Collectors.summingInt(r -> 1)));
    }

    public void addRental(Rental rental) {
        if (rental.getBackDate() == null) {
            Customer customer = rental.getCustomer();
            Car car = rental.getCar();
            if (car != null && customer != null) {
                customer.setRentedCarPlate(car.getPlate());
            }
        }
        rentals.add(rental);
    }

    public void addCar(Car car) {
        cars.add(car);
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:53:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
