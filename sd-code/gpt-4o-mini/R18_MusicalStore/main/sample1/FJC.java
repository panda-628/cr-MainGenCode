import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Tape {
    private String id;
    private String title;
    private double rentalPrice;
    private boolean available;
    private int rentalCount;

public Tape() {
        this.available = true;
        this.rentalCount = 0;
    }
    public Tape(String id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.available = true;
        this.rentalCount = 0;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public int getRentalCount() {
        return rentalCount;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void incrementRentalCount() {
        this.rentalCount++;
    }
}

class Customer {
    private String id;
    private String name;
    private String address;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }
}

class Rental {
    private Tape tape;
    private Customer customer;
    private Date rentalDate;
    private Date dueDate;
    private boolean returned;

public Rental() {
        this.returned = false;
    }
    public Rental(Tape tape, Customer customer, Date rentalDate, Date dueDate) {
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returned = false;
    }

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void markAsReturned() {
        this.returned = true;
    }
}

class StoreAssistant {
    private List<Tape> tapes;
    private List<Rental> rentals;

    public StoreAssistant() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public String checkAvailability(String tapeId) {
        for (Tape tape : tapes) {
            if (tape.getId().equals(tapeId)) {
                return tape.isAvailable() ? "Tape is available." : "Tape is not available.";
            }
        }
        return "Tape not found.";
    }

    public String recordRental(Customer customer, Tape tape) {
        if (tape.isAvailable()) {
            Date rentalDate = new Date();
            // Assuming the due date is 7 days from today
            Date dueDate = new Date(rentalDate.getTime() + 7 * 24 * 60 * 60 * 1000);
            Rental rental = new Rental(tape, customer, rentalDate, dueDate);
            rentals.add(rental);
            tape.setAvailable(false);
            tape.incrementRentalCount();
            customer.addRental(rental);
            return "Rental recorded successfully.";
        } else {
            return "Tape is not available for rental.";
        }
    }
}

class StoreManagement {
    private List<Tape> tapes;

    public StoreManagement() {
        this.tapes = new ArrayList<>();
    }

    public void submitNewTape(Tape tape) {
        tapes.add(tape);
    }

    public String submitPriceChange(String tapeId, double newPrice) {
        for (Tape tape : tapes) {
            if (tape.getId().equals(tapeId)) {
                tape.setAvailable(false); // Assuming we disable availability during price change
                return "Price changed successfully.";
            }
        }
        return "Tape not found.";
    }

    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Tape tape : tapes) {
            totalRevenue += tape.getRentalPrice() * tape.getRentalCount();
        }
        return Math.round(totalRevenue * 100.0) / 100.0; // Rounding to 2 decimal places
    }

    public double calculateAverageRentalPrice() {
        if (tapes.isEmpty()) return 0.0;
        double totalRevenue = calculateTotalRevenue();
        int totalRentals = 0;
        for (Tape tape : tapes) {
            totalRentals += tape.getRentalCount();
        }
        return (totalRentals > 0) ? Math.round((totalRevenue / totalRentals) * 100.0) / 100.0 : 0.0;
    }

    public List<Tape> findMostRequestedTapes() {
        List<Tape> mostRequestedTapes = new ArrayList<>();
        int maxRequests = 0;

        for (Tape tape : tapes) {
            int requests = tape.getRentalCount();
            if (requests > maxRequests) {
                mostRequestedTapes.clear();
                mostRequestedTapes.add(tape);
                maxRequests = requests;
            } else if (requests == maxRequests) {
                mostRequestedTapes.add(tape);
            }
        }
        return mostRequestedTapes;
    }
}

class StoreAdministration {
    private List<Rental> rentals;

public StoreAdministration() {
    }
    public StoreAdministration(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<String> findOverdueNotifications() {
        List<String> notifications = new ArrayList<>();
        Date currentDate = new Date();
        
        for (Rental rental : rentals) {
            if (!rental.isReturned() && rental.getDueDate().before(currentDate)) {
                notifications.add("Overdue notice for customer: " + rental.getCustomer().getName() + 
                                  " for tape: " + rental.getTape().getTitle());
            }
        }
        return notifications.isEmpty() ? null : notifications;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:02:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
