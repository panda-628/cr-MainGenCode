import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;

import javax.persistence.*;
import javax.persistence beans.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Mockito;

import static org.junit.jupiter.api.Assertions.*;

 class StoreModel {
    @Target("Store")
    @ inverse(list = "cars")
    @ inverse(list = "rentals")
    @ inverse(list = "notices")
 class Store {
        @Data
        private List<Car> cars;
        @Data
        private List<Rental> rentals;
        @Data
        private List<OverdueNotice> notices;

        @Precondition
        public Store() {
            this.cars = new ArrayList<>();
            this.rentals = new ArrayList<>();
            this.notices = new ArrayList<>();
        }

        @Override
        public List<Car> identifyAvailableCars() {
            List<Car> availableCars = new ArrayList<>();
            for (Car car : cars) {
                if (isCarRented(car)) {
                    continue;
                }
                availableCars.add(car);
            }
            return availableCars;
        }

        @Precondition
        public double calculateTotalRevenue() {
            double totalRevenue = 0.0;
            for (Rental rental : rentals) {
                totalRevenue += rental.getTotalPrice();
            }
            return totalRevenue;
        }

        @Precondition
        public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
            List<Customer> overdueCustomers = new ArrayList<>();
            for (Rental rental : rentals) {
                if (rental.getBackDate() == null) {
                    continue;
                }
                if (isDatePastDue(currentDate, rental.getDueDate())) {
                    overdueCustomers.add(rental.getCustomer());
                }
            }
            return overdueCustomers;
        }

        @Precondition
        public double determineAverageDailyPrice() {
            double totalPrice = 0.0;
            int carCount = cars.size();
            if (carCount == 0) {
                return 0.0;
            }
            for (Car car : cars) {
                totalPrice += car.getDailyPrice();
            }
            return totalPrice / carCount;
        }

        @Precondition
        public Map<Customer, Integer> countCarsRentedPerCustomer() {
            Map<Customer, Integer> countMap = new HashMap<>();
            for (Rental rental : rentals) {
                Customer customer = rental.getCustomer();
                if (countMap.containsKey(customer)) {
                    countMap.put(customer, countMap.get(customer) + 1);
                } else {
                    countMap.put(customer, 1);
                }
            }
            return countMap;
        }

        @Helper
        private boolean isCarRented(Car car) {
            for (Rental rental : rentals) {
                if (car.equals(rental.getCar())) {
                    return true;
                }
            }
            return false;
        }

        @Helper
        private boolean isDatePastDue(Date currentDate, Date dueDate) {
            if (dueDate == null) {
                return false;
            }
            return currentDate.toString() > dueDate.toString();
        }
    }

    @Target("Car")
    @ inverse(field = "car")
 class Car {
        @Data
        private String plate;
        @Data
        private String model;
        @Data
        private double dailyPrice;

        @Precondition
        public Car(String plate, String model, double dailyPrice) {
            this.plate = plate;
            this.model = model;
            this.dailyPrice = dailyPrice;
        }

        @Getter
        public String getPlate() {
            return plate;
        }

        @Setter
        public void setPlate(String plate) {
            this.plate = plate;
        }

        @Getter
        public String getModel() {
            return model;
        }

        @Setter
        public void setModel(String model) {
            this.model = model;
        }

        @Getter
        public double getDailyPrice() {
            return dailyPrice;
        }

        @Setter
        public void setDailyPrice(double dailyPrice) {
            this.dailyPrice = dailyPrice;
        }
    }

    @Target("Customer")
    @ inverse(field = "customer")
 class Customer {
        @Data
        private String name;
        @Data
        private String surname;
        @Data
        private String address;
        @Data
        private String rentedCarPlate;

        @Precondition
        public Customer(String name, String surname, String address, String rentedCarPlate) {
            this.name = name;
            this.surname = surname;
            this.address = address;
            this.rentedCarPlate = rentedCarPlate;
        }

        @Getter
        public String getName() {
            return name;
        }

        @Setter
        public void setName(String name) {
            this.name = name;
        }

        @Getter
        public String getSurname() {
            return surname;
        }

        @Setter
        public void setSurname(String surname) {
            this.surname = surname;
        }

        @Getter
        public String getAddress() {
            return address;
        }

        @Setter
        public void setAddress(String address) {
            this.address = address;
        }

        @Getter
        public String getRentedCarPlate() {
            return rentedCarPlate;
        }

        @Setter
        public void setRentedCarPlate(String rentedCarPlate) {
            this.rentedCarPlate = rentedCarPlate;
        }
    }

    @Target("Rental")
    @ inverse(field = "customer")
    @ inverse(field = "car")
 class Rental {
        @Data
        private Date rentalDate;
        @Data
        private Date dueDate;
        @Data
        private Date backDate;
        @Data
        private double totalPrice;
        @Data
        private String leasingTerms;
        @Data
        private Car car;
        @Data
        private Customer customer;

        @Precondition
        public Rental(Date rentalDate, Date dueDate, Date backDate, double totalPrice, String leasingTerms, Car car, Customer customer) {
            this.rentalDate = rentalDate;
            this.dueDate = dueDate;
            this.backDate = backDate;
            this.totalPrice = totalPrice;
            this.leasingTerms = leasingTerms;
            this.car = car;
            this.customer = customer;
        }

        @Getter
        public Date getRentalDate() {
            return rentalDate;
        }

        @Setter
        public void setRentalDate(Date rentalDate) {
            this.rentalDate = rentalDate;
        }

        @Getter
        public Date getDueDate() {
            return dueDate;
        }

        @Setter
        public void setDueDate(Date dueDate) {
            this.dueDate = dueDate;
        }

        @Getter
        public Date getBackDate() {
            return backDate;
        }

        @Setter
        public void setBackDate(Date backDate) {
            this.backDate = backDate;
        }

        @Getter
        public double getTotalPrice() {
            return totalPrice;
        }

        @Setter
        public void setTotalPrice(double totalPrice) {
            this.totalPrice = totalPrice;
        }

        @Getter
        public String getLeasingTerms() {
            return leasingTerms;
        }

        @Setter
        public void setLeasingTerms(String leasingTerms) {
            this.leasingTerms = leasingTerms;
        }
    }

    @Target("OverdueNotice")
 class OverdueNotice {
        @Data
        private Customer customer;

        @Precondition
        public OverdueNotice(Customer customer) {
            this.customer = customer;
        }

        @Getter
        public Customer getCustomer() {
            return customer;
        }

        @Setter
        public void setCustomer(Customer customer) {
            this.customer = customer;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:06:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:10: 错误: 需要';'
import javax.persistence beans.*;
                        ^
1 个错误
=== END COMPILE LOG ===*/
