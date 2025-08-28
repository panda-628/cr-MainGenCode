import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.HashMap;

 class Customer {
    private String id;
    private List<VideoRental> videoRentalList;
    private String tapes;

    public Customer(String id, String[] tapes) {
        this.id = id;
        this.tapes = new ArrayList<>(Arrays.asList(tapes));
        this.videoRentalList = new ArrayList<>();
    }

    @SuppressWarnings("unchecked")
    public boolean addVideoTapeRental(Tape tape) {
        if (videoRentalList.size() >= 20) {
            return false;
        }
        if (tape.returnDate != null) {
            return false;
        }
        Date currentDate = new Date();
        VideoRental rental = new VideoRental(tape, dueDate, null, currentDate);
        rental.ownedPastDueAmount = 0.0;
        videoRentalList.add(rental);
        return true;
    }

    public List<Tape> getUnreturnedTapes() {
        List<Tape> tapes = new ArrayList<>();
        for (VideoRental rental : videoRentalList) {
            if (rental.returnDate == null) {
                tapes.add(rental.tape);
            }
        }
        return tapes;
    }

    public double calculateTotalPastDueAmount() {
        double total = 0.0;
        for (VideoRental rental : videoRentalList) {
            if (rental.returnDate == null) {
                total += rental.ownedPastDueAmount;
            }
        }
        return total;
    }

    @Override
    public java.lang.reflect.Method[] getMethods() {
        java.lang.reflect.Method[] methods = new java.lang.reflect.Method[0];
        methods = super.getMethods();
        return methods;
    }
}

 interface VideoRental {
    String id;
    String videoInformation;
    String returnDate;
    double ownedPastDueAmount;
    Date dueDate;
    @SuppressWarnings("unchecked")
    @Override
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            if (dueDate == null) {
                return 0.0;
            }
            long diffMs = currentDate.getTime() - dueDate.getTime();
            if (diffMs > 0) {
                return (diffMs / 1000.0) * 0.5;
            } else {
                return 0.0;
            }
        } else if (returnDate.getTime() > dueDate.getTime()) {
            long diffMs = returnDate.getTime() - dueDate.getTime();
            return (diffMs / 1000.0) * 0.5;
        } else {
            return 0.0;
        }
    }
}

 class VideoRental {
    private final String id;
    private final String videoInformation;
    private final String returnDate;
    private final double ownedPastDueAmount;
    private final Date dueDate;

    public VideoRental(String id, String videoInformation, String returnDate, Date dueDate) {
        this.id = id;
        this.videoInformation = videoInformation;
        this.returnDate = returnDate;
        this.ownedPastDueAmount = calculateOwnedPastDueAmount(dueDate);
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getVideoInformation() {
        return videoInformation;
    }

    @Override
    public String getReturnDate() {
        return returnDate;
    }

    @Override
    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    @Override
    public Date getDueDate() {
        return dueDate;
    }

    @Override
    public boolean isAvailable() {
        return returnDate == null && dueDate != null;
    }

    @Override
    public void setAvailable(boolean available) {
        returnDate = available ? null : new Date();
    }
}

 class RentalTransaction {
    private final Customer customer;
    private final List<VideoRental> videoRentalList;
    private final double totalPrice;
    private final Date currentDate;

    public RentalTransaction(Customer customer, List<VideoRental> videoRentalList, double totalPrice, Date currentDate) {
        this.customer = customer;
        this.videoRentalList = videoRentalList;
        this.totalPrice = totalPrice;
        this.currentDate = currentDate;
    }

    public double calculateTotalPrice(int rentalDays) {
        double basePrice = rentalDays * 1.0;
        double pastDueTotal = 0.0;
        for (VideoRental rental : videoRentalList) {
            if (rental.returnDate == null) {
                pastDueTotal += rental.ownedPastDueAmount;
            }
        }
        double total = basePrice + pastDueTotal;
        return Math.round(total * 100) / 100.0;
    }

    @Override
    public java.lang.reflect.Method[] getMethods() {
        java.lang.reflect.Method[] methods = new java.lang.reflect.Method[0];
        methods = super.getMethods();
        return methods;
    }
}