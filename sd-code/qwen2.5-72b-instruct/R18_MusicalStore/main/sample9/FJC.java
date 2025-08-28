import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

 class MusicalStore {

    static class Customer {
        private String name;
        private String address;
        private List<Rental> rentals = new ArrayList<>();

public MusicalStore() {
        }
        public Customer(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public List<Rental> getRentals() {
            return rentals;
        }

        public void addRental(Rental rental) {
            rentals.add(rental);
        }

        public void removeRental(Rental rental) {
            rentals.remove(rental);
        }
    }

    static class Tape {
        private int id;
        private String title;
        private double rentalPrice;
        private boolean available;
        private List<Customer> requests = new ArrayList<>();

        public Tape(int id, String title, double rentalPrice) {
            this.id = id;
            this.title = title;
            this.rentalPrice = rentalPrice;
            this.available = true;
        }

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public double getRentalPrice() {
            return rentalPrice;
        }

        public void setRentalPrice(double rentalPrice) {
            this.rentalPrice = rentalPrice;
        }

        public boolean isAvailable() {
            return available;
        }

        public void markAsRented() {
            this.available = false;
        }

        public void markAsAvailable() {
            this.available = true;
        }

        public List<Customer> getRequests() {
            return requests;
        }

        public void addRequest(Customer customer) {
            requests.add(customer);
        }

        public void removeRequest(Customer customer) {
            requests.remove(customer);
        }
    }

    static class Rental {
        private Customer customer;
        private Tape tape;
        private LocalDate dueDate;
        private boolean returned;

        public Rental(Customer customer, Tape tape, LocalDate dueDate) {
            this.customer = customer;
            this.tape = tape;
            this.dueDate = dueDate;
            this.returned = false;
        }

        public Customer getCustomer() {
            return customer;
        }

        public Tape getTape() {
            return tape;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public boolean isReturned() {
            return returned;
        }

        public void markAsReturned() {
            this.returned = true;
        }
    }

    static class StoreAssistant {
        private List<Tape> tapes = new ArrayList<>();
        private List<Rental> rentals = new ArrayList<>();

        public boolean checkAvailability(Tape tape) {
            return tape.isAvailable();
        }

        public Tape searchTape(String title) {
            return tapes.stream()
                    .filter(tape -> tape.getTitle().equals(title))
                    .findFirst()
                    .orElse(null);
        }

        public void recordRental(Customer customer, Tape tape, LocalDate dueDate) {
            if (checkAvailability(tape)) {
                Rental rental = new Rental(customer, tape, dueDate);
                rentals.add(rental);
                customer.addRental(rental);
                tape.markAsRented();
            }
        }

        public void updateRentalList(Rental rental) {
            rentals.add(rental);
        }

        public boolean checkReturnStatus(Tape tape) {
            return rentals.stream()
                    .filter(rental -> rental.getTape().equals(tape))
                    .anyMatch(rental -> !rental.isReturned());
        }
    }

    static class StoreManagement {
        private List<Tape> tapes = new ArrayList<>();

        public void submitPriceChange(Tape tape, double newPrice) {
            tape.setRentalPrice(newPrice);
        }

        public void submitNewTape(Tape tape) {
            tapes.add(tape);
        }
    }

    static class StoreAdministration {
        private List<Rental> rentals = new ArrayList<>();

        /**
         * Calculate total revenue from all rentals for a store.
         * @return Total revenue rounded to 2 decimal places. Returns 0.00 if there are no rentals.
         */
        public double calculateTotalRevenue() {
            if (rentals.isEmpty()) {
                return 0.00;
            }
            double totalRevenue = rentals.stream()
                    .filter(rental -> rental.isReturned())
                    .mapToDouble(rental -> rental.getTape().getRentalPrice())
                    .sum();
            return Math.round(totalRevenue * 100.0) / 100.0;
        }

        /**
         * Find customers with overdue tapes and create an overdue notification for each overdue rental.
         * @return A list of overdue notifications. Returns null if no overdue rentals exist.
         */
        public List<String> findOverdueRentals() {
            List<String> overdueNotifications = rentals.stream()
                    .filter(rental -> !rental.isReturned() && rental.getDueDate().isBefore(LocalDate.now()))
                    .map(rental -> "Overdue notice for " + rental.getCustomer().getName() + " for tape " + rental.getTape().getTitle())
                    .collect(Collectors.toList());
            return overdueNotifications.isEmpty() ? null : overdueNotifications;
        }

        /**
         * Determine the number of available tapes.
         * @return The number of available tapes. Returns 0 if no tapes are available.
         */
        public int determineAvailableTapes(StoreAssistant assistant) {
            return (int) assistant.getTapes().stream()
                    .filter(Tape::isAvailable)
                    .count();
        }

        /**
         * Calculate the average rental price for a store.
         * @return The average rental price. Returns 0.0 if no rentals exist.
         */
        public double calculateAverageRentalPrice() {
            if (rentals.isEmpty()) {
                return 0.0;
            }
            double totalRevenue = rentals.stream()
                    .mapToDouble(rental -> rental.getTape().getRentalPrice())
                    .sum();
            return Math.round((totalRevenue / rentals.size()) * 100.0) / 100.0;
        }

        /**
         * Find tapes requested by most customers.
         * @return A list of tapes with the highest number of customer requests. Returns an empty list if no requests exist.
         */
        public List<Tape> findMostRequestedTapes(StoreAssistant assistant) {
            return assistant.getTapes().stream()
                    .collect(Collectors.groupingBy(Tape::getId, Collectors.counting()))
                    .entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(entry -> assistant.getTapes().stream()
                            .filter(tape -> tape.getId() == entry.getKey())
                            .collect(Collectors.toList()))
                    .orElse(new ArrayList<>());
        }
    }

    static class MainOffice {
        private List<Rental> rentals = new ArrayList<>();

        /**
         * Send overdue notices for unreturned tapes.
         * @return A list of overdue notifications. Returns null if no overdue rentals exist.
         */
        public List<String> sendOverdueNotices() {
            List<String> overdueNotifications = rentals.stream()
                    .filter(rental -> !rental.isReturned() && rental.getDueDate().isBefore(LocalDate.now()))
                    .map(rental -> "Overdue notice for " + rental.getCustomer().getName() + " for tape " + rental.getTape().getTitle())
                    .collect(Collectors.toList());
            return overdueNotifications.isEmpty() ? null : overdueNotifications;
        }
    }
}alDate.now()))
                    .map(rental -> "Overdue notice for " + rental.getCustomer().getName() + " for tape " + rental.getTape().getTitle())
                    .collect(Collectors.toList());
            return overdueNotifications.isEmpty() ? null : overdueNotifications;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R18_MusicalStore_sample9\src\FJC.java:221: 错误: 找不到符号
            return (int) assistant.getTapes().stream()
                                  ^
  符号:   方法 getTapes()
  位置: 类型为StoreAssistant的变量 assistant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R18_MusicalStore_sample9\src\FJC.java:245: 错误: 找不到符号
            return assistant.getTapes().stream()
                            ^
  符号:   方法 getTapes()
  位置: 类型为StoreAssistant的变量 assistant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R18_MusicalStore_sample9\src\FJC.java:248: 错误: 程序包Map不存在
                    .max(Map.Entry.comparingByValue())
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R18_MusicalStore_sample9\src\FJC.java:249: 错误: 找不到符号
                    .map(entry -> assistant.getTapes().stream()
                                           ^
  符号:   方法 getTapes()
  位置: 类型为StoreAssistant的变量 assistant
4 个错误
=== END COMPILE LOG ===*/
