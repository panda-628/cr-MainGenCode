import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

class User {
    private String id;
    private String email;
    private String phoneNumber;

public User() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

public Driver() {
    }
    public List<Trip> getTrips() {
        return trips;
    }

    public boolean validateTripPostingFeasibility(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.overlapsWith(newTrip)) {
                return false; // Conflict found
            }
        }
        trips.add(newTrip);
        return true; // No conflicts
    }
}

class Customer extends User {
    private String membership;
    private List<Trip> bookings = new ArrayList<>();

public Customer() {
    }
    public String getMembership() {
        return membership;
    }

    public void setMembership(String membership) {
        this.membership = membership;
    }

    public List<Trip> getBookings() {
        return bookings;
    }

    public boolean validateBookingEligibility(Trip trip, int bookingSeats) {
        if (trip == null || trip.getAvailableSeats() < bookingSeats) {
            return false; // Trip must exist and have available seats
        }
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime departureTime = trip.getDepartureDateTime();
        if (now.plusHours(2).isAfter(departureTime)) {
            return false; // Must book at least 2 hours in advance
        }
        for (Trip existingBooking : bookings) {
            if (existingBooking.isOnSameDay(departureTime) && existingBooking.overlapsWith(trip)) {
                return false; // Overlapping bookings
            }
        }
        bookings.add(trip);
        trip.bookSeats(bookingSeats); // Update available seats
        return true; // Eligible to book
    }

    public double calculateDiscountedTripPrice(Trip trip, int bookingSeats) {
        double finalPrice = trip.getPrice();
        if ("points".equals(membership) && LocalDateTime.now().plusDays(1).isBefore(trip.getDepartureDateTime())) {
            finalPrice = finalPrice * 0.8; // Apply 20% discount
        }
        return Math.round(finalPrice * 10.0) / 10.0; // Keep 1 decimal place
    }

    public int computeMonthlyRewardPoints(int month, int year) {
        int totalPoints = 0;
        for (Trip booking : bookings) {
            if (booking.isInMonth(month, year)) {
                totalPoints += booking.getSeats() * 5; // 5 points per seat
            }
        }
        return totalPoints;
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seats;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private double price;
    private List<Stop> stops = new ArrayList<>();

public Trip() {
    }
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

    public int getSeats() {
        return seats;
    }

    public int getAvailableSeats() {
        return seats; // This should ideally track booked seats
    }

    public void bookSeats(int seats) {
        this.seats -= seats; // Update available seats after booking
    }

    public LocalDateTime getDepartureDateTime() {
        return departureDateTime;
    }

    public void setDepartureDateTime(String departureDate, String departureTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.departureDateTime = LocalDateTime.parse(departureDate + " " + departureTime, formatter);
    }

    public LocalDateTime getArrivalDateTime() {
        return arrivalDateTime;
    }

    public void setArrivalDateTime(String arrivalDate, String arrivalTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.arrivalDateTime = LocalDateTime.parse(arrivalDate + " " + arrivalTime, formatter);
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public void removeStop(Stop stop) {
        stops.remove(stop);
    }

    public boolean overlapsWith(Trip other) {
        return (this.departureDateTime.isBefore(other.arrivalDateTime) && this.arrivalDateTime.isAfter(other.departureDateTime));
    }

    public boolean isOnSameDay(LocalDateTime otherTime) {
        return this.departureDateTime.toLocalDate().isEqual(otherTime.toLocalDate());
    }

    public boolean isInMonth(int month, int year) {
        return this.departureDateTime.getMonthValue() == month && this.departureDateTime.getYear() == year;
    }
}

class Stop {
    private String stationName;

public Stop() {
    }
    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:10:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
