import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private int customerId;
    private String name;
    private List<Rental> rentals = new ArrayList<>();

public Customer() {
    }
    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public void addRental(Rental rental) {
        if (rental != null && !rentals.contains(rental)) {
            rentals.add(rental);
            rental.setCustomer(this);
        }
    }

    public void removeRental(Rental rental) {
        if (rental != null && rentals.remove(rental)) {
            rental.setCustomer(null);
        }
    }

    public List<Rental> getActiveRentals() {
        List<Rental> activeRentals = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                activeRentals.add(rental);
            }
        }
        return activeRentals;
    }

    /**
     * Add a video tape rental for this customer.
     * @param tape the tape to rent
     * @param rentalDate the rental date in "yyyy-MM-dd"
     * @param rentalDays the number of days to rent
     * @return true if the rental is successfully added; false if constraints fail
     */
    public boolean addRental(Tape tape, String rentalDate, int rentalDays) {
        List<Rental> activeRentals = getActiveRentals();
        if (activeRentals.size() >= 20) {
            return false;
        }

        double overdueFees = 0.0;
        for (Rental rental : activeRentals) {
            overdueFees += rental.calculateOverdueFee(rentalDate);
        }
        if (overdueFees > 0.0) {
            return false;
        }

        if (!tape.isAvailable()) {
            return false;
        }

        Rental rental = new Rental(rentalDate, rentalDays, tape, this);
        return true;
    }

    /**
     * Calculate the total price for a new rental transaction.
     * @param newRentals list of new rentals to add
     * @param transactionDate the date of the transaction in "yyyy-MM-dd"
     * @return total price rounded to two decimal places
     */
    public double calculateTotalPriceForNewRentals(List<Rental> newRentals, String transactionDate) {
        double baseFee = 0.0;
        for (Rental rental : newRentals) {
            baseFee += rental.getRentalDays() * 1.0;
        }

        double overdueFees = 0.0;
        for (Rental rental : getActiveRentals()) {
            overdueFees += rental.calculateOverdueFee(transactionDate);
        }

        return Math.round((baseFee + overdueFees) * 100.0) / 100.0;
    }

    /**
     * List unreturned tapes for this customer.
     * @return list of barcode IDs of unreturned tapes
     */
    public List<String> getUnreturnedTapes() {
        List<String> barcodes = new ArrayList<>();
        for (Rental rental : getActiveRentals()) {
            Tape tape = rental.getTape();
            if (tape != null) {
                barcodes.add(tape.getBarCode());
            }
        }
        return barcodes;
    }
}

 class Tape {
    private String barCode;
    private String title;
    private Rental activeRental;

public Tape() {
    }
    public Tape(String barCode, String title) {
        this.barCode = barCode;
        this.title = title;
    }

    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Rental getActiveRental() {
        return activeRental;
    }

    public void setActiveRental(Rental activeRental) {
        if (this.activeRental != activeRental) {
            this.activeRental = activeRental;
        }
    }

    /**
     * Check if this tape is available for rent.
     * @return true if available, false otherwise
     */
    public boolean isAvailable() {
        return activeRental == null;
    }
}

 class Rental {
    private String rentalDate;
    private int rentalDays;
    private String dueDate;
    private String returnDate;
    private Customer customer;
    private Tape tape;

public Rental() {
    }
    public Rental(String rentalDate, int rentalDays, Tape tape, Customer customer) {
        this.rentalDate = rentalDate;
        this.rentalDays = rentalDays;
        this.dueDate = LocalDate.parse(rentalDate).plusDays(rentalDays).toString();
        setTape(tape);
        setCustomer(customer);
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(String rentalDate) {
        this.rentalDate = rentalDate;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (this.customer == customer) {
            return;
        }
        Customer oldCustomer = this.customer;
        this.customer = customer;
        if (oldCustomer != null) {
            oldCustomer.removeRental(this);
        }
        if (customer != null) {
            customer.addRental(this);
        }
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        if (this.tape == tape) {
            return;
        }
        Tape oldTape = this.tape;
        this.tape = tape;
        if (oldTape != null) {
            oldTape.setActiveRental(null);
        }
        if (tape != null) {
            tape.setActiveRental(this);
        }
    }

    /**
     * Calculate the past-due amount for this rental.
     * @param currentDate the current date in "yyyy-MM-dd" (used if tape not returned)
     * @return overdue fee rounded to two decimal places
     */
    public double calculateOverdueFee(String currentDate) {
        LocalDate due = LocalDate.parse(dueDate);
        LocalDate returnOrCurrent = getReturnDate() != null 
            ? LocalDate.parse(getReturnDate()) 
            : LocalDate.parse(currentDate);

        if (returnOrCurrent.isAfter(due)) {
            long overdueDays = ChronoUnit.DAYS.between(due, returnOrCurrent);
            double fee = overdueDays * 0.5;
            return Math.round(fee * 100.0) / 100.0;
        }
        return 0.0;
    }

    /**
     * Marks the tape as returned.
     * @param returnDate the return date in "yyyy-MM-dd"
     */
    public void returnTape(String returnDate) {
        this.returnDate = returnDate;
        if (tape != null && tape.getActiveRental() == this) {
            tape.setActiveRental(null);
        }
    }
}

 class Inventory {
    private List<Tape> tapes = new ArrayList<>();

public Inventory() {
    }
    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public void addTape(Tape tape) {
        if (tape != null && !tapes.contains(tape)) {
            tapes.add(tape);
        }
    }

    public void removeTape(Tape tape) {
        tapes.remove(tape);
    }

    public Tape findTapeByBarcode(String barCode) {
        for (Tape tape : tapes) {
            if (tape.getBarCode().equals(barCode)) {
                return tape;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:34:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
