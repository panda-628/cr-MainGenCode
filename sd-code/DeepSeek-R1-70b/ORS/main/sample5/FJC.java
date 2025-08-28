import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

class User {
    private String id;
    private String email;
    private String phone;
    private boolean isDriver;

public User() {
    }
    public User(String id, String email, String phone, boolean isDriver) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.isDriver = isDriver;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public boolean isDriver() { return isDriver; }
    public void setDriver(boolean driver) { isDriver = driver; }
}

class Customer extends User {
    private Membership membership;
    private List<Booking> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phone) {
        super(id, email, phone, false);
        this.bookings = new ArrayList<>();
    }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }
}

class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phone) {
        super(id, email, phone, true);
        this.trips = new ArrayList<>();
    }

    public List<Trip> getTrips() { return trips; }
    public void addTrip(Trip trip) { this.trips.add(trip); }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int totalSeats;
    private int availableSeats;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Stop> stops;
    private List<Booking> bookings;
    private Driver driver;

    public Trip(Driver driver, String departureStation, String arrivalStation,
                int totalSeats, String departureTime, String arrivalTime, double price) {
        this.driver = driver;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.stops = new ArrayList<>();
        this.bookings = new ArrayList<>();
        driver.addTrip(this);
    }

    // Getters and Setters
public Trip() {
        this.stops = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Stop> getStops() { return stops; }
    public void addStop(Stop stop) { this.stops.add(stop); }
    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
}

class Stop {
    private String stopStation;

public Stop() {
    }
    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    public String getStopStation() { return stopStation; }
    public void setStopStation(String stopStation) { this.stopStation = stopStation; }
}

class Booking {
    private Customer customer;
    private int seats;
    private String bookingTime;
    private Trip trip;

public Booking() {
    }
    public Booking(Customer customer, int seats, String bookingTime, Trip trip) {
        this.customer = customer;
        this.seats = seats;
        this.bookingTime = bookingTime;
        this.trip = trip;
        customer.addBooking(this);
        trip.addBooking(this);
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public String getBookingTime() { return bookingTime; }
    public void setBookingTime(String bookingTime) { this.bookingTime = bookingTime; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
}

class Membership {
    private MEMBERSHIP_TYPE type;
    private boolean isActive;

public Membership() {
    }
    public Membership(MEMBERSHIP_TYPE type, boolean isActive) {
        this.type = type;
        this.isActive = isActive;
    }

    public MEMBERSHIP_TYPE getType() { return type; }
    public void setType(MEMBERSHIP_TYPE type) { this.type = type; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}

enum MEMBERSHIP_TYPE {
    POINTS, CASHBACK, DISCOUNT
}

 class OnlineRideshareSystem {
    
    // Method to validate booking eligibility
public OnlineRideshareSystem() {
    }
    public boolean validateBookingEligibility(Trip trip, Customer customer, int seats, String bookingTime) {
        if (trip == null || seats <= 0 || seats > trip.getAvailableSeats()) {
            return false;
        }
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime tripDeparture = LocalDateTime.parse(trip.getDepartureTime(), formatter);
        LocalDateTime bookingDateTime = LocalDateTime.parse(bookingTime, formatter);
        
        if (bookingDateTime.isAfter(tripDeparture.minusHours(2)) || 
            bookingDateTime.equals(tripDeparture.minusHours(2))) {
            return false;
        }
        
        for (Booking existingBooking : customer.getBookings()) {
            if (existingBooking.getBookingTime().substring(0, 10).equals(bookingTime.substring(0, 10))) {
                return false;
            }
        }
        
        trip.setAvailableSeats(trip.getAvailableSeats() - seats);
        return true;
    }

    // Method to calculate discounted trip price
    public double calculateDiscountedTripPrice(Booking booking) {
        Customer customer = booking.getCustomer();
        if (customer.getMembership() == null || !customer.getMembership().isActive()) {
            return booking.getTrip().getPrice();
        }
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime bookingTime = LocalDateTime.parse(booking.getBookingTime(), formatter);
        LocalDateTime departureTime = LocalDateTime.parse(booking.getTrip().getDepartureTime(), formatter);
        
        if (bookingTime.isBefore(departureTime.minusHours(24))) {
            return booking.getTrip().getPrice() * 0.8;
        }
        return booking.getTrip().getPrice();
    }

    // Method to check stop overlap for indirect trips
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1.getDriver() == null || trip2.getDriver() == null || 
            !trip1.getDriver().getId().equals(trip2.getDriver().getId())) {
            return false;
        }
        
        if (trip1.getStops().size() < 1 || trip2.getStops().size() < 1) {
            return false;
        }
        
        for (Stop stop1 : trip1.getStops()) {
            for (Stop stop2 : trip2.getStops()) {
                if (stop1.getStopStation().equals(stop2.getStopStation())) {
                    return true;
                }
            }
        }
        return false;
    }

    // Method to compute monthly reward points
    public int computeMonthlyRewardPoints(Customer customer, String currentMonth) {
        if (customer.getMembership() == null || customer.getMembership().getType() != MEMBERSHIP_TYPE.POINTS) {
            return 0;
        }
        
        int totalPoints = 0;
        String[] monthYear = currentMonth.split("-");
        for (Booking booking : customer.getBookings()) {
            if (booking.getBookingTime().substring(0, 7).equals(currentMonth)) {
                totalPoints += booking.getSeats() * 5;
            }
        }
        return totalPoints;
    }

    // Method to validate trip posting feasibility
    public boolean validateTripPostingFeasibility(Driver driver, Trip newTrip) {
        if (driver == null) {
            return false;
        }
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime departureTime = LocalDateTime.parse(newTrip.getDepartureTime(), formatter);
        LocalDateTime arrivalTime = LocalDateTime.parse(newTrip.getArrivalTime(), formatter);
        
        if (arrivalTime.isBefore(departureTime)) {
            return false;
        }
        
        for (Trip existingTrip : driver.getTrips()) {
            LocalDateTime existingDeparture = LocalDateTime.parse(existingTrip.getDepartureTime(), formatter);
            LocalDateTime existingArrival = LocalDateTime.parse(existingTrip.getArrivalTime(), formatter);
            
            if (!(arrivalTime.isBefore(existingDeparture) || departureTime.isAfter(existingArrival))) {
                return false;
            }
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:45:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
