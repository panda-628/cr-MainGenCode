// User class
 class User {
    private String id;
    private String email;
    private String phone;
    private boolean membership = false; // Assuming default is no membership

    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
    }

    public String getUserId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int hashCode() { return id.hashCode(); }
    public boolean equals(Object obj) { 
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return id.equals(((User) obj).id);
    }
}

// Driver class extending User
 class Driver extends User {
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        // Implementation to check if two trips share any stops
        Set<Stop> stops1 = trip1.getStops();
        Set<Stop> stops2 = trip2.getStops();
        for (Stop stop : stops1) {
            if (stops2.contains(stop)) {
                return true;
            }
        }
        return false;
    }

    public boolean canPostTrip(Trip newTrip) {
        // Check if trip time is valid and no conflicts with existing trips
        if (!newTrip.isTimeValid()) return false;
        for (Trip trip : trips) {
            if (newTrip.isTimeConflicting(trip)) {
                return false;
            }
        }
        return true;
    }

    public void confirmBooking(int seats) {
        // Check if booking is eligible and update seats
        if (trip.isTimeValid() && !trip.isBookingEligible()) return;
        if (trip.getNumberOfSeats() >= seats) {
            trip.setNumberOfSeats(trip.getNumberOfSeats() - seats);
            booking.add(new Booking(seats, this, trip, new Date()));
        } else {
            throw new IllegalArgumentException("Not enough seats available");
        }
    }
}

// Customer class extending User
 class Customer extends User {
    private MembershipPackage membershipPackage;

    public Customer(User user, MembershipPackage package) {
        super(user.getId(), user.getEmail(), user.getPhone());
        this.membershipPackage = package;
    }

    public void computeMonthlyRewardPoints(String currentMonth) {
        // Calculate total points for bookings in current month
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getCustomer().getMembershipPackage() != null) {
                if (booking.getBookingDate().toString().contains(currentMonth)) {
                    totalPoints += booking.getNumberOfSeats() * 5;
                }
            }
        }
        return totalPoints;
    }

    public void bookSeats(int num) {
        // Book seats on a trip
        if (trip.getNumberOfSeats() >= num && !trip.isTimeValid()) {
            throw new IllegalStateException("Invalid trip time");
        }
        if (trip.getNumberOfSeats() - num < 0) {
            throw new IllegalStateException("Not enough seats");
        }
        trip.setNumberOfSeats(trip.getNumberOfSeats() - num);
        booking.add(new Booking(num, this, trip, new Date()));
    }

    public void confirmBooking(int seats) {
        // Confirm booking with enough seats
        if (!isBookingEligible() || seats > getNumberOfSeats()) {
            throw new IllegalStateException("Not enough seats");
        }
        if (!trip.isTimeValid() || !trip.isBookingEligible()) {
            throw new IllegalStateException("Invalid trip time");
        }
        setNumberOfSeats(trip.getNumberOfSeats() - seats);
        booking.add(new Booking(seats, this, trip, new Date()));
    }

    public boolean isTimeValid() {
        // Check if departure time is before arrival
        return departureTime.compareTo(arrivalTime) < 0;
    }

    public boolean isBookingEligible() {
        // Check if booking is eligible based on conditions
        return !isOverlappingWith(trip) && (trip.getNumberOfSeats() >= seats);
    }

    public boolean isOverlappingWith(Trip trip) {
        // Check if trips overlap
        return !isTimeConflicting(trip);
    }
}

// Trip class
 class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureDate;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings;
    private List<Stop> stops;

    public Trip(String departureStation, String arrivalStation, int seats, Date date, String departureTime, String arrivalTime, double price, List<Stop> stops, List<Booking> bookings) {
        super();
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = seats;
        this.departureDate = date;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.stops = stops;
        this bookings = bookings;
    }

    public void calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Calculate discounted price
        if (customer.getMembershipPackage() == null || !customer.getMembershipPackage().awards.contains("discounts")) {
            return price;
        }
        if (bookingTime >= departureTime - new Date("24:00")) {
            double discount = 0.2 * price;
            price = price - discount;
            return Math.round(price * 10) / 10.0;
        }
        return price;
    }

    public void calculateMonthlyPoints(Customer customer, String currentMonth) {
        // Calculate monthly points
        int points = 0;
        for (Booking booking : bookings) {
            if (booking.getCustomer() == customer && booking.getBookingDate().toString().contains(currentMonth)) {
                points += booking.getNumberOfSeats() * 5;
            }
        }
        setMonthlyPoints(points);
    }

    public void bookSeats(int num) {
        // Book seats on the trip
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            removeAllBookings(num);
        }
    }

    public void confirmBooking(int num) {
        // Confirm booking with available seats
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            removeAllBookings(num);
            addBooking(num, customer, trip, new Date());
        }
    }

    public boolean isTimeValid() {
        // Check if departure is before arrival
        return departureDate.compareTo(arrivalTime) < 0;
    }

    public boolean isBookingEligible() {
        // Check if booking is eligible
        if (numberOfSeats < num) {
            return false;
        }
        return !isOverlappingWith(trip);
    }

    public boolean isOverlappingWith(Trip trip) {
        // Check if trips overlap
        return isTimeConflicting(trip);
    }

    public boolean isTimeConflicting(Trip trip) {
        // Check if time periods conflict
        if (trip.getDepartureDate() > departureDate) {
            return false;
        }
        if (trip.getDepartureDate() < departureDate) {
            return true;
        }
        if (trip.getDepartureDate() == departureDate) {
            if (trip.getDepartureTime() >= departureTime) {
                return true;
            }
        }
        return false;
    }

    public Set<Stop> getStops() {
        return stops;
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public void removeStop(Stop stop) {
        stops.remove(stop);
    }

    public void getStopStations() {
        return stops;
    }

    public void isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Check if new trip conflicts with existing trips
        for (Trip trip : trips) {
            if (trip.isTimeConflicting(newTrip)) {
                return true;
            }
        }
        return false;
    }
}

// Stop class
 class Stop {
    private String stopStation;

    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

// Booking class
 class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public Booking(int seats, Customer customer, Trip trip, Date bookingDate) {
        super();
        this.numberOfSeats = seats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
    }

    public void isBookingEligible() {
        // Check if booking is eligible
        if (trip.isTimeValid() && (trip.getNumberOfSeats() >= numberOfSeats)) {
            return !isOverlappingWith(trip);
        }
        return false;
    }

    public void updateTripSeats() {
        // Update trip seats
        trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
    }

    public boolean overlapsWith(Trip trip) {
        // Check if trips overlap
        if (trip.getDepartureDate() > departureDate) {
            return false;
        }
        if (trip.getDepartureDate() < departureDate) {
            return true;
        }
        if (trip.getDepartureDate() == departureDate) {
            if (trip.getDepartureTime() >= departureTime) {
                return true;
            }
        }
        return false;
    }
}

// MembershipPackage class
 class MembershipPackage {
    private Award[] awards;

    public MembershipPackage(Award[] awards) {
        this.awards = awards;
    }

    public void getAwards() {
        return awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}