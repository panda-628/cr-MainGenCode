import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    public int getId() {
        return id.length();
    }

    public void addVideoTapeRental(Tape tape, Date currentDate) {
        if (this.rentals.size() >= 20) {
            return;
        }

        VideoRental videoRental = new VideoRental(currentDate, null, 0.0, tape);
        if (videoRental.getIsAvailable(currentDate)) {
            this.rentals.add(videoRental);
            return;
        }
        return;
    }

    public List<Tape> getUnreturnedTapes() {
        return this.rentals.stream()
                .filter(vr -> vr.getTape().getIsAvailable(null))
                .map(vr -> vr.getTape())
                .collect(Collectors.toList());
    }

    public double calculateTotalPrice(Date currentDate) {
        double total = 0;
        for (VideoRental vr : this.rentals) {
            total += (vr.getDueDate().isBefore(currentDate) ? (currentDate - vr.getDueDate()).days() : 0);
            total += vr.getOwnedPastDueAmount();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0;
        for (VideoRental vr : this.rentals) {
            if (vr.getReturnDate() == null) {
                long days = (currentDate - vr.getDueDate()).days();
                if (days > 0) {
                    total += days * 0.50;
                }
            } else if (vr.getReturnDate().isBefore(vr.getDueDate())) {
                total += (vr.getReturnDate() - vr.getDueDate()).days() * 0.50;
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }
}

 class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    public String getId() {
        return id;
    }

    public StringVIDEOInformation() {
        return videoInformation;
    }

    public boolean isAvailable(Date currentDate) {
        return null != currentDate && !currentDate.isBefore(getDueDate());
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }
}

 class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Date dueDate, Date returnDate, double ownedPastDueAmount, Tape tape) {
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.ownedPastDueAmount = ownedPastDueAmount;
        this.tape = tape;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    public void calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            long days = (currentDate - dueDate).days();
            if (days > 0) {
                ownedPastDueAmount = days * 0.50;
            }
        } else if (returnDate.isBefore(dueDate)) {
            ownedPastDueAmount = (returnDate - dueDate).days() * 0.50;
        }
    }
}

 class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public double getTotalPrice() {
        double total = 0;
        for (VideoRental vr : rentals) {
            total += (vr.getDueDate() == null ? 0 : (vr.getDueDate() - vr.getReturnDate()).days()) * 1;
            total += vr.getOwnedPastDueAmount();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public void add(VideoRental videoRental, Date currentDate) {
        if (videoRental.getTape().isAvailable(currentDate)) {
            VideoRental newRental = new VideoRental(currentDate, null, 0.0, videoRental.getTape());
            if (videoRental.getTape().isAvailable(currentDate)) {
                newRental.calculateOwnedPastDueAmount(currentDate);
            }
            customer.addVideoTapeRental(videoRental, currentDate);
            newRental.setDueDate(new Date());
            newRental.setReturnDate(null);
            this.rentals.add(newRental);
            return;
        }
    }
}