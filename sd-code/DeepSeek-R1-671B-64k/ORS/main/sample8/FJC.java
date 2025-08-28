import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

 class ORS {

 enum RewardType {
        CASHBACK, DISCOUNT, POINTS
    }

    public static class Membership {
        private Set<RewardType> rewards;

public ORS() {
        }
        public Membership(Set<RewardType> rewards) {
            this.rewards = rewards;
        }

        public Set<RewardType> getRewards() {
            return rewards;
        }

        public void setRewards(Set<RewardType> rewards) {
            this.rewards = rewards;
        }
    }

    public static class Station {
        private String name;

        public Station(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Station station = (Station) o;
            return Objects.equals(name, station.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name);
        }
    }

    public static class User {
        private String id;
        private String email;
        private String phone;
        private boolean isDriver;
        private boolean isCustomer;
        private Membership membership;
        private List<Trip> trips;
        private List<Booking> bookings;

        public User(String id, String email, String phone, boolean isDriver, boolean isCustomer) {
            this.id = id;
            this.email = email;
            this.phone = phone;
            this.isDriver = isDriver;
            this.isCustomer = isCustomer;
            this.trips = new ArrayList<>();
            this.bookings = new ArrayList<>();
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

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public boolean isDriver() {
            return isDriver;
        }

        public void setDriver(boolean driver) {
            isDriver = driver;
        }

        public boolean isCustomer() {
            return isCustomer;
        }

        public void setCustomer(boolean customer) {
            isCustomer = customer;
        }

        public Membership getMembership() {
            return membership;
        }

        public void setMembership(Membership membership) {
            this.membership = membership;
        }

        public List<Trip> getTrips() {
            return trips;
        }

        public void setTrips(List<Trip> trips) {
            this.trips = trips;
        }

        public List<Booking> getBookings() {
            return bookings;
        }

        public void setBookings(List<Booking> bookings) {
            this.bookings = bookings;
        }

        public void addTrip(Trip trip) {
            trips.add(trip);
            trip.setDriver(this);
        }

        public void addBooking(Booking booking) {
            bookings.add(booking);
        }

        /**
         * Computes the total reward points earned by the customer in the given month and year.
         * Preconditions: The customer must have a membership that includes points reward.
         * 
         * @param year The target year.
         * @param month The target month (1-12).
         * @return The total reward points earned in the month.
         */
        public int computeMonthlyRewardPoints(int year, int month) {
            if (this.membership == null || !this.membership.getRewards().contains(RewardType.POINTS)) {
                return 0;
            }

            int totalPoints = 0;
            for (Booking booking : bookings) {
                LocalDateTime bookingTime = booking.getBookingTime();
                if (bookingTime.getYear() == year && bookingTime.getMonthValue() == month) {
                    totalPoints += booking.getSeats() * 5;
                }
            }
            return totalPoints;
        }

        /**
         * Validates if posting a new trip by the driver is feasible.
         * Preconditions: The driver must exist and be valid (isDriver must be true); 
         *                The new trip must have valid times (departure time before arrival time).
         * 
         * @param newTrip The new trip to be posted.
         * @return true if there is no time conflict with existing trips and the driver is valid and the trip times are valid; false otherwise.
         */
        public boolean validateTripPostingFeasibility(Trip newTrip) {
            if (!isDriver) {
                return false;
            }

            if (!newTrip.getDepartureTime().isBefore(newTrip.getArrivalTime())) {
                return false;
            }

            for (Trip existingTrip : trips) {
                if (timePeriodsOverlap(existingTrip.getDepartureTime(), existingTrip.getArrivalTime(),
                        newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                    return false;
                }
            }
            return true;
        }

        private boolean timePeriodsOverlap(LocalDateTime start1, LocalDateTime end1, LocalDateTime start2, LocalDateTime end2) {
            return start1.isBefore(end2) && start2.isBefore(end1);
        }
    }

    public static class Trip {
        private String id;
        private User driver;
        private Station departureStation;
        private Station arrivalStation;
        private int availableSeats;
        private LocalDateTime departureTime;
        private LocalDateTime arrivalTime;
        private double pricePerSeat;
        private List<Station> stops;
        private List<Booking> bookings;

        public Trip(String id, User driver, Station departureStation, Station arrivalStation, int availableSeats,
                    LocalDateTime departureTime, LocalDateTime arrivalTime, double pricePerSeat) {
            this.id = id;
            this.driver = driver;
            this.departureStation = departureStation;
            this.arrivalStation = arrivalStation;
            this.availableSeats = availableSeats;
            this.departureTime = departureTime;
            this.arrivalTime = arrivalTime;
            this.pricePerSeat = pricePerSeat;
            this.stops = new ArrayList<>();
            this.bookings = new ArrayList<>();
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public User getDriver() {
            return driver;
        }

        public void setDriver(User driver) {
            this.driver = driver;
        }

        public Station getDepartureStation() {
            return departureStation;
        }

        public void setDepartureStation(Station departureStation) {
            this.departureStation = departureStation;
        }

        public Station getArrivalStation() {
            return arrivalStation;
        }

        public void setArrivalStation(Station arrivalStation) {
            this.arrivalStation = arrivalStation;
        }

        public int getAvailableSeats() {
            return availableSeats;
        }

        public void setAvailableSeats(int availableSeats) {
            this.availableSeats = availableSeats;
        }

        public LocalDateTime getDepartureTime() {
            return departureTime;
        }

        public void setDepartureTime(LocalDateTime departureTime) {
            this.departureTime = departureTime;
        }

        public LocalDateTime getArrivalTime() {
            return arrivalTime;
        }

        public void setArrivalTime(LocalDateTime arrivalTime) {
            this.arrivalTime = arrivalTime;
        }

        public double getPricePerSeat() {
            return pricePerSeat;
        }

        public void setPricePerSeat(double pricePerSeat) {
            this.pricePerSeat = pricePerSeat;
        }

        public List<Station> getStops() {
            return stops;
        }

        public void setStops(List<Station> stops) {
            this.stops = stops;
        }

        public List<Booking> getBookings() {
            return bookings;
        }

        public void setBookings(List<Booking> bookings) {
            this.bookings = bookings;
        }

        public void addStop(Station stop) {
            stops.add(stop);
        }

        public void removeStop(Station stop) {
            stops.remove(stop);
        }

        /**
         * Books a customer on this trip if eligible.
         * 
         * @param customer The customer to book.
         * @param seats The number of seats to book.
         * @param bookingTime The time at which the booking is being made.
         * @return true if the booking was successful, false otherwise.
         */
        public boolean book(User customer, int seats, LocalDateTime bookingTime) {
            if (availableSeats < seats) {
                return false;
            }

            if (!bookingTime.isBefore(departureTime.minusHours(2))) {
                return false;
            }

            LocalDate tripDay = departureTime.toLocalDate();
            for (Booking existingBooking : customer.getBookings()) {
                Trip existingTrip = existingBooking.getTrip();
                if (existingTrip.getDepartureTime().toLocalDate().equals(tripDay)) {
                    if (timePeriodsOverlap(existingTrip.getDepartureTime(), existingTrip.getArrivalTime(),
                            this.departureTime, this.arrivalTime)) {
                        return false;
                    }
                }
            }

            availableSeats -= seats;
            Booking booking = new Booking(customer, this, seats, bookingTime);
            bookings.add(booking);
            customer.addBooking(booking);
            return true;
        }

        private boolean timePeriodsOverlap(LocalDateTime start1, LocalDateTime end1, LocalDateTime start2, LocalDateTime end2) {
            return start1.isBefore(end2) && start2.isBefore(end1);
        }

        /**
         * Checks if two indirect trips have any common stop.
         * 
         * @param trip1 The first trip.
         * @param trip2 The second trip.
         * @return true if both trips are indirect and share at least one common stop station; false otherwise.
         */
        public static boolean haveCommonStop(Trip trip1, Trip trip2) {
            if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) {
                return false;
            }

            Set<Station> stops1 = new HashSet<>(trip1.getStops());
            stops1.retainAll(trip2.getStops());
            return !stops1.isEmpty();
        }
    }

    public static class Booking {
        private String id;
        private Trip trip;
        private User customer;
        private int seats;
        private LocalDateTime bookingTime;

        public Booking(User customer, Trip trip, int seats, LocalDateTime bookingTime) {
            this.customer = customer;
            this.trip = trip;
            this.seats = seats;
            this.bookingTime = bookingTime;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public Trip getTrip() {
            return trip;
        }

        public void setTrip(Trip trip) {
            this.trip = trip;
        }

        public User getCustomer() {
            return customer;
        }

        public void setCustomer(User customer) {
            this.customer = customer;
        }

        public int getSeats() {
            return seats;
        }

        public void setSeats(int seats) {
            this.seats = seats;
        }

        public LocalDateTime getBookingTime() {
            return bookingTime;
        }

        public void setBookingTime(LocalDateTime bookingTime) {
            this.bookingTime = bookingTime;
        }

        /**
         * Computes the final price for the booking after applying a discount if applicable.
         * 
         * @return The final price after discount (if applicable) rounded to 1 decimal place.
         */
        public double getFinalPrice() {
            if (customer.getMembership() != null) {
                LocalDateTime twentyFourHoursBefore = trip.getDepartureTime().minusHours(24);
                if (!bookingTime.isAfter(twentyFourHoursBefore)) {
                    double total = trip.getPricePerSeat() * seats;
                    double discounted = total * 0.8;
                    return Math.round(discounted * 10) / 10.0;
                }
            }
            return trip.getPricePerSeat() * seats;
        }
    }
}ngTime.isAfter(twentyFourHoursBefore)) {
                    double total = trip.getPricePerSeat() * seats;
                    double discounted = total * 0.8;
                    return Math.round(discounted * 10) / 10.0;
                }
            }
            return trip.getPricePerSeat() * seats;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:17:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
