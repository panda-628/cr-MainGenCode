import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

 class VideoRentalSystem {

    static class Customer {
        private String id;
        private String name;
        private List<RentalTransaction> activeRentals;

public VideoRentalSystem() {
        }
        public Customer(String id, String name) {
            this.id = id;
            this.name = name;
            this.activeRentals = new ArrayList<>();
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<RentalTransaction> getActiveRentals() {
            return activeRentals;
        }

        public void setActiveRentals(List<RentalTransaction> activeRentals) {
            this.activeRentals = activeRentals;
        }

        /**
         * Adds a rental to the customer's list of active rentals.
         * @param rental The rental transaction to add.
         */
        public void addRental(RentalTransaction rental) {
            activeRentals.add(rental);
        }

        /**
         * Removes a rental from the customer's list of active rentals.
         * @param rental The rental transaction to remove.
         */
        public void removeRental(RentalTransaction rental) {
            activeRentals.remove(rental);
        }

        /**
         * Calculates the total price for all active rentals.
         * @return The total price rounded to two decimal places.
         */
        public BigDecimal calculateTotalPrice(LocalDate currentDate) {
            BigDecimal totalPrice = BigDecimal.ZERO;
            for (RentalTransaction rental : activeRentals) {
                totalPrice = totalPrice.add(rental.calculateTotalPrice(currentDate));
            }
            return totalPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
        }

        /**
         * Lists all unreturned tapes for the customer.
         * @return A list of unreturned tape IDs.
         */
        public List<String> listUnreturnedTapes() {
            List<String> unreturnedTapes = new ArrayList<>();
            for (RentalTransaction rental : activeRentals) {
                for (VideoTape tape : rental.getTapes()) {
                    if (tape.getReturnDate() == null) {
                        unreturnedTapes.add(tape.getId());
                    }
                }
            }
            return unreturnedTapes;
        }
    }

    static class VideoTape {
        private String id;
        private String title;
        private RentalTransaction currentRental;

        public VideoTape(String id, String title) {
            this.id = id;
            this.title = title;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public RentalTransaction getCurrentRental() {
            return currentRental;
        }

        public void setCurrentRental(RentalTransaction currentRental) {
            this.currentRental = currentRental;
        }

        /**
         * Checks if the tape is available for rental.
         * @param currentDate The current date.
         * @return True if the tape is available, otherwise false.
         */
        public boolean checkAvailability(LocalDate currentDate) {
            if (currentRental == null) {
                return true;
            }
            return currentRental.getReturnDate(this) != null;
        }
    }

    static class RentalTransaction {
        private Customer customer;
        private List<VideoTape> tapes;
        private LocalDate rentalDate;
        private LocalDate dueDate;

        public RentalTransaction(Customer customer, LocalDate rentalDate, LocalDate dueDate) {
            this.customer = customer;
            this.rentalDate = rentalDate;
            this.dueDate = dueDate;
            this.tapes = new ArrayList<>();
        }

        public Customer getCustomer() {
            return customer;
        }

        public void setCustomer(Customer customer) {
            this.customer = customer;
        }

        public List<VideoTape> getTapes() {
            return tapes;
        }

        public void setTapes(List<VideoTape> tapes) {
            this.tapes = tapes;
        }

        public LocalDate getRentalDate() {
            return rentalDate;
        }

        public void setRentalDate(LocalDate rentalDate) {
            this.rentalDate = rentalDate;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        /**
         * Adds a tape to the rental transaction.
         * @param tape The tape to add.
         * @param rentalDate The rental date.
         * @param dueDate The due date.
         */
        public void addTape(VideoTape tape, LocalDate rentalDate, LocalDate dueDate) {
            tape.setCurrentRental(this);
            tapes.add(tape);
        }

        /**
         * Marks a tape as returned in the rental transaction.
         * @param tape The tape to mark as returned.
         * @param returnDate The return date.
         */
        public void markReturned(VideoTape tape, LocalDate returnDate) {
            tape.setCurrentRental(null);
            for (VideoTape t : tapes) {
                if (t.equals(tape)) {
                    t.setReturnDate(returnDate);
                    break;
                }
            }
        }

        /**
         * Gets the return date of a tape in this rental transaction.
         * @param tape The tape to check.
         * @return The return date or null if not returned.
         */
        public LocalDate getReturnDate(VideoTape tape) {
            for (VideoTape t : tapes) {
                if (t.equals(tape)) {
                    return t.getReturnDate();
                }
            }
            return null;
        }

        /**
         * Calculates the past-due amount for a rental.
         * @param currentDate The current date.
         * @return The past-due amount rounded to two decimal places.
         */
        public BigDecimal calculatePastDueAmount(LocalDate currentDate) {
            BigDecimal pastDueAmount = BigDecimal.ZERO;
            for (VideoTape tape : tapes) {
                LocalDate returnDate = getReturnDate(tape);
                if (returnDate == null) {
                    returnDate = currentDate;
                }
                if (returnDate.isAfter(dueDate)) {
                    long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                    pastDueAmount = pastDueAmount.add(BigDecimal.valueOf(overdueDays * 0.5));
                }
            }
            return pastDueAmount.setScale(2, BigDecimal.ROUND_HALF_UP);
        }

        /**
         * Calculates the base rental fee for the transaction.
         * @return The base rental fee rounded to two decimal places.
         */
        public BigDecimal calculateBaseRentalFee() {
            long rentalDays = ChronoUnit.DAYS.between(rentalDate, dueDate);
            return BigDecimal.valueOf(rentalDays).setScale(2, BigDecimal.ROUND_HALF_UP);
        }

        /**
         * Calculates the total price for the rental transaction.
         * @param currentDate The current date.
         * @return The total price rounded to two decimal places.
         */
        public BigDecimal calculateTotalPrice(LocalDate currentDate) {
            BigDecimal baseRentalFee = calculateBaseRentalFee();
            BigDecimal pastDueAmount = calculatePastDueAmount(currentDate);
            return baseRentalFee.add(pastDueAmount).setScale(2, BigDecimal.ROUND_HALF_UP);
        }
    }

    public static void main(String[] args) {
        // Example usage
        Customer customer = new Customer("C001", "John Doe");
        VideoTape tape1 = new VideoTape("V001", "Movie 1");
        VideoTape tape2 = new VideoTape("V002", "Movie 2");

        LocalDate rentalDate = LocalDate.of(2023, 10, 1);
        LocalDate dueDate = LocalDate.of(2023, 10, 7);
        RentalTransaction rental = new RentalTransaction(customer, rentalDate, dueDate);
        rental.addTape(tape1, rentalDate, dueDate);
        rental.addTape(tape2, rentalDate, dueDate);

        customer.addRental(rental);

        LocalDate currentDate = LocalDate.of(2023, 10, 10);
        System.out.println("Total Price: " + customer.calculateTotalPrice(currentDate));
        System.out.println("Unreturned Tapes: " + customer.listUnreturnedTapes());
    }
}f(2023, 10, 10);
        System.out.println("Total Price: " + customer.calculateTotalPrice(currentDate));
        System.out.println("Unreturned Tapes: " + customer.listUnreturnedTapes());
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample3\src\FJC.java:80: 错误: 找不到符号
                    if (tape.getReturnDate() == null) {
                            ^
  符号:   方法 getReturnDate()
  位置: 类型为VideoTape的变量 tape
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample3\src\FJC.java:201: 错误: 找不到符号
                    t.setReturnDate(returnDate);
                     ^
  符号:   方法 setReturnDate(LocalDate)
  位置: 类型为VideoTape的变量 t
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample3\src\FJC.java:215: 错误: 找不到符号
                    return t.getReturnDate();
                            ^
  符号:   方法 getReturnDate()
  位置: 类型为VideoTape的变量 t
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample3\src\FJC.java:234: 错误: 程序包ChronoUnit不存在
                    long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample3\src\FJC.java:246: 错误: 程序包ChronoUnit不存在
            long rentalDays = ChronoUnit.DAYS.between(rentalDate, dueDate);
                                        ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample3\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
5 个错误
=== END COMPILE LOG ===*/
