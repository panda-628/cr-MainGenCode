import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat;

class Airport {
    private String id;
    private String city;

public Airport() {
    }
    public Airport(String id, String city) {
        this.id = id;
        this.city = city;
    }

    public String getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private String status; // "pending", "confirmed", "canceled"

public Reservation() {
        this.status = "pending";
    }
    public Reservation(String id, Flight flight, String passengerName) {
        this.id = id;
        this.flight = flight;
        this.passengerName = passengerName;
        this.status = "pending";
    }

    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getStatus() {
        return status;
    }

    public void confirm() {
        this.status = "confirmed";
    }

    public void cancel() {
        this.status = "canceled";
    }
}

class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private Date departureTime;
    private Date arrivalTime;
    private String status; // "open", "closed"
    private List<Reservation> reservations;
    private List<Stopover> stopovers;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport,
                  Date departureTime, Date arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = "open";
        this.reservations = new ArrayList<>();
        this.stopovers = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Publish a flight for booking if the flight details are valid.
     * @return true if the flight is successfully published; false otherwise.
     */
    public boolean publishFlight() {
        if (!"open".equals(this.status)) {
            return false;
        }
        if (departureTime.after(arrivalTime) || departureAirport.getId().equals(arrivalAirport.getId())) {
            return false;
        }
        this.status = "open";
        return true;
    }

    /**
     * Add a stopover to the flight.
     * @param stopover the stopover to add
     * @return true if the stopover is successfully added; false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (stopover.getDepartureTime().after(departureTime) &&
            stopover.getArrivalTime().before(arrivalTime)) {
            this.stopovers.add(stopover);
            return true;
        }
        return false;
    }

    /**
     * Close an open flight and cancel confirmed reservations.
     * @return true if the flight is successfully closed; false otherwise.
     */
    public boolean closeFlight() {
        if (!"open".equals(this.status)) {
            return false;
        }
        this.status = "closed";
        for (Reservation reservation : reservations) {
            if ("confirmed".equals(reservation.getStatus())) {
                reservation.cancel();
            }
        }
        return true;
    }

    /**
     * Create a new reservation for a passenger.
     * @param passengerName the name of the passenger
     * @return the newly created reservation
     */
    public Reservation createReservation(String passengerName) {
        String reservationId = "R" + (reservations.size() + 1); // Simple ID generation
        Reservation reservation = new Reservation(reservationId, this, passengerName);
        reservations.add(reservation);
        return reservation;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}

class Customer {
    private List<Reservation> bookings;

    public Customer() {
        this.bookings = new ArrayList<>();
    }

    /**
     * Create a booking for passengers on a flight.
     * @param flight the flight to book
     * @param passengerNames list of passenger names
     * @return true if the booking is successfully created; false otherwise.
     */
    public boolean createBooking(Flight flight, List<String> passengerNames) {
        if (!"open".equals(flight.getStatus())) {
            return false;
        }
        for (String name : passengerNames) {
            for (Reservation reservation : flight.getReservations()) {
                if (reservation.getPassengerName().equals(name)) {
                    return false; // Duplicate passenger
                }
            }
        }
        for (String name : passengerNames) {
            Reservation reservation = flight.createReservation(name);
            bookings.add(reservation);
        }
        return true;
    }

    /**
     * Retrieve all confirmed reservation IDs for a specific flight.
     * @param flight the flight to check for reservations
     * @return a list of confirmed reservation IDs or null if none exist.
     */
    public List<String> retrieveConfirmedReservations(Flight flight) {
        if (!"open".equals(flight.getStatus())) {
            return null;
        }
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation reservation : flight.getReservations()) {
            if ("confirmed".equals(reservation.getStatus())) {
                confirmedIds.add(reservation.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }
}

class Stopover {
    private Airport airport;
    private Date departureTime;
    private Date arrivalTime;

public Stopover() {
    }
    public Stopover(Airport airport, Date departureTime, Date arrivalTime) {
        this.airport = airport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public Airport getAirport() {
        return airport;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:28:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
