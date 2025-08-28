import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Airline {
    private List<Flight> flights;

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight f) {
        flights.add(f);
    }

    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    /**
     * Publish a flight for booking.
     * @param f The flight to be published.
     * @param now The current date and time.
     * @return True if the flight is successfully published; otherwise, false.
     */
    public boolean publishFlight(Flight f, Date now) {
        // Implementation logic
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to close.
     * @param now The current date and time.
     * @return True if the flight is successfully closed; otherwise, false.
     */
    public boolean closeFlight(String flightId, Date now) {
        // Implementation logic
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The origin airport code.
     * @param dest The destination airport code.
     * @param date The date of the flight.
     * @return A list of flights matching the search criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        // Implementation logic
    }
}

class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    // Getters and setters for private fields

    public boolean addStopover(Stopover stop, Date now) {
        // Implementation logic
    }

    public boolean removeStopover(Stopover stop, Date now) {
        // Implementation logic
    }

    public List<Reservation> getConfirmedReservations() {
        // Implementation logic
    }
}

class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    // Getters and setters for private fields
}

class Airport {
    private String id;
    private List<City> servesForCities;

    // Getters and setters for private fields

    public void addCity(City c) {
        servesForCities.add(c);
    }
}

class City {
}

class Customer {
    private List<Booking> bookings;

    // Getters and setters for private fields

    /**
     * Add a booking for passengers on a flight.
     * @param f The flight to book.
     * @param now The current date and time.
     * @param listOfPassengerNames List of passenger names for the booking.
     * @return True if the booking is successful; otherwise, false.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        // Implementation logic
    }

    /**
     * Confirm a reservation.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current date and time.
     * @return True if the reservation is successfully confirmed; otherwise, false.
     */
    public boolean confirm(String reservationID, Date now) {
        // Implementation logic
    }

    /**
     * Cancel a reservation.
     * @param reservationID The ID of the reservation to cancel.
     * @param now The current date and time.
     * @return True if the reservation is successfully canceled; otherwise, false.
     */
    public boolean cancel(String reservationID, Date now) {
        // Implementation logic
    }
}

class Passenger {
    private String name;

    // Getters and setters for private fields
}

class Booking {
    private Customer customer;
    private List<Reservation> reservations;

    // Getters and setters for private fields

    public boolean createReservation(Flight f, String passenger, Date now) {
        // Implementation logic
    }
}

enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    // Getters and setters for private fields
}