import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Represents a video tape.
 */
class Tape {
    private String id;
    private String title;
    private String dueDate;

    /**
     * Constructor to create a new tape.
     * @param id The unique identifier of the tape.
     * @param title The title of the video.
     * @param dueDate The due date for the tape.
     */
public Tape() {
    }
    public Tape(String id, String title, String dueDate) {
        this.id = id;
        this.title = title;
        this.dueDate = dueDate;
    }

    // Getters and Setters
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

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Calculates the overdue fee for the tape.
     * @param currentDate The current date in "yyyy-MM-dd" format.
     * @return The overdue fee rounded to two decimal places.
     */
    public BigDecimal calculateOverdueFee(String currentDate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date dueDate = dateFormat.parse(this.dueDate);
            Date currentDateObj = dateFormat.parse(currentDate);
            if (dueDate.after(currentDateObj)) {
                return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
            } else {
                long overdueDays = (currentDateObj.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
                return BigDecimal.valueOf(overdueDays * 0.5).setScale(2, RoundingMode.HALF_UP);
            }
        } catch (ParseException e) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
    }
}

/**
 * Represents a customer rental transaction.
 */
class Rental {
    private List<Tape> tapes;
    private Date rentDate;

    /**
     * Constructor to create a new rental.
     */
    public Rental() {
        this.tapes = new ArrayList<>();
    }

    // Getters and Setters
    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public Date getRentDate() {
        return rentDate;
    }

    public void setRentDate(Date rentDate) {
        this.rentDate = rentDate;
    }

    /**
     * Calculates the total price of the rental transaction.
     * @param currentDate The current date in "yyyy-MM-dd" format.
     * @return The total price rounded to two decimal places.
     */
    public BigDecimal calculateTotalPrice(String currentDate) {
        BigDecimal totalPrice = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        for (Tape tape : tapes) {
            totalPrice = totalPrice.add(tape.calculateOverdueFee(currentDate));
            totalPrice = totalPrice.add(BigDecimal.ONE); // Base rental fee of $1 per day
        }
        return totalPrice;
    }
}

/**
 * Represents a customer.
 */
class Customer {
    private String accountNumber;
    private List<Rental> rentals;
    private int rentalCount;

    /**
     * Constructor to create a new customer.
     * @param accountNumber The customer's account number.
     */
public Customer() {
        this.rentals = new ArrayList<>();
        this.rentalCount = 0;
    }
    public Customer(String accountNumber) {
        this.accountNumber = accountNumber;
        this.rentals = new ArrayList<>();
        this.rentalCount = 0;
    }

    // Getters and Setters
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public int getRentalCount() {
        return rentalCount;
    }

    public void setRentalCount(int rentalCount) {
        this.rentalCount = rentalCount;
    }

    /**
     * Checks if the customer can rent a tape.
     * @return true if the customer can rent a tape, false otherwise.
     */
    public boolean canRent() {
        return rentalCount < 20 && hasNoPastDueAmount();
    }

    /**
     * Checks if the customer has any past due amount.
     * @return true if the customer has no past due amount, false otherwise.
     */
    public boolean hasNoPastDueAmount() {
        for (Rental rental : rentals) {
            if (!rental.getTapes().isEmpty()) {
                for (Tape tape : rental.getTapes()) {
                    if (!tape.getDueDate().equals("")) {
                        BigDecimal overdueFee = tape.calculateOverdueFee(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
                        if (overdueFee.compareTo(BigDecimal.ZERO) > 0) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    /**
     * Adds a tape to the customer's rental.
     * @param tape The tape to add.
     * @return true if the tape is added successfully, false otherwise.
     */
    public boolean addTape(Tape tape) {
        if (canRent()) {
            Rental rental = new Rental();
            rental.setRentDate(new Date());
            rental.getTapes().add(tape);
            rentals.add(rental);
            rentalCount++;
            return true;
        }
        return false;
    }
}

/**
 * Represents the video inventory.
 */
class Inventory {
    private Map<String, Tape> tapes;

    /**
     * Constructor to create a new inventory.
     */
    public Inventory() {
        this.tapes = new HashMap<>();
    }

    // Getters and Setters
    public Map<String, Tape> getTapes() {
        return tapes;
    }

    public void setTapes(Map<String, Tape> tapes) {
        this.tapes = tapes;
    }

    /**
     * Checks if a tape is available for rental.
     * @param tapeId The tape ID to check.
     * @param currentDate The current date in "yyyy-MM-dd" format.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isTapeAvailable(String tapeId, String currentDate) {
        Tape tape = tapes.get(tapeId);
        if (tape != null) {
            for (Rental rental : rentals) {
                if (rental.getTapes().contains(tape) && rental.getRentDate() == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Adds a new tape to the inventory.
     * @param tape The tape to add.
     */
    public void addTape(Tape tape) {
        tapes.put(tape.getId(), tape);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:34:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R15_VideoRental_sample6\src\FJC.java:240: 错误: 找不到符号
            for (Rental rental : rentals) {
                                 ^
  符号:   变量 rentals
  位置: 类 Inventory
1 个错误
=== END COMPILE LOG ===*/
