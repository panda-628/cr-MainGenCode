import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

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

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    /**
     * Check if two indirect trips by the same driver share any common stops.
     * @param trip1 The first trip to compare.
     * @param trip2 The second trip to compare.
     * @return true if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> trip1Stops = trip1.getStopStations();
        Set<String> trip2Stops = trip2.getStopStations();
        return !Collections.disjoint(trip1Stops, trip2Stops);
    }

    /**
     * Validate if the driver can post a new trip.
     * @param newTrip The new trip to be posted.
     * @return true if no time conflict, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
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

    /**
     * Calculate total reward points earned by the customer in the given month.
     * @param currentMonth The target month in "yyyy-MM" format.
     * @return The total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || !Arrays.asList(membershipPackage.getAwards()).contains(Award.POINTS)) {
            return 0;
        }
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getTrip().getDepartureDate().toString().startsWith(currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Book seats on a trip if the customer is eligible.
     * @param trip The trip to book seats on.
     * @param numberOfSeats The number of seats to book.
     * @return true if booking is successful, false otherwise.
     */
    public boolean bookTrip(Trip trip, int numberOfSeats) {
        if (trip == null || !trip.bookSeats(numberOfSeats)) {
            return false;
        }
        Booking newBooking = new Booking(this, trip, numberOfSeats);
        if (newBooking.isBookingEligible()) {
            bookings.add(newBooking);
            trip.getBookings().add(newBooking);
            newBooking.updateTripSeats();
            return true;
        }
        return false;
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private LocalDate departureDate;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();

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
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(LocalDate departureDate) {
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

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    /**
     * Calculate the final price for a booking after applying reward discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The time of the booking in "yyyy-MM-dd HH:mm" format.
     * @return The final price after discount, or the original price if conditions are not met.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && Arrays.asList(customer.getMembershipPackage().getAwards()).contains(Award.DISCOUNTS)) {
            LocalDateTime bookingDateTime = LocalDateTime.parse(bookingTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            LocalDateTime departureDateTime = LocalDateTime.of(departureDate, LocalTime.parse(departureTime, DateTimeFormatter.ofPattern("HH:mm")));
            if (Duration.between(bookingDateTime, departureDateTime).toHours() >= 24) {
                return Math.round(price * 0.8 * 10) / 10.0;
            }
        }
        return price;
    }

    /**
     * Book seats on the trip if available.
     * @param num The number of seats to book.
     * @return true if seats are booked, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Confirm the booking and update the trip's available seats.
     * @param seats The number of seats to confirm.
     * @return true if seats are confirmed, false otherwise.
     */
    public boolean confirmBooking(int seats) {
        if (numberOfSeats + seats <= this.getNumberOfSeats()) {
            numberOfSeats += seats;
            return true;
        }
        return false;
    }

    /**
     * Get the set of stop stations for the trip.
     * @return A set of stop stations.
     */
    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    /**
     * Check if the new trip time conflicts with any existing trip time.
     * @param newDepartureTime The new departure time in "yyyy-MM-dd HH:mm" format.
     * @param newArrivalTime The new arrival time in "yyyy-MM-dd HH:mm" format.
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        LocalDateTime newDepartureDateTime = LocalDateTime.parse(newDepartureTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        LocalDateTime newArrivalDateTime = LocalDateTime.parse(newArrivalTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        for (Booking booking : bookings) {
            LocalDateTime existingDepartureDateTime = LocalDateTime.of(booking.getTrip().getDepartureDate(), LocalTime.parse(booking.getTrip().getDepartureTime(), DateTimeFormatter.ofPattern("HH:mm")));
            LocalDateTime existingArrivalDateTime = LocalDateTime.of(booking.getTrip().getDepartureDate(), LocalTime.parse(booking.getTrip().getArrivalTime(), DateTimeFormatter.ofPattern("HH:mm")));
            if (newDepartureDateTime.isBefore(existingArrivalDateTime) && newDepartureDateTime.isAfter(existingDepartureDateTime) ||
                newDepartureDateTime.isEqual(existingDepartureDateTime) ||
                newArrivalDateTime.isBefore(existingArrivalDateTime) && newArrivalDateTime.isAfter(existingDepartureDateTime) ||
                newArrivalDateTime.isEqual(existingArrivalDateTime)) {
                return true;
            }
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

class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private LocalDate bookingDate;

    public Booking(Customer customer, Trip trip, int numberOfSeats) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingDate = LocalDate.now();
    }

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

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    /**
     * Check if the booking is eligible.
     * @return true if the booking is eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        LocalDateTime bookingDateTime = LocalDateTime.of(bookingDate, LocalTime.now());
        LocalDateTime departureDateTime = LocalDateTime.of(trip.getDepartureDate(), LocalTime.parse(trip.getDepartureTime(), DateTimeFormatter.ofPattern("HH:mm")));
        if (Duration.between(bookingDateTime, departureDateTime).toMinutes() < 120) {
            return false;
        }
        for (Booking existingBooking : customer.getBookings()) {
            if (existingBooking.getTrip().getDepartureDate().isEqual(trip.getDepartureDate()) &&
                existingBooking.getTrip().isTimeConflicting(trip.getDepartureTime(), trip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Update the trip's available seats after a booking is confirmed.
     */
    public void updateTripSeats() {
        trip.confirmBooking(numberOfSeats);
    }

    /**
     * Check if the booking overlaps with the given trip.
     * @param trip The trip to check overlap with.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        LocalDateTime bookingDepartureDateTime = LocalDateTime.of(this.trip.getDepartureDate(), LocalTime.parse(this.trip.getDepartureTime(), DateTimeFormatter.ofPattern("HH:mm")));
        LocalDateTime bookingArrivalDateTime = LocalDateTime.of(this.trip.getDepartureDate(), LocalTime.parse(this.trip.getArrivalTime(), DateTimeFormatter.ofPattern("HH:mm")));
        LocalDateTime tripDepartureDateTime = LocalDateTime.of(trip.getDepartureDate(), LocalTime.parse(trip.getDepartureTime(), DateTimeFormatter.ofPattern("HH:mm")));
        LocalDateTime tripArrivalDateTime = LocalDateTime.of(trip.getDepartureDate(), LocalTime.parse(trip.getArrivalTime(), DateTimeFormatter.ofPattern("HH:mm")));
        return (bookingDepartureDateTime.isBefore(tripArrivalDateTime) && bookingDepartureDateTime.isAfter(tripDepartureDateTime)) ||
               (bookingDepartureDateTime.isEqual(tripDepartureDateTime)) ||
               (bookingArrivalDateTime.isBefore(tripArrivalDateTime) && bookingArrivalDateTime.isAfter(tripDepartureDateTime)) ||
               (bookingArrivalDateTime.isEqual(tripArrivalDateTime));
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
}

enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}