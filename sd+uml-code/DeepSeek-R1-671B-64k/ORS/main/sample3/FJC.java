import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

 class ORS {
    public static void main(String[] args) {
        // Sample usage of the system
    }
}

abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    public String getId() {
        return ID;
    }

    public void setId(String ID) {
        this.ID = ID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    public List<Trip> getTrips() {
        return trips;
    }

    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this);
    }

    public void removeTrip(Trip trip) {
        trips.remove(trip);
        trip.setDriver(null);
    }

    /**
     * Determine if two indirect trips share any common stops.
     * @param trip1 First trip to compare
     * @param trip2 Second trip to compare
     * @return true if any stop station is shared, false otherwise
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1 == null || trip2 == null) return false;
        if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) return false;
        
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        
        for (String stop : stops1) {
            if (stops2.contains(stop)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Validate if a new trip can be posted without time conflicts.
     * @param newTrip Trip to be validated
     * @return true if no time conflicts exist, false otherwise
     * @throws IllegalArgumentException if trip times are invalid
     */
    public boolean canPostTrip(Trip newTrip) {
        if (newTrip == null) return false;
        
        // Validate trip times
        long depMillis = newTrip.getDepartureMillis();
        long arrMillis = newTrip.getArrivalMillis();
        if (depMillis >= arrMillis) {
            throw new IllegalArgumentException("Departure must be before arrival");
        }
        
        // Check for overlapping trips
        for (Trip existingTrip : trips) {
            long eDep = existingTrip.getDepartureMillis();
            long eArr = existingTrip.getArrivalMillis();
            
            if (!(eArr <= depMillis || arrMillis <= eDep)) {
                return false;
            }
        }
        return true;
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings = new ArrayList<>();

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setCustomer(this);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setCustomer(null);
    }

    /**
     * Book a trip after validating eligibility.
     * @param trip Trip to book
     * @param numberOfSeats Number of seats to book
     * @param bookingTime Booking time in "yyyy-MM-dd HH:mm" format
     * @return true if booking was successful, false otherwise
     */
    public boolean bookTrip(Trip trip, int numberOfSeats, String bookingTime) {
        Booking booking = new Booking(numberOfSeats, this, trip, bookingTime);
        if (booking.isBookingEligible()) {
            booking.updateTripSeats();
            addBooking(booking);
            trip.addBooking(booking);
            return true;
        }
        return false;
    }

    /**
     * Calculate total reward points earned in a month.
     * @param currentMonth Target month in "yyyy-MM" format
     * @return Total reward points earned
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || !membershipPackage.hasAward(Award.POINTS)) {
            return 0;
        }
        
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.isInMonth(currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureDate;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();
    private Driver driver;
    private int availableSeats;

    // Constructor initializes available seats
    public Trip() {
        availableSeats = numberOfSeats;
    }

    // Getters and setters
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { 
        this.numberOfSeats = numberOfSeats;
        this.availableSeats = numberOfSeats - getBookedSeats();
    }
    
    public Date getDepartureDate() { return departureDate; }
    public void setDepartureDate(Date departureDate) { this.departureDate = departureDate; }
    
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public List<Booking> getBookings() { return bookings; }
    
    public List<Stop> getStops() { return stops; }
    
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    
    public int getAvailableSeats() {
        return availableSeats;
    }

    // Helper methods
    private int getBookedSeats() {
        int booked = 0;
        for (Booking booking : bookings) {
            booked += booking.getNumberOfSeats();
        }
        return booked;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        availableSeats -= booking.getNumberOfSeats();
    }

    public void removeBooking(Booking booking) {
        if (bookings.remove(booking)) {
            availableSeats += booking.getNumberOfSeats();
        }
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public void removeStop(Stop stop) {
        stops.remove(stop);
    }

    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    /**
     * Get departure time in milliseconds for time comparisons
     * @return Departure time as milliseconds since epoch
     * @throws IllegalArgumentException for invalid date/time formats
     */
    public long getDepartureMillis() {
        return parseDateTime(
            new SimpleDateFormat("yyyy-MM-dd").format(departureDate) + " " + departureTime
        ).getTime();
    }

    /**
     * Get arrival time in milliseconds for time comparisons
     * @return Arrival time as milliseconds since epoch
     * @throws IllegalArgumentException for invalid date/time formats
     */
    public long getArrivalMillis() {
        return parseDateTime(
            new SimpleDateFormat("yyyy-MM-dd").format(departureDate) + " " + arrivalTime
        ).getTime();
    }

    private Date parseDateTime(String dateTimeStr) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(dateTimeStr);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format: " + dateTimeStr);
        }
    }

    /**
     * Check time overlap between two trips
     * @param other Trip to compare against
     * @return true if time periods overlap, false otherwise
     */
    public boolean overlapsWith(Trip other) {
        long thisStart = this.getDepartureMillis();
        long thisEnd = this.getArrivalMillis();
        long otherStart = other.getDepartureMillis();
        long otherEnd = other.getArrivalMillis();
        
        return !(thisEnd <= otherStart || otherEnd <= thisStart);
    }

    /**
     * Calculate discounted price for a booking
     * @param customer Customer making the booking
     * @param bookingTime Booking time in "yyyy-MM-dd HH:mm" format
     * @return Discounted price (20% off) if eligible, original price otherwise
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Check membership eligibility
        if (customer.getMembershipPackage() == null || 
            !customer.getMembershipPackage().hasAward(Award.DISCOUNTS)) {
            return price;
        }
        
        // Check 24-hour advance booking
        try {
            long bookingMillis = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(bookingTime).getTime();
            long twentyFourHours = 24 * 60 * 60 * 1000;
            if (bookingMillis < (getDepartureMillis() - twentyFourHours)) {
                double discounted = price * 0.8;
                return Math.round(discounted * 10) / 10.0; // Round to 1 decimal
            }
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid booking time format");
        }
        
        return price;
    }
}

class Stop {
    private String stopStation;

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public Booking(int numberOfSeats, Customer customer, Trip trip, String bookingTime) {
        this.numberOfSeats = numberOfSeats;
        setCustomer(customer);
        setTrip(trip);
        setBookingTime(bookingTime);
    }

    // Getters and setters
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    
    public Customer getCustomer() { return customer; }
    
    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.getBookings().remove(this);
        }
        this.customer = customer;
        if (customer != null) {
            customer.getBookings().add(this);
        }
    }
    
    public Trip getTrip() { return trip; }
    
    public void setTrip(Trip trip) {
        if (this.trip != null) {
            this.trip.getBookings().remove(this);
        }
        this.trip = trip;
        if (trip != null) {
            trip.getBookings().add(this);
        }
    }
    
    public Date getBookingDate() { return bookingDate; }
    
    public void setBookingTime(String bookingTime) {
        try {
            this.bookingDate = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(bookingTime);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid booking time format");
        }
    }

    /**
     * Check if booking is in specified month
     * @param month Month in "yyyy-MM" format
     * @return true if booking occurred in specified month
     */
    public boolean isInMonth(String month) {
        String bookingMonth = new SimpleDateFormat("yyyy-MM").format(bookingDate);
        return bookingMonth.equals(month);
    }

    /**
     * Validate booking eligibility based on system rules
     * @return true if booking is eligible, false otherwise
     */
    public boolean isBookingEligible() {
        if (trip == null || customer == null) return false;
        
        // Check seat availability
        if (trip.getAvailableSeats() < numberOfSeats) return false;
        
        // Check 2-hour advance booking
        long twoHours = 2 * 60 * 60 * 1000;
        long bookingTime = bookingDate.getTime();
        if (bookingTime >= trip.getDepartureMillis() - twoHours) {
            return false;
        }
        
        // Check time conflicts
        for (Booking existing : customer.getBookings()) {
            if (existing == this || existing.getTrip() == null) continue;
            
            Trip existingTrip = existing.getTrip();
            if (!isSameDay(existingTrip.getDepartureDate(), trip.getDepartureDate())) {
                continue;
            }
            
            if (existingTrip.overlapsWith(trip)) {
                return false;
            }
        }
        
        return true;
    }

    /**
     * Update trip's available seats after successful booking
     */
    public void updateTripSeats() {
        if (trip != null) {
            trip.setNumberOfSeats(trip.getNumberOfSeats()); // Recalculate available seats
        }
    }

    private boolean isSameDay(Date date1, Date date2) {
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(date1);
        Calendar cal2 = Calendar.getInstance();
        cal2.setTime(date2);
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
               cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH) &&
               cal1.get(Calendar.DAY_OF_MONTH) == cal2.get(Calendar.DAY_OF_MONTH);
    }
}

class MembershipPackage {
    private Award[] awards;

    public Award[] getAwards() {
        return awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }

    /**
     * Check if package contains specific award type
     * @param awardType Award type to check
     * @return true if package contains award, false otherwise
     */
    public boolean hasAward(Award awardType) {
        if (awards == null) return false;
        for (Award award : awards) {
            if (award == awardType) {
                return true;
            }
        }
        return false;
    }
}

enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}