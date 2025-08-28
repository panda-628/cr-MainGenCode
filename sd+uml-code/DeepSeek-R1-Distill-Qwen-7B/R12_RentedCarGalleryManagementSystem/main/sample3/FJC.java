package com.example.store management;

import java.util.*;

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotice> notices = new ArrayList<>();

    public Car[] getCars() {
        return cars.toArray(new Car[0]);
    }

    public int getCarCount() {
        return cars.size();
    }

    public int getRentedCarCount() {
        Map<Customer, Integer> count = countCarsRentedPerCustomer();
        return count == null ? 0 : count.values().stream().max().orElse(0);
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void removeCar(Car car) {
        cars.remove(car);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    public void addNotice(OverdueNotice notice) {
        notices.add(notice);
    }

    public void removeNotice(OverdueNotice notice) {
        notices.remove(notice);
    }

    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.getRentedCarPlate() == null) {
                availableCars.add(car);
            }
        }
        Collections.sort(availableCars, (a, b) -> {
            return Double.compare(a.getDailyPrice(), b.getDailyPrice());
        });
        return availableCars;
    }

    public double calculateTotalRevenue() {
        double total = 0.0;
        for (int i = 0; i < rentals.size(); i++) {
            total += rentals.get(i).getTotalPrice();
        }
        return total;
    }

    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Customer customer : getCustomers()) {
            if (customer.getRentedCarPlate() != null) {
                Rental rental = getRentalForCustomer(customer);
                if (rental != null) {
                    if (isOverdue(rental, currentDate)) {
                        overdueCustomers.add(customer);
                    }
                }
            }
        }
        return overdueCustomers;
    }

    public double determineAverageDailyPrice() {
        double sum = 0.0;
        int count = 0;
        for (Car car : cars) {
            sum += car.getDailyPrice();
            count++;
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> count = new HashMap<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            if (count.containsKey(customer)) {
                count.put(customer, count.get(customer) + 1);
            } else {
                count.put(customer, 1);
            }
        }
        return count;
    }

    private boolean isOverdue(Rental rental, Date currentDate) {
        Date backDate = rental.getBackDate();
        if (backDate == null) {
            return currentDate > rental.getDueDate();
        }
        return currentDate > backDate;
    }

    public void addCustomer(Customer customer) {
        Customer existingCustomer = getCustomerByEmail(customer.getEmail());
        if (existingCustomer == null) {
            existingCustomer = new Customer(customer.getName(), customer.surname(), customer.getAddress(), customer.getRentedCarPlate());
            getCustomers().add(existingCustomer);
        }
        setCustomerByEmail(customer.getEmail(), existingCustomer.getEmail());
    }

    private Customer getCustomerByEmail(String email) {
        for (Customer customer : customers) {
            if (customer.getEmail() == email) {
                return customer;
            }
        }
        return null;
    }

    public void setCustomerByEmail(String email) {
        String[] parts = email.split("@");
        if (parts.length != 2) {
            return;
        }
        String username = parts[0];
        String domain = parts[1];
        if (domain.equals("example.com")) {
            String[] nameParts = username.split(".");
            if (nameParts.length == 2 && nameParts[0].equals("test") && nameParts[1].equals("user")) {
                String newEmail = username + "!" + parts[1];
                for (Customer customer : customers) {
                    if (customer.getEmail().equals(email)) {
                        customer.setEmail(newEmail);
                        return;
                    }
                }
            }
        }
    }

    public void addRentedCar(Car car, Customer customer) {
        Rental rental = new Rental(new Date(), new Date(), new Date(), 0.0, "24H", car, customer);
        addRental(rental);
    }

    public void removeRentedCar(Car car, Customer customer) {
        Rental rental = getRentalByCarAndCustomer(car, customer);
        if (rental != null) {
            removeRental(rental);
        }
    }

    private Rental getRentalByCarAndCustomer(Car car, Customer customer) {
        for (Rental rental : rentals) {
            if (rental.getCar().equals(car) && rental.getCustomer().equals(customer)) {
                return rental;
            }
        }
        return null;
    }
}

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
}

 class Rental {
    private Date rentalDate;
    private Date dueDate;
    private Date backDate;
    private double totalPrice;
    private String leasingTerms;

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
}

 class OverdueNotice {
    private Customer customer;

    public void sendNoticeTo(Customer customer) {
        this.customer = customer;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:06:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:1: 错误: 需要';'
package com.example.store management;
                         ^
1 个错误
=== END COMPILE LOG ===*/
