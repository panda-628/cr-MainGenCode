import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Customer {
    private String accountNumber;
    private String idCard;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String accountNumber, String idCard) {
        this.accountNumber = accountNumber;
        this.idCard = idCard;
        this.rentals = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getIdCard() {
        return idCard;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }

    public boolean hasOutstandingFees() {
        for (Rental rental : rentals) {
            if (rental.getOverdueFee() > 0) {
                return true;
            }
        }
        return false;
    }

    public List<String> listUnreturnedTapes() {
        List<String> unreturned = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getVideoTape().getBarcodeId());
            }
        }
        return unreturned;
    }
}

class VideoTape {
    private String barcodeId;
    private boolean isAvailable;

public VideoTape() {
    }
    public VideoTape(String barcodeId, boolean isAvailable) {
        this.barcodeId = barcodeId;
        this.isAvailable = isAvailable;
    }

    public String getBarcodeId() {
        return barcodeId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
}

class Rental {
    private Customer customer;
    private VideoTape videoTape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double overdueFee;

public Rental() {
        this.returnDate = null;
        this.overdueFee = 0.0;
    }
    public Rental(Customer customer, VideoTape videoTape, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.videoTape = videoTape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.overdueFee = 0.0;
    }

    public Customer getCustomer() {
        return customer;
    }

    public VideoTape getVideoTape() {
        return videoTape;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getOverdueFee() {
        return overdueFee;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setOverdueFee(double overdueFee) {
        this.overdueFee = overdueFee;
    }

    /**
     * Calculate the past-due amount for this rental.
     *
     * @param returnDate The date the tape was returned, or null if not yet returned.
     * @return The past-due fee rounded to two decimal places.
     */
    public double calculatePastDueAmount(LocalDate returnDate) {
        LocalDate actualReturn = returnDate != null ? returnDate : LocalDate.now();
        if (actualReturn.isBefore(dueDate) || actualReturn.equals(dueDate)) {
            this.overdueFee = 0.0;
            return 0.0;
        } else {
            long overdueDays = java.time.temporal.ChronoUnit.DAYS.between(dueDate, actualReturn);
            double fee = overdueDays * 0.5;
            this.overdueFee = fee;
            return BigDecimal.valueOf(fee).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
        }
    }
}

class Store {
    private List<Customer> customers;
    private List<VideoTape> videoTapes;

    public Store() {
        this.customers = new ArrayList<>();
        this.videoTapes = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        this.customers.add(customer);
    }

    public void addVideoTape(VideoTape videoTape) {
        this.videoTapes.add(videoTape);
    }

    /**
     * Check if a video tape is available for rental.
     *
     * @param barcodeId The barcode ID of the video tape.
     * @return True if the tape is available; false otherwise.
     */
    public boolean checkTapeAvailability(String barcodeId) {
        for (VideoTape tape : videoTapes) {
            if (tape.getBarcodeId().equals(barcodeId)) {
                return tape.isAvailable();
            }
        }
        return false;
    }

    /**
     * Add a new video tape rental.
     *
     * @param customerAccountNumber The account number of the customer.
     * @param videoTapeBarcodeId   The barcode ID of the video tape.
     * @param dueDate              The due date for the rental.
     * @return True if the rental was successfully processed; false otherwise.
     */
    public boolean addVideoTapeRental(String customerAccountNumber, String videoTapeBarcodeId, LocalDate dueDate) {
        Customer customer = findCustomerByAccountNumber(customerAccountNumber);
        if (customer == null) {
            return false;
        }

        if (customer.getRentals().size() >= 20) {
            return false;
        }

        if (customer.hasOutstandingFees()) {
            return false;
        }

        VideoTape videoTape = findVideoTapeByBarcode(videoTapeBarcodeId);
        if (videoTape == null || !videoTape.isAvailable()) {
            return false;
        }

        // Check if the tape is available in the store
        if (!checkTapeAvailability(videoTapeBarcodeId)) {
            return false;
        }

        LocalDate rentalDate = LocalDate.now();
        Rental rental = new Rental(customer, videoTape, rentalDate, dueDate);
        customer.addRental(rental);
        videoTape.setAvailable(false);
        return true;
    }

    private Customer findCustomerByAccountNumber(String accountNumber) {
        for (Customer customer : customers) {
            if (customer.getAccountNumber().equals(accountNumber)) {
                return customer;
            }
        }
        return null;
    }

    private VideoTape findVideoTapeByBarcode(String barcodeId) {
        for (VideoTape tape : videoTapes) {
            if (tape.getBarcodeId().equals(barcodeId)) {
                return tape;
            }
        }
        return null;
    }

    /**
     * Calculate the total price for a customer's rental transaction.
     *
     * @param customer The customer whose rentals are to be calculated.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(Customer customer) {
        double totalPrice = 0.0;
        for (Rental rental : customer.getRentals()) {
            LocalDate rentalDate = rental.getRentalDate();
            LocalDate returnDate = rental.getReturnDate();
            LocalDate actualReturn = returnDate != null ? returnDate : LocalDate.now();
            long rentalDays = java.time.temporal.ChronoUnit.DAYS.between(rentalDate, actualReturn);
            double baseFee = rentalDays * 1.0;
            double overdueFee = rental.calculatePastDueAmount(actualReturn);
            totalPrice += baseFee + overdueFee;
        }
        return BigDecimal.valueOf(totalPrice).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

    /**
     * List the unreturned tapes for a customer.
     *
     * @param customer The customer whose unreturned tapes are to be listed.
     * @return A list of barcode IDs of unreturned tapes.
     */
    public List<String> listUnreturnedTapes(Customer customer) {
        return customer.listUnreturnedTapes();
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:42:54
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R15_VideoRental_sample9\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
=== END COMPILE LOG ===*/
