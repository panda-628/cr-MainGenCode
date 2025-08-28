import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

enum Award {
    CASHBACK, DISCOUNTS, POINTS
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

class MembershipPackage {
    private Award[] awards;

    public Award[] getAwards() {
        return awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }

    /**
     * Check if membership package contains a specific award type.
     * @param awardType The award type to check for
     * @return true if award is present, false otherwise
     */
    public boolean containsAward(Award awardType) {
        if (awards == null) return false;
        for (Award award : awards) {
            if (award == awardType) {
                return true;
            }
        }
        return false;
    }
}

class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this);
    }

    /**
     * Determine if two indirect trips share any common stops.
     * @param trip1 First trip to compare
     * @param trip2 Second trip to compare
     * @return true if any stop station is shared, false otherwise
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1 == null || trip2 == null || 
            trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) {
            return false;
        }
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
     * @param newTrip The trip to be validated
     * @return true if no time conflicts exist, false otherwise
     */
    public boolean canPostTrip(Trip newTrip) {
        if (newTrip == null) return false;
        Date newDeparture = newTrip.getFullDeparture();
        Date newArrival = newTrip.getFullArrival();
        if (newDeparture == null || newArrival == null || 
            !newDeparture.before(newArrival)) {
            return false;
        }
        for (Trip existingTrip : trips) {
            if (existingTrip.overlapsWith(newTrip)) {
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

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setCustomer(this);
    }

    /**
     * Calculate total reward points earned in the current month.
     * @param currentMonth Target month in "yyyy-MM" format
     * @return Total points earned (5 points per seat per eligible booking)
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || 
            !membershipPackage.containsAward(Award.POINTS)) {
            return 0;
        }
        int totalPoints = 0;
        SimpleDateFormat monthFormat = new SimpleDateFormat("yyyy-MM");
        for (Booking booking : bookings) {
            if (booking.getBookingDate() == null) continue;
            String bookingMonth = monthFormat.format(booking.getBookingDate());
            if (bookingMonth.equals(currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Attempt to book seats on a trip with validation checks.
     * @param trip Trip to book
     * @param numberOfSeats Number of seats requested
     * @param bookingTime Booking timestamp
     * @return true if booking succeeded, false otherwise
     */
    public boolean bookTrip(Trip trip, int numberOfSeats, Date bookingTime) {
        Booking booking = new Booking();
        booking.setTrip(trip);
        booking.setCustomer(this);
        booking.setNumberOfSeats(numberOfSeats);
        booking.setBookingDate(bookingTime);
        if (booking.isBookingEligible()) {
            booking.updateTripSeats();
            this.addBooking(booking);
            trip.addBooking(booking);
            return true;
        }
        return false;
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

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private int availableSeats;
    private Date departureDate;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Stop> stops = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private Driver driver;

    // Getters and setters
    public String getDepartureStation() {
        return departureStation;
    }

    public void setDepartureStation(String departureStation) {
        this.departureStation = departureStation;
    }

    public String getArrivalStation() {
        return arrivalStation;
    }

    public void setArrivalStation(String arrivalStation) {
        this.arrivalStation = arrivalStation;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
        this.availableSeats = numberOfSeats; // Initialize available seats
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public Date getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /**
     * Get set of all stop station names in this trip.
     * @return Unique set of stop stations
     */
    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    /**
     * Combine departure date and time into a single timestamp.
     * @return Full departure timestamp, or null on error
     */
    public Date getFullDeparture() {
        return parseDateTime(departureDate, departureTime);
    }

    /**
     * Combine departure date and arrival time into a single timestamp.
     * @return Full arrival timestamp, or null on error
     */
    public Date getFullArrival() {
        return parseDateTime(departureDate, arrivalTime);
    }

    private Date parseDateTime(Date date, String time) {
        if (date == null || time == null) return null;
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String dateStr = dateFormat.format(date);
            return new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(dateStr + " " + time);
        } catch (ParseException e) {
            return null;
        }
    }

    /**
     * Determine if this trip overlaps with another trip.
     * @param other Other trip to compare
     * @return true if time periods overlap (non-adjacent), false otherwise
     */
    public boolean overlapsWith(Trip other) {
        Date thisStart = this.getFullDeparture();
        Date thisEnd = this.getFullArrival();
        Date otherStart = other.getFullDeparture();
        Date otherEnd = other.getFullArrival();

        if (thisStart == null || thisEnd == null || 
            otherStart == null || otherEnd == null) {
            return false;
        }
        return thisStart.before(otherEnd) && otherStart.before(thisEnd);
    }

    /**
     * Calculate discounted price based on membership and booking time.
     * @param customer Customer making the booking
     * @param bookingTimeStr Booking time in "yyyy-MM-dd HH:mm" format
     * @return Final price (original or 20% discount), rounded to 1 decimal
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTimeStr) {
        if (customer == null || customer.getMembershipPackage() == null || 
            !customer.getMembershipPackage().containsAward(Award.DISCOUNTS)) {
            return price;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date bookingTime;
        try {
            bookingTime = sdf.parse(bookingTimeStr);
        } catch (ParseException e) {
            return price; // Parsing failed
        }

        Date tripDeparture = getFullDeparture();
        if (tripDeparture == null) return price;

        long diffMillis = tripDeparture.getTime() - bookingTime.getTime();
        long hoursDiff = diffMillis / (60 * 60 * 1000);
        if (hoursDiff < 24) {
            return price; // Less than 24 hours
        }

        double discounted = price * 0.8;
        return Math.round(discounted * 10) / 10.0; // Round to 1 decimal
    }

    /**
     * Check if new time strings conflict with this trip's schedule.
     * @param newDepartureTime New departure time (HH:mm)
     * @param newArrivalTime New arrival time (HH:mm)
     * @return true if time periods overlap, false otherwise
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String dateStr = dateFormat.format(departureDate);
            Date newStart = new SimpleDateFormat("yyyy-MM-dd HH:mm")
                .parse(dateStr + " " + newDepartureTime);
            Date newEnd = new SimpleDateFormat("yyyy-MM-dd HH:mm")
                .parse(dateStr + " " + newArrivalTime);

            Date thisStart = getFullDeparture();
            Date thisEnd = getFullArrival();

            return newStart.before(thisEnd) && thisStart.before(newEnd);
        } catch (ParseException e) {
            return false;
        }
    }

    public boolean bookSeats(int num) {
        if (availableSeats >= num) {
            availableSeats -= num;
            return true;
        }
        return false;
    }

    public boolean confirmBooking(int seats) {
        return bookSeats(seats);
    }
}

class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }

    /**
     * Validate booking against eligibility rules.
     * @return true if eligible, false otherwise
     */
    public boolean isBookingEligible() {
        // Check trip existence and seat availability
        if (trip == null || trip.getAvailableSeats() < numberOfSeats) {
            return false;
        }

        // Check booking time vs departure time (strictly >2 hours)
        Date tripDeparture = trip.getFullDeparture();
        if (tripDeparture == null || bookingDate == null) return false;
        long diffMillis = tripDeparture.getTime() - bookingDate.getTime();
        if (diffMillis <= 2 * 60 * 60 * 1000) { // <=7200000 ms (2 hours)
            return false;
        }

        // Check for overlapping trips on same day
        if (customer != null) {
            for (Booking existing : customer.getBookings()) {
                if (existing == this || existing.getTrip() == null) continue;
                if (!sameDay(existing.getTrip().getDepartureDate(), trip.getDepartureDate())) {
                    continue;
                }
                if (existing.getTrip().overlapsWith(trip)) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean sameDay(Date d1, Date d2) {
        if (d1 == null || d2 == null) return false;
        SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMdd");
        return fmt.format(d1).equals(fmt.format(d2));
    }

    /**
     * Update available seats in the associated trip.
     */
    public void updateTripSeats() {
        if (trip != null) {
            trip.setAvailableSeats(trip.getAvailableSeats() - numberOfSeats);
        }
    }

    /**
     * Check if this booking's trip overlaps with another trip.
     * @param otherTrip Trip to compare against
     * @return true if time periods overlap, false otherwise
     */
    public boolean overlapsWith(Trip otherTrip) {
        return trip != null && trip.overlapsWith(otherTrip);
    }
}