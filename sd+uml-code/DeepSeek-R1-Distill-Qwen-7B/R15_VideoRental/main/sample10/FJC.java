import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String id;
    private List<VideoRental> activeRental;

    public Customer(String id) {
        this.id = id;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<VideoRental> getActiveRental() { return activeRental; }
    public void setActiveRental(List<VideoRental> activeRental) { this.activeRental = activeRental; }

    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (activeRental.size() >= 20) {
            return false;
        }
        VideoRental vr = new VideoRental();
        vr.setTape(tape);
        vr.dueDate = currentDate;
        vr.returnDate = null;
        activeRental.add(vr);
        RentalTransaction transaction = new RentalTransaction(customer, Collections.singletonList(vr));
        return true;
    }

    public List<Tape> getUnreturnedTapes() {
        List<Tape> tapes = new ArrayList<>();
        for (VideoRental vr : activeRental) {
            if (vr.returnDate == null) {
                tapes.add(vr.tape);
            }
        }
        return tapes;
    }

    public double calculateTotalPastDueAmount() {
        double total = 0.0;
        for (VideoRental vr : activeRental) {
            if (vr.returnDate == null) {
                Date today = new Date();
                int days = Math.max(0, ((today.getTime() - vr.dueDate.getTime()) / (24 * 60 * 60 * 1000)));
            } else if (vr.returnDate > vr.dueDate) {
                int days = Math.max(0, ((vr.returnDate.getTime() - vr.dueDate.getTime()) / (24 * 60 * 60 * 1000)));
            } else {
                days = 0;
            }
            total += days * 0.5;
        }
        return Math.round(total * 100.0) / 100.0;
    }
}

 class Tape {
    public String id;
    private String tapeInformation;

    public Tape(String id, String information) {
        this.id = id;
        this.tapeInformation = information;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTapeInformation() { return tapeInformation; }
    public void setTapeInformation(String information) { this.tapeInformation = information; }
}

 class VideoRental {
    public Date dueDate;
    public Date returnDate;
    public double ownedPastDueAmount;
    public Tape tape;

    public VideoRental(String tapeId, String dueDate, String returnDate) {
        this.tape = tapeId;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    public boolean isAvailable(Date currentDate) {
        for (VideoRental vr : activeRental) {
            if (vr.returnDate == null) {
                return false;
            }
        }
        return true;
    }

    public void calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            Date today = new Date();
            int days = Math.max(0, ((today.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000)));
        } else if (returnDate > dueDate) {
            int days = Math.max(0, ((returnDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000)));
        } else {
            days = 0;
        }
        ownedPastDueAmount = days * 0.5;
    }
}

 class RentalTransaction {
    public Customer customer;
    public List<VideoRental> rentals;

    public RentalTransaction(Customer customer, List<VideoRental> rentals) {
        this.customer = customer;
        this.rentals = new ArrayList<>(rentals);
    }

    public double calculateTotalPrice(int rentalDays) {
        double base = rentalDays * 1.0;
        double total = base;
        for (VideoRental vr : rentals) {
            int days = 0;
            if (vr.returnDate == null) {
                days = 0;
            } else if (vr.returnDate > vr.dueDate) {
                days = vr.returnDate - vr.dueDate;
            }
            total += days * 1.0;
            total += vr.getOwnedPastDueAmount();
        }
        return Math.round(total * 100.0) / 100.0;
    }
}