import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car with a plate number, model, and daily price.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean isRented;

    /**
     * Constructs a new car.
     * @param plate The plate number of the car.
     * @param model The model of the car.
     * @param dailyPrice The daily rental price of the car.
     */
public Car() {
        this.isRented = false;
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.isRented = false;
    }

    /**
     * Gets the plate number of the car.
     * @return The plate number.
     */
    public String getPlate() {
        return plate;
    }

    /**
     * Gets the model of the car.
     * @return The model.
     */
    public String getModel() {
        return model;
    }

    /**
     * Gets the daily rental price of the car.
     * @return The daily price.
     */
    public double getDailyPrice() {
        return dailyPrice;
    }

    /**
     * Sets the rental status of the car.
     * @param isRented The rental status.
     */
    public void setRented(boolean isRented) {
        this.isRented = isRented;
    }

    /**
     * Checks if the car is available for rent.
     * @return true if the car is available, false otherwise.
     */
    public boolean isAvailable() {
        return !isRented;
    }
}

/**
 * Represents a customer with a name, surname, address, and list of rentals.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentals;

    /**
     * Constructs a new customer.
     * @param name The name of the customer.
     * @param surname The surname of the customer.
     * @param address The address of the customer.
     */
public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentals = new ArrayList<>();
    }

    /**
     * Gets the name of the customer.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the surname of the customer.
     * @return The surname.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Gets the address of the customer.
     * @return The address.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Adds a rental to the customer's list.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Removes a rental from the customer's list.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    /**
     * Gets the list of rentals for the customer.
     * @return The list of rentals.
     */
    public List<Rental> getRentals() {
        return rentals;
    }
}

/**
 * Represents a rental record with a car, customer, and due date.
 */
 class Rental {
    private Car car;
    private Customer customer;
    private Date dueDate;

    /**
     * Constructs a new rental.
     * @param car The car being rented.
     * @param customer The customer renting the car.
     */
public Rental() {
    }
    public Rental(Car car, Customer customer) {
        this.car = car;
        this.customer = customer;
        this.car.setRented(true);
    }

    /**
     * Sets the due date for the rental.
     * @param dueDate The due date.
     */
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Gets the car being rented.
     * @return The car.
     */
    public Car getCar() {
        return car;
    }

    /**
     * Gets the customer renting the car.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Checks if the rental is overdue.
     * @return true if the rental is overdue, false otherwise.
     */
    public boolean isOverdue() {
        if (dueDate == null) return false;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date currentDate = sdf.parse(sdf.format(new Date()));
            return currentDate.after(dueDate);
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format", e);
        }
    }
}

/**
 * Manages the list of cars, rentals, and provides methods to perform the required operations.
 */
 class Store {
    private List<Car> cars;
    private List<Rental> rentals;

    /**
     * Constructs a new store.
     */
    public Store() {
        this.cars = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a car to the store.
     * @param car The car to add.
     */
    public void addCar(Car car) {
        cars.add(car);
    }

    /**
     * Removes a car from the store.
     * @param car The car to remove.
     */
    public void removeCar(Car car) {
        cars.remove(car);
        rentals.removeIf(rental -> rental.getCar().equals(car));
    }

    /**
     * Identifies available cars in the store.
     * @return A list of available cars sorted by daily price.
     */
    public List<Car> identifyAvailableCars() {
        return cars.stream()
                .filter(Car::isAvailable)
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    /**
     * Calculates the total revenue generated by all rentals in the store.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getCar().getDailyPrice() * calculateRentalDuration(rental))
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * @return A list of overdue customers.
     */
    public List<Customer> listOverdueCustomers() {
        return rentals.stream()
                .filter(Rental::isOverdue)
                .map(Rental::getCustomer)
                .collect(Collectors.toList());
    }

    /**
     * Determines the average daily price of cars in the store.
     * @return The average daily price.
     */
    public double getAverageDailyPrice() {
        if (cars.isEmpty()) return 0.0;
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Counts the number of cars rented per customer.
     * @return A map of customers and their respective rental counts.
     */
    public Map<Customer, Integer> getRentalCountPerCustomer() {
        return rentals.stream()
                .collect(Collectors.groupingBy(Rental::getCustomer, Collectors.summingInt(r -> 1)));
    }

    /**
     * Calculates the duration of a rental in days.
     * @param rental The rental.
     * @return The duration in days.
     */
    private int calculateRentalDuration(Rental rental) {
        if (rental.getDueDate() == null) return 0;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date currentDate = sdf.parse(sdf.format(new Date()));
            long diffInMillies = currentDate.getTime() - rental.getDueDate().getTime();
            return (int) (diffInMillies / (1000 * 60 * 60 * 24));
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format", e);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:21:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:290: 错误: 找不到符号
        if (rental.getDueDate() == null) return 0;
                  ^
  符号:   方法 getDueDate()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:294: 错误: 找不到符号
            long diffInMillies = currentDate.getTime() - rental.getDueDate().getTime();
                                                               ^
  符号:   方法 getDueDate()
  位置: 类型为Rental的变量 rental
2 个错误
=== END COMPILE LOG ===*/
