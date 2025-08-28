package ORS;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util-enumeration;
import java.util-enumeration.iteration.Enumeration;
import java.util-enumeration.iteration.EnumerationIterator;
import java.util Set;

import enumAward;
import enumAwardAward;

 class User {
    private String id;
    private String email;
    private String phoneNumber;
    
    public User(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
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
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStops();
        Set<String> stops2 = trip2.getStops();
        
        for (String stop : stops1) {
            if (stops2.contains(stop)) {
                return true;
            }
        }
        return false;
    }

    public boolean canPostTrip(Trip newTrip) {
        if (!super.canPostTrip(newTrip)) {
            return false;
        }
        
        for (Trip trip : trips) {
            if (trip.isTimeConflicting(newTrip)) {
                return false;
            }
        }
        return true;
    }
}

 class Customer extends User {
    private MembershipPackage membershipPackage;

    public Customer(String id, String email, String phoneNumber, MembershipPackage membership) {
        super(id, email, phoneNumber);
        this.membershipPackage = membership;
    }

    public void addMembershipPackage(MembershipPackage package) {
        this.membershipPackage = package;
    }

    public int computeMonthlyRewardPoints(String currentMonth) {
        List<Booking> eligibleBookings = getBookings();
        int points = 0;
        
        for (Booking booking : eligibleBookings) {
            if (booking.getCustomer().getMembershipPackage() == null) {
                continue;
            }
            
            Date bookingDate = booking.getBookingDate();
            String month = getMonthFromDateString(bookingDate);
            
            if (month.equals(currentMonth)) {
                points += 5 * booking.getNumberOfSeats();
            }
        }
        
        return points;
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        if (!super.canPostTrip(trip)) {
            return;
        }
        
        Booking booking = new Booking(numberOfSeats, this, trip, new Date());
        if (!isBookingEligible(booking)) {
            return;
        }
        
        trip.updateSeats(numberOfSeats);
        booking.addToTrips(trip);
        
        // TODO: Implement actual payment logic
    }

    public boolean canPostTrip(Trip newTrip) {
        if (!super.canPostTrip(newTrip)) {
            return false;
        }
        
        for (Trip trip : trips) {
            if (trip.isTimeConflicting(newTrip)) {
                return false;
            }
        }
        return true;
    }
}

 class Trip {
    public String departureStation;
    public String arrivalStation;
    public int numberOfSeats;
    public Date departureDate;
    public String departureTime;
    public String arrivalTime;
    public double price;
    public List<Booking> bookings;
    public Set<String> stops;
    
    public Trip(String departureStation, String arrivalStation, int numberOfSeats, 
              Date departureDate, String departureTime, String arrivalTime, double price, 
              List<Booking> bookings, Set<String> stops) {
        super();
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = numberOfSeats;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.bookings = bookings;
        this.stops = stops;
    }

    public void calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() == null || 
            !customer.getMembershipPackage().getAwards().contains(Award.DISCOUNTS)) {
            return this.price;
        }

        String[] times = bookingTime.split(" ");
        String departureHour = Integer.parseInt(times[0]);
        String departureMinute = Integer.parseInt(times[1]);
        int departureHourInt = Integer.parseInt(departureTime.split(" ")[0]);
        int departureMinuteInt = Integer.parseInt(departureTime.split(" ")[1]);
        
        if (Math.abs(departureHour - departureHourInt) > 2) {
            return this.price;
        }
        
        return Math.round(this.price * 0.8);
    }

    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        List<Booking> eligibleBookings = getEligibleBookings(customer, currentMonth);
        int points = 0;
        
        for (Booking booking : eligibleBookings) {
            points += 5 * booking.getNumberOfSeats();
        }
        
        return points;
    }

    public void bookSeats(int num) {
        if (numberOfSeats < num) {
            return;
        }
        
        numberOfSeats -= num;
        addBooking(Booking(num, this, trip, new Date()));
    }

    public boolean confirmBooking(int seats) {
        if (seats > numberOfSeats) {
            return false;
        }
        bookSeats(seats);
        return true;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        Date newDep = new Date(newDepartureTime);
        Date newArr = new Date(newArrivalTime);
        
        for (Trip trip : trips) {
            Date tripDep = trip.getDepartureDate();
            Date tripArr = trip.getArrivalDate();
            
            if (tripDep.equals(newDep) && tripArr.equals(newArr)) {
                return true;
            }
            
            if (tripDep.equals(newDep) && tripArr.after(newArr)) {
                return true;
            }
            
            if (tripDep.after(newDep) && tripArr.equals(newArr)) {
                return true;
            }
            
            if (tripDep.after(newDep) && tripArr.after(newArr)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getDepartureStation() {
        return departureStation;
    }

    @Override
    public void setDepartureStation(String departureStation) {
        this.departureStation = departureStation;
    }

    @Override
    public String getArrivalStation() {
        return arrivalStation;
    }

    @Override
    public void setArrivalStation(String arrivalStation) {
        this.arrivalStation = arrivalStation;
    }

    @Override
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    @Override
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public Date getDepartureDate() {
        return departureDate;
    }

    @Override
    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
    }

    @Override
    public String getDepartureTime() {
        return departureTime;
    }

    @Override
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    @Override
    public String getArrivalTime() {
        return arrivalTime;
    }

    @Override
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void setPrice(double price) {
        this.price = price;
    }
}

 class Stop {
    public String stopStation;
    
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

 class Booking {
    public int numberOfSeats;
    public Customer customer;
    public Trip trip;
    public Date bookingDate;

    public Booking(int numberOfSeats, Customer customer, Trip trip, Date bookingDate) {
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
    }

    public boolean isBookingEligible() {
        if (trip.isTimeConflicting(this)) {
            return false;
        }
        
        int availableSeats = trip.getNumberOfSeats() - this.numberOfSeats;
        if (availableSeats < 0) {
            return false;
        }
        
        return true;
    }

    public void updateTripSeats() {
        Trip trip = getTrip();
        if (trip != null) {
            trip.updateSeats(numberOfSeats);
        }
    }

    public boolean overlapsWith(Trip trip) {
        if (trip == null) {
            return false;
        }
        
        return isTimeConflicting(trip);
    }

    @Override
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    @Override
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public Date getBookingDate() {
        return bookingDate;
    }

    @Override
    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }
}

 enum Award {
    CASHBACK
    DISCOUNTS
    POINTS
}

class Customer implements java.utilenumerationEnumeration {
    private MembershipPackage membershipPackage;

    public Customer(String id, String email, String phoneNumber, MembershipPackage membership) {
        super(id, email, phoneNumber);
        this.membershipPackage = membership;
    }

    public void addMembershipPackage(MembershipPackage package) {
        this.membershipPackage = package;
    }

    public void canBookSeats() {
        // Logic to check eligibility
    }

    public void bookSeats(int numberOfSeats) {
        if (numberOfSeats <= 0) {
            return;
        }

        // Check if the booking is eligible
        if (!isBookingEligible()) {
            return;
        }

        // Check if the customer has a membership package
        if (membershipPackage == null || 
            !membershipPackage.getAwards().contains(Award.DISCOUNTS)) {
            return;
        }

        // Check if the trip has available seats
        Trip trip = getTrips().getFirst();
        if (trip == null || trip.getNumberOfSeats() < numberOfSeats) {
            return;
        }

        // Proceed with booking
        Trip newTrip = new Trip(trip.getDepartureStation(), trip.getArrivalStation(), trip.getNumberOfSeats(), 
                                trip.getDepartureDate(), trip.getDepartureTime(), trip.getArrivalTime(), 
                                trip.getPrice(), trip.getStops(), trip.getBookings());
        newTrip.addBooking(this, numberOfSeats);
        this.trips.add(newTrip);
    }

    public boolean isBookingEligible() {
        // Implementation of isBookingEligible
    }

    public void computeMonthlyRewardPoints(String currentMonth) {
        // Implementation of computeMonthlyRewardPoints
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        // Implementation of bookTrip
    }

    public boolean canPostTrip(Trip newTrip) {
        // Implementation of canPostTrip
    }
}

// Helper methods for date parsing
public static Date parseDate(String dateStr) {
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    return sdf.parse(dateStr);
}

public static String formatDate(Date date) {
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    return sdf.format(date);
}

// Example of computing the month from a date string
public static String getMonthFromDateString(Date date) {
    SimpleDateFormat sdf = new SimpleDateFormat("MM");
    return sdf.format(date);
}