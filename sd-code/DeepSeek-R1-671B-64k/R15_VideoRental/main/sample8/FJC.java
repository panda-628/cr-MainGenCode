import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

 class Customer {
    private String id;
    private String name;
    private List<RentalTransaction> rentals = new ArrayList<>();

public Customer() {
    }
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addRental(RentalTransaction rental) {
        rentals.add(rental);
        rental.setCustomer(this);
    }

    public int getNumberOfOutstandingTapes() {
        int count = 0;
        for (RentalTransaction rental : rentals) {
            for (RentalItem item : rental.getRentalItems()) {
                if (item.getReturnDate() == null) {
                    count++;
                }
            }
        }
        return count;
    }

    public double calculateTotalOverdueFees(String currentDate) {
        double total = 0.0;
        for (RentalTransaction rental : rentals) {
            for (RentalItem item : rental.getRentalItems()) {
                if (!item.isFeePaid()) {
                    total += item.calculateOverdueFee(currentDate);
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public List<String> getUnreturnedTapes() {
        List<String> unreturned = new ArrayList<>();
        for (RentalTransaction rental : rentals) {
            for (RentalItem item : rental.getRentalItems()) {
                if (item.getReturnDate() == null) {
                    unreturned.add(item.getTape().getBarCodeId());
                }
            }
        }
        return unreturned;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<RentalTransaction> getRentals() { return rentals; }
    public void setRentals(List<RentalTransaction> rentals) { this.rentals = rentals; }
}

 class VideoTape {
    private String barCodeId;
    private String title;

public VideoTape() {
    }
    public VideoTape(String barCodeId, String title) {
        this.barCodeId = barCodeId;
        this.title = title;
    }

    // Getters and Setters
    public String getBarCodeId() { return barCodeId; }
    public void setBarCodeId(String barCodeId) { this.barCodeId = barCodeId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}

 class RentalItem {
    private VideoTape tape;
    private String dueDate;
    private String returnDate;
    private boolean feePaid;
    private RentalTransaction rentalTransaction;

public RentalItem() {
        this.feePaid = false;
    }
    public RentalItem(VideoTape tape, String dueDate) {
        this.tape = tape;
        this.dueDate = dueDate;
        this.feePaid = false;
    }

    /**
     * Calculate overdue fee for the rental item.
     * If return date is set, use it; else use currentDate.
     * Fee = max(0, days overdue) × $0.5. Rounded to two decimals.
     *
     * @param currentDate Date in "yyyy-MM-dd" format for fee calculation
     * @return Overdue fee amount
     */
    public double calculateOverdueFee(String currentDate) {
        String dateToUse = (returnDate != null) ? returnDate : currentDate;
        long daysOverdue = calculateDaysOverdue(dateToUse);
        double fee = (daysOverdue > 0) ? daysOverdue * 0.5 : 0.0;
        return Math.round(fee * 100.0) / 100.0;
    }

    private long calculateDaysOverdue(String dateToUse) {
        LocalDate due = LocalDate.parse(dueDate, DateTimeFormatter.ISO_LOCAL_DATE);
        LocalDate end = LocalDate.parse(dateToUse, DateTimeFormatter.ISO_LOCAL_DATE);
        return (end.isAfter(due)) ? ChronoUnit.DAYS.between(due, end) : 0;
    }

    // Getters and Setters
    public VideoTape getTape() { return tape; }
    public void setTape(VideoTape tape) { this.tape = tape; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }
    public boolean isFeePaid() { return feePaid; }
    public void setFeePaid(boolean feePaid) { this.feePaid = feePaid; }
    public RentalTransaction getRentalTransaction() { return rentalTransaction; }
    public void setRentalTransaction(RentalTransaction rentalTransaction) { 
        this.rentalTransaction = rentalTransaction; 
    }
}

 class RentalTransaction {
    private String id;
    private Customer customer;
    private String rentalDate;
    private int rentalDays;
    private List<RentalItem> rentalItems = new ArrayList<>();

public RentalTransaction() {
    }
    public RentalTransaction(String id, String rentalDate, int rentalDays) {
        this.id = id;
        this.rentalDate = rentalDate;
        this.rentalDays = rentalDays;
    }

    public void addRentalItem(RentalItem item) {
        rentalItems.add(item);
        item.setRentalTransaction(this);
    }

    /**
     * Calculate total price for this rental transaction.
     * Base fee = (number of tapes × rentalDays × $1).
     * Total = base fee + customer's total overdue fees.
     *
     * @param currentDate Date in "yyyy-MM-dd" format for fee calculation
     * @return Total price rounded to two decimals
     */
    public double calculateTotalPrice(String currentDate) {
        double baseFee = rentalItems.size() * rentalDays * 1.0;
        double overdueFees = customer.calculateTotalOverdueFees(currentDate);
        double total = baseFee + overdueFees;
        return Math.round(total * 100.0) / 100.0;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public String getRentalDate() { return rentalDate; }
    public void setRentalDate(String rentalDate) { this.rentalDate = rentalDate; }
    public int getRentalDays() { return rentalDays; }
    public void setRentalDays(int rentalDays) { this.rentalDays = rentalDays; }
    public List<RentalItem> getRentalItems() { return rentalItems; }
    public void setRentalItems(List<RentalItem> rentalItems) { this.rentalItems = rentalItems; }
}

import java.util.ArrayList;
import java.util.List;

 class VideoRentalSystem {
    private List<Customer> customers = new ArrayList<>();
    private List<VideoTape> inventory = new ArrayList<>();
    private List<RentalTransaction> rentals = new ArrayList<>();

    /**
     * Check if a tape is available for rent on a given date.
     * Tape is unavailable if it has an active rental (returnDate=null).
     *
     * @param tape VideoTape to check
     * @param currentDate Date in "yyyy-MM-dd" format
     * @return true if tape is available, false otherwise
     */
public VideoRentalSystem() {
    }
    public boolean isTapeAvailable(VideoTape tape, String currentDate) {
        return rentals.stream()
            .flatMap(rental -> rental.getRentalItems().stream())
            .noneMatch(item -> 
                item.getTape().equals(tape) && 
                item.getReturnDate() == null
            );
    }

    /**
     * Rent tapes to a customer after validating constraints:
     * 1. Customer has <20 outstanding tapes after rental.
     * 2. Customer has no overdue fees.
     * 3. All tapes are available.
     *
     * @param customer Customer renting tapes
     * @param tapes List of VideoTapes to rent
     * @param rentalDays Number of days for rental
     * @param currentDate Date in "yyyy-MM-dd" format
     * @return true if rental succeeds, false otherwise
     */
    public boolean rentTapes(Customer customer, List<VideoTape> tapes, int rentalDays, String currentDate) {
        int currentOutstanding = customer.getNumberOfOutstandingTapes();
        if (currentOutstanding + tapes.size() > 20) {
            return false;
        }

        if (customer.calculateTotalOverdueFees(currentDate) > 0) {
            return false;
        }

        for (VideoTape tape : tapes) {
            if (!isTapeAvailable(tape, currentDate)) {
                return false;
            }
        }

        RentalTransaction rental = new RentalTransaction(
            "TXN-" + System.currentTimeMillis(),
            currentDate,
            rentalDays
        );
        for (VideoTape tape : tapes) {
            String dueDate = calculateDueDate(currentDate, rentalDays);
            rental.addRentalItem(new RentalItem(tape, dueDate));
        }
        customer.addRental(rental);
        rentals.add(rental);
        return true;
    }

    private String calculateDueDate(String startDate, int days) {
        LocalDate date = LocalDate.parse(startDate, DateTimeFormatter.ISO_LOCAL_DATE);
        return date.plusDays(days).format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    // Getters and Setters
    public List<Customer> getCustomers() { return customers; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }
    public List<VideoTape> getInventory() { return inventory; }
    public void setInventory(List<VideoTape> inventory) { this.inventory = inventory; }
    public List<RentalTransaction> getRentals() { return rentals; }
    public void setRentals(List<RentalTransaction> rentals) { this.rentals = rentals; }
}
/*=== COMPILE LOG ===
2025-07-01 18:53:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R15_VideoRental_sample8\src\FJC.java:179: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R15_VideoRental_sample8\src\FJC.java:180: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
2 个错误
=== END COMPILE LOG ===*/
