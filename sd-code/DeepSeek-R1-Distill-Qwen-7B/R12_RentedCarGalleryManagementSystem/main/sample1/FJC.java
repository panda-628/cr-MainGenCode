package com.example.store management;

import java.util.*;

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean rented;
    private Customer customer;

public Car() {
        this.rented = false;
        this.customer = null;
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.rented = false;
        this.customer = null;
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

    public boolean isRented() {
        return rented;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Car> rentedCars;
    private Date dueDate;

public Customer() {
        this.rentedCars = new ArrayList<>();
    }
    public Customer(String name, String surname, String address, Date dueDate) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentedCars = new ArrayList<>();
        this.dueDate = dueDate;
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

    public List<Car> getRentedCars() {
        return rentedCars;
    }

    public void setRentedCars(List<Car> rentedCars) {
        this.rentedCars = rentedCars;
    }

    public boolean isRented(Car car) {
        return car.getRented();
    }

    public void markCarOverdue(Car car) {
        car.setRented(true);
        if (car.getCustomer().dueDate != null) {
            checkDueDate(car, car.getCustomer().dueDate);
        }
    }

    private void checkDueDate(Car car, Date dueDate) {
        if (car.getRented()) {
            if (car.getCustomer().dueDate == null) {
                car.setRented(false);
            } else {
                if (isPastDue(car, dueDate)) {
                    car.setRented(false);
                }
            }
        }
    }

    private boolean isPastDue(Car car, Date dueDate) {
        if (car.getRented()) {
            if (dueDate == null) {
                return false;
            }
            if (car.getRented()) {
                if (dueDate instanceof Date) {
                    Date today = new Date();
                    if (today.isBefore(dueDate)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }
}

 class Transaction {
    private Car car;
    private Customer customer;
    private Date startDate;
    private Date endDate;
    private double dailyPrice;

public Transaction() {
    }
    public Transaction(Car car, Customer customer, Date startDate, Date endDate, double dailyPrice) {
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.endDate = endDate;
        this.dailyPrice = dailyPrice;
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

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public void markCarAsRented() {
        car.setRented(true);
        if (car.getCustomer() != null) {
            if (car.getCustomer().dueDate != null) {
                checkDueDate(car.getCustomer(), car.getCustomer().dueDate);
            }
        }
    }

    public void markCarAsOverdue() {
        car.setRented(false);
    }
}

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();

    public Store() {
        this.cars = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (!car.isRented()) {
                availableCars.add(car);
            }
        }
        Collections.sort(availableCars, new CarComparator());
        return availableCars;
    }

    public double calculateTotalRevenue() {
        double total = 0;
        for (Transaction transaction : transactions) {
            if (transaction.getCar() != null) {
                total += transaction.getCar().getDailyPrice();
            }
        }
        return total;
    }

    public List<Customer> listOverdueCustomers() {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Customer customer : customers) {
            for (Transaction transaction : customer.getRentedCars()) {
                if (transaction.isPastDue()) {
                    overdueCustomers.add(customer);
                    break;
                }
            }
        }
        return overdueCustomers;
    }

    public double determineAveragePrice() {
        double total = 0;
        int count = 0;
        for (Car car : cars) {
            total += car.getDailyPrice();
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return total / count;
    }

    public Map<Customer, Integer> countRentedCarsPerCustomer() {
        Map<Customer, Integer> countMap = new HashMap<>();
        for (Customer customer : customers) {
            int count = customer.getRentedCars().size();
            countMap.put(customer, count);
        }
        return countMap;
    }

    private static class CarComparator implements Comparator<Car> {
        @Override
        public int compare(Car c1, Car c2) {
            return Double.compare(c1.getDailyPrice(), c2.getDailyPrice());
        }
    }
}

 class Example {
public Example() {
    }
    public static void main(String[] args) {
        // Example usage
        Store store = new Store();
        
        // Add cars
        Car car1 = new Car("ABC123", "Model X", 30.0);
        store.addCar(car1);
        
        // Add customers
        Customer customer1 = new Customer("John", "Doe", "123 Main St", new Date(2023, 12, 15));
        store.addCustomer(customer1);
        
        // Add transactions
        Transaction transaction1 = new Transaction(car1, customer1, new Date(2023, 12, 10), new Date(2023, 12, 20), 30.0);
        store.addTransaction(transaction1);
        
        // Identify available cars
        List<Car> available = store.identifyAvailableCars();
        System.out.println("Available cars: " + available);
        
        // Calculate total revenue
        double revenue = store.calculateTotalRevenue();
        System.out.println("Total revenue: " + revenue);
        
        // List overdue customers
        List<Customer> overdue = store.listOverdueCustomers();
        System.out.println("Overdue customers: " + overdue);
        
        // Determine average price
        double avgPrice = store.determineAveragePrice();
        System.out.println("Average price: " + avgPrice);
        
        // Count rented cars
        Map<Customer, Integer> count = store.countRentedCarsPerCustomer();
        System.out.println("Rented cars per customer: " + count);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample1\src\FJC.java:1: 错误: 需要';'
package com.example.store management;
                         ^
1 个错误
=== END COMPILE LOG ===*/
