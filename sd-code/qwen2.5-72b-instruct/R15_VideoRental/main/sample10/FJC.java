import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class VideoRentalSystem {

    static class Customer {
        private String id;
        private String name;
        private List<RentalTransaction> rentals;

public VideoRentalSystem() {
        }
        public Customer(String id, String name) {
            this.id = id;
            this.name = name;
            this.rentals = new ArrayList<>();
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

        public List<RentalTransaction> getRentals() {
            return rentals;
        }

        public void setRentals(List<RentalTransaction> rentals) {
            this.rentals = rentals;
        }

        /**
         * Adds a rental transaction to the customer's list of rentals.
         * @param rental The rental transaction to add.
         */
        public void addRental(RentalTransaction rental) {
            this.rentals.add(rental);
            rental.setCustomer(this);
        }

        /**
         * Removes a rental transaction from the customer's list of rentals.
         * @param rental The rental transaction to remove.
         */
        public void removeRental(RentalTransaction rental) {
            this.rentals.remove(rental);
            rental.setCustomer(null);
        }

        /**
         * Lists unreturned tapes for the customer.
         * @return A list of unreturned tape IDs.
         */
        public List<String> getUnreturnedTapes() {
            List<String> unreturnedTapes = new ArrayList<>();
            for (RentalTransaction rental : rentals) {
                for (VideoTape tape : rental.getTapes()) {
                    if (tape.getReturnDate() == null) {
                        unreturnedTapes.add(tape.getId());
                    }
                }
            }
            return unreturnedTapes;
        }

        /**
         * Calculates the total price for the customer's rental transactions.
         * @return The total price rounded to two decimal places.
         */
        public BigDecimal calculateTotalPrice() {
            BigDecimal totalPrice = BigDecimal.ZERO;
            for (RentalTransaction rental : rentals) {
                totalPrice = totalPrice.add(rental.calculateTotalPrice());
            }
            return totalPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
        }

        /**
         * Adds a video tape rental to the customer's account.
         * @param tape The video tape to rent.
         * @param rentalDays The number of rental days.
         * @param dueDate The due date for the rental.
         * @return True if the rental is processed, otherwise false.
         */
        public boolean addRental(VideoTape tape, int rentalDays, LocalDate dueDate) {
            if (rentals.size() >= 20) {
                return false;
            }
            for (RentalTransaction rental : rentals) {
                if (rental.calculatePastDueAmount(LocalDate.now()).compareTo(BigDecimal.ZERO) > 0) {
                    return false;
                }
            }
            if (!tape.checkAvailability(LocalDate.now())) {
                return false;
            }
            RentalTransaction rental = new RentalTransaction(this, tape, rentalDays, dueDate);
            addRental(rental);
            return true;
        }
    }

    static class VideoTape {
        private String id;
        private String title;
        private LocalDate returnDate;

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

        public LocalDate getReturnDate() {
            return returnDate;
        }

        public void setReturnDate(LocalDate returnDate) {
            this.returnDate = returnDate;
        }

        /**
         * Checks if the tape is available for rental on the given date.
         * @param currentDate The current date.
         * @return True if the tape is available, otherwise false.
         */
        public boolean checkAvailability(LocalDate currentDate) {
            return returnDate != null && returnDate.isBefore(currentDate);
        }
    }

    static class RentalTransaction {
        private Customer customer;
        private VideoTape tape;
        private int rentalDays;
        private LocalDate dueDate;
        private LocalDate returnDate;

        public RentalTransaction(Customer customer, VideoTape tape, int rentalDays, LocalDate dueDate) {
            this.customer = customer;
            this.tape = tape;
            this.rentalDays = rentalDays;
            this.dueDate = dueDate;
        }

        public Customer getCustomer() {
            return customer;
        }

        public void setCustomer(Customer customer) {
            this.customer = customer;
        }

        public VideoTape getTape() {
            return tape;
        }

        public void setTape(VideoTape tape) {
            this.tape = tape;
        }

        public int getRentalDays() {
            return rentalDays;
        }

        public void setRentalDays(int rentalDays) {
            this.rentalDays = rentalDays;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public LocalDate getReturnDate() {
            return returnDate;
        }

        public void setReturnDate(LocalDate returnDate) {
            this.returnDate = returnDate;
            tape.setReturnDate(returnDate);
        }

        /**
         * Calculates the past-due amount for the rental.
         * @param currentDate The current date.
         * @return The past-due amount rounded to two decimal places.
         */
        public BigDecimal calculatePastDueAmount(LocalDate currentDate) {
            if (returnDate == null) {
                returnDate = currentDate;
            }
            if (returnDate.isBefore(dueDate)) {
                return BigDecimal.ZERO;
            }
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
            BigDecimal overdueFee = BigDecimal.valueOf(overdueDays * 0.5);
            return overdueFee.setScale(2, BigDecimal.ROUND_HALF_UP);
        }

        /**
         * Calculates the total price for the rental.
         * @return The total price rounded to two decimal places.
         */
        public BigDecimal calculateTotalPrice() {
            BigDecimal baseRentalFee = BigDecimal.valueOf(rentalDays * 1.0);
            BigDecimal pastDueAmount = calculatePastDueAmount(LocalDate.now());
            return baseRentalFee.add(pastDueAmount).setScale(2, BigDecimal.ROUND_HALF_UP);
        }

        /**
         * Marks the tape as returned with the given return date.
         * @param returnDate The return date.
         */
        public void markReturned(LocalDate returnDate) {
            this.returnDate = returnDate;
            tape.setReturnDate(returnDate);
        }
    }
} void markReturned(LocalDate returnDate) {
            this.returnDate = returnDate;
            tape.setReturnDate(returnDate);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:44:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample10\src\FJC.java:68: 错误: 找不到符号
                for (VideoTape tape : rental.getTapes()) {
                                            ^
  符号:   方法 getTapes()
  位置: 类型为RentalTransaction的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample10\src\FJC.java:225: 错误: 程序包ChronoUnit不存在
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
                                         ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R15_VideoRental_sample10\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
2 个错误
=== END COMPILE LOG ===*/
