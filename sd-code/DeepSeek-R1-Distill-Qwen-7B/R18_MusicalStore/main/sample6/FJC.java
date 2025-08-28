import java.util.*;

 class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;

    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void removeTape(Tape tape) {
        for (int i = 0; i < tapes.size(); i++) {
            if (tape.equals(tapes.get(i))) {
                tapes.remove(i);
                handleTapeReturn(tape, this);
                break;
            }
        }
    }

    private void handleTapeReturn(Tape tape, Customer customer) {
        tape.setStatus(Returned.class);
    }

    public void addRental(Tape tape, Customer customer) {
        Rental rental = new Rental(tape, customer);
        rental.setDateReturned(new Date());
        this.rentals.add(rental);
    }

    public void removeRental(Tape tape, Customer customer) {
        for (int i = 0; i < rentals.size(); i++) {
            Rental rental = rentals.get(i);
            if (tape.equals(rental.getTape()) && rental.getCustomer().equals(customer)) {
                rental.setDateReturned(null);
                this.rentals.remove(i);
                break;
            }
        }
    }

    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getDailyPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public List<Customer> findOverdueCustomers() {
        List<Customer> overdue = new ArrayList<>();
        for (Rental rental : rentals) {
            Tape tape = rental.getTape();
            if (tape.getStatus() == TapeStatus.RETURNED) {
                continue;
            }
            Date dueDate = tape.getReleaseDate();
            Date returnDate = rental.getDateReturned();
            if (returnDate == null || dueDate.compareTo(returnDate) < 0) {
                overdue.add(rental.getCustomer());
            }
        }
        return overdue;
    }

    public int determineAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (!tape.isReturned()) {
                count++;
            }
        }
        return count;
    }

    public double calculateAveragePrice() {
        if (getRentals().isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Rental rental : getRentals()) {
            sum += rental.getTape().getDailyPrice();
        }
        return sum / getRentals().size();
    }

    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> countMap = new HashMap<>();
        for (Customer customer : customers) {
            for (Tape tape : customer.getBorrowedTapes()) {
                if (countMap.containsKey(tape)) {
                    countMap.put(tape, countMap.get(tape) + 1);
                } else {
                    countMap.put(tape, 1);
                }
            }
        }
        if (countMap.isEmpty()) {
            return new ArrayList<>();
        }
        int maxCount = Integer.MIN_VALUE;
        for (Map.Entry<Tape, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
            }
        }
        List<Tape> result = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() == maxCount) {
                result.add(entry.getKey());
            }
        }
        return result;
    }
}

interface TapeStatus {
    enum {
        RETURNED,
        NOT_RETURNED
    };
}

 class Customer {
    private Set<Tape> borrowedTapes;

    public Customer() {
        this.borrowedTapes = new HashSet<>();
    }

    public void addTape(Tape tape) {
        borrowedTapes.add(tape);
    }

    public void removeTape(Tape tape) {
        borrowedTapes.remove(tape);
        handleTapeReturn(tape, this);
    }

    public void handleTapeReturn(Tape tape) {
        tape.setStatus(Returned.class);
    }

    public Set<Tape> getBorrowedTapes() {
        return new HashSet<>(borrowedTapes);
    }
}

 class Tape {
    private boolean isReturned;
    private Date releaseDate;
    private double dailyPrice;
    private TapeStatus status;

    public Tape() {
        this.releaseDate = null;
        this.dailyPrice = 0.0;
        this.isReturned = false;
        this.status = TapeStatus.NOT_RETURNED;
    }

    public void setStatus(TapeStatus status) {
        this.status = status;
    }

    public boolean isReturned() {
        return isReturned;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }
}

 class Rental {
    private Tape tape;
    private Customer customer;
    private Date dateReturned;

public Rental() {
        this.dateReturned = null;
    }
    public Rental(Tape tape, Customer customer) {
        this.tape = tape;
        this.customer = customer;
        this.dateReturned = null;
    }

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Date getDateReturned() {
        return dateReturned;
    }

    public void setDateReturned(Date dateReturned) {
        this.dateReturned = dateReturned;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:59:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R18_MusicalStore_sample6\src\FJC.java:125: 错误: 需要<标识符>
    enum {
        ^
1 个错误
=== END COMPILE LOG ===*/
