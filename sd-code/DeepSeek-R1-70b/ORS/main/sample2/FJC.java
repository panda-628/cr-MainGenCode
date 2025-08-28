import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// Helper class to format dates
class DateTimeUtil {
    public static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
public DateTimeUtil() {
    }
    public static LocalDateTime parse(String datetime) {
        return LocalDateTime.parse(datetime, formatter);
    }
    
    public static String format(LocalDateTime datetime) {
        return datetime.format(formatter);
    }
}

class User {
    private String id;
    private String email;
    private String phone;
    
public User() {
    }
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}

class Driver extends User {
    private List<Trip> trips;
    
public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phone) {
        super(id, email, phone);
        this.trips = new ArrayList<>();
    }
    
    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }
    
    public void addTrip(Trip trip) {
        this.trips.add(trip);
    }
}

class Customer extends User {
    private List<Booking> bookings;
    private Membership membership;
    
public Customer() {
        this.bookings = new ArrayList<>();
        this.membership = null;
    }
    public Customer(String id, String email, String phone) {
        super(id, email, phone);
        this.bookings = new ArrayList<>();
        this.membership = null;
    }
    
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    
    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seats;
    private int availableSeats;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private Driver driver;
    private List<Stop> stops;
    private List<Booking> bookings;
    
    public Trip(String departureStation, String arrivalStation, int seats, String departureTime, 
                String arrivalTime, double price, Driver driver) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seats = seats;
        this.availableSeats = seats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.driver = driver;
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
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    
    public void addStop(Stop stop) {
        this.stops.add(stop);
    }
    
    public void addBooking(Booking booking) {
        this.bookings.add(booking);
        this.availableSeats -= booking.getSeats();
    }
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
    private Trip trip;
    private int seats;
    private String bookingTime;
    
public Booking() {
    }
    public Booking(Customer customer, Trip trip, int seats, String bookingTime) {
        this.customer = customer;
        this.trip = trip;
        this.seats = seats;
        this.bookingTime = bookingTime;
        customer.addBooking(this);
        trip.addBooking(this);
    }
    
    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public String getBookingTime() { return bookingTime; }
    public void setBookingTime(String bookingTime) { this.bookingTime = bookingTime; }
}

class Membership {
    private String type;
    
public Membership() {
    }
    public Membership(String type) {
        this.type = type;
    }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}

class ORSSystem {
    private List<Driver> drivers;
    private List<Customer> customers;
    private List<Trip> trips;
    private List<Booking> bookings;
    
    public ORSSystem() {
        this.drivers = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.trips = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }
    
    public void addDriver(Driver driver) { this.drivers.add(driver); }
    public void addCustomer(Customer customer) { this.customers.add(customer); }
    public void addTrip(Trip trip) { this.trips.add(trip); }
    public void addBooking(Booking booking) { this.bookings.add(booking); }
    
    /**
     * Validate Booking Eligibility
     * @param customer the customer trying to book
     * @param trip the trip to book
     * @param seats number of seats to book
     * @param bookingTime current booking time
     * @return true if booking is eligible
     */
    public boolean validateBookingEligibility(Customer customer, Trip trip, int seats, String bookingTime) {
        // Check if trip exists and has enough seats
        if (trip.getAvailableSeats() < seats) {
            return false;
        }
        
        // Check booking time is at least 2 hours before departure
        LocalDateTime bookingDateTime = DateTimeUtil.parse(bookingTime);
        LocalDateTime departureDateTime = DateTimeUtil.parse(trip.getDepartureTime());
        if (bookingDateTime.isAfter(departureDateTime.minusHours(2)) || 
            bookingDateTime.equals(departureDateTime.minusHours(2))) {
            return false;
        }
        
        // Check for overlapping bookings on the same day
        for (Booking existingBooking : customer.getBookings()) {
            LocalDateTime existingStart = DateTimeUtil.parse(existingBooking.getBookingTime());
            LocalDateTime existingEnd = DateTimeUtil.parse(existingBooking.getTrip().getArrivalTime());
            
            LocalDateTime newStart = bookingDateTime;
            LocalDateTime newEnd = departureDateTime;
            
            if (!(newEnd.isBefore(existingStart) || newStart.isAfter(existingEnd))) {
                return false;
            }
        }
        
        // Update available seats
        trip.setAvailableSeats(trip.getAvailableSeats() - seats);
        return true;
    }
    
    /**
     * Calculate Discounted Trip Price
     * @param booking the booking to calculate price for
     * @return discounted price if applicable, else original price
     */
    public double calculateDiscountedTripPrice(Booking booking) {
        Customer customer = booking.getCustomer();
        Trip trip = booking.getTrip();
        String bookingTime = booking.getBookingTime();
        
        // Check if customer has membership and booking time is >=24h before departure
        if (customer.getMembership() != null && customer.getMembership().getType().equals("points")) {
            LocalDateTime bookingDateTime = DateTimeUtil.parse(bookingTime);
            LocalDateTime departureDateTime = DateTimeUtil.parse(trip.getDepartureTime());
            
            if (bookingDateTime.isBefore(departureDateTime.minusHours(24))) {
                // Apply 20% discount
                return trip.getPrice() * 0.8;
            }
        }
        return trip.getPrice();
    }
    
    /**
     * Check Stop Overlap for Indirect Trips
     * @param trip1 first trip to compare
     * @param trip2 second trip to compare
     * @return true if they share any stop
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1.getDriver().getId().equals(trip2.getDriver().getId())) {
            for (Stop stop1 : trip1.getStops()) {
                for (Stop stop2 : trip2.getStops()) {
                    if (stop1.getStopStation().equals(stop2.getStopStation())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Compute Monthly Reward Points
     * @param customer the customer to calculate points for
     * @param currentMonth the target month
     * @return total reward points
     */
    public int computeMonthlyRewardPoints(Customer customer, String currentMonth) {
        int totalPoints = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        
        for (Booking booking : customer.getBookings()) {
            String bookingMonth = DateTimeUtil.format(
                DateTimeUtil.parse(booking.getBookingTime()), "yyyy-MM"
            );
            if (bookingMonth.equals(currentMonth) && customer.getMembership() != null) {
                totalPoints += booking.getSeats() * 5;
            }
        }
        return totalPoints;
    }
    
    /**
     * Validate Trip Posting Feasibility
     * @param driver the driver posting the trip
     * @param newTrip the new trip to validate
     * @return true if no time conflicts
     */
    public boolean validateTripPostingFeasibility(Driver driver, Trip newTrip) {
        if (driver == null) {
            return false;
        }
        
        // Check new trip's time validity
        LocalDateTime newDeparture = DateTimeUtil.parse(newTrip.getDepartureTime());
        LocalDateTime newArrival = DateTimeUtil.parse(newTrip.getArrivalTime());
        if (newDeparture.isAfter(newArrival)) {
            return false;
        }
        
        // Check time conflicts with existing trips
        for (Trip existingTrip : driver.getTrips()) {
            LocalDateTime existingDeparture = DateTimeUtil.parse(existingTrip.getDepartureTime());
            LocalDateTime existingArrival = DateTimeUtil.parse(existingTrip.getArrivalTime());
            
            if (!(newArrival.isBefore(existingDeparture) || 
                  newDeparture.isAfter(existingArrival))) {
                return false;
            }
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:26:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\ORS_sample2\src\FJC.java:293: 错误: 无法将类 DateTimeUtil中的方法 format应用到给定类型;
            String bookingMonth = DateTimeUtil.format(
                                              ^
  需要: LocalDateTime
  找到:    LocalDateTime,String
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
