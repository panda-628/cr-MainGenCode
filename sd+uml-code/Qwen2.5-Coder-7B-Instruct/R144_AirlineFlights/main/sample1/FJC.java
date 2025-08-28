import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * An airline that manages its flights and bookings.
 */
 class Airline {
  private List<Flight> flights = new ArrayList<>();

  /**
   * Adds a flight to the airline's list.
   * @param f The flight to add.
   */
  public void addFlight(Flight f) {
    flights.add(f);
  }

  /**
   * Removes a flight from the airline's list.
   * @param f The flight to remove.
   */
  public void removeFlight(Flight f) {
    flights.remove(f);
  }

  /**
   * Publishes a flight if it meets the criteria.
   * @param f The flight to publish.
   * @param now The current date and time.
   * @return true if the flight is published successfully, false otherwise.
   */
  public boolean publishFlight(Flight f, Date now) {
    if (f.getDepartureTime().before(now) || f.getArrivalTime().before(f.getDepartureTime())) {
      return false;
    }
    if (f.getDepartureAirport().getId().equals(f.getArrialAirport().getId())) {
      return false;
    }
    if (f.isOpenForBooking()) {
      f.setOpenForBooking(false);
      return true;
    }
    return false;
  }

  /**
   * Closes a flight if it is open.
   * @param flightId The ID of the flight to close.
   * @param now The current date and time.
   * @return true if the flight is closed successfully, false otherwise.
   */
  public boolean closeFlight(String flightId, Date now) {
    for (Flight f : flights) {
      if (f.getId().equals(flightId) && f.isOpenForBooking()) {
        f.setOpenForBooking(false);
        for (Reservation r : f.getReservations()) {
          if (r.getStatus() == ReservationStatus.CONFIRMED) {
            r.setStatus(ReservationStatus.CANCELED);
          }
        }
        return true;
      }
    }
    return false;
  }

  /**
   * Searches for flights based on origin, destination, and date.
   * @param origin The origin city.
   * @param dest The destination city.
   * @param date The date of the flight.
   * @return A list of flights matching the criteria.
   */
  public List<Flight> searchFlights(String origin, String dest, Date date) {
    List<Flight> result = new ArrayList<>();
    for (Flight f : flights) {
      if (f.getDepartureAirport().getServesForCities().contains(origin)
          && f.getArrialAirport().getServesForCities().contains(dest)
          && f.getDepartureTime().equals(date)) {
        result.add(f);
      }
    }
    return result;
  }

  /**
   * Gets the list of flights managed by the airline.
   * @return The list of flights.
   */
  public List<Flight> getFlights() {
    return Collections.unmodifiableList(flights);
  }
}

/**
 * A flight with a unique ID, departure and arrival times, and airports.
 */
 class Flight {
  private String id;
  private boolean openForBooking = true;
  private Date departureTime;
  private Date arrivalTime;
  private Airport departureAirport;
  private Airport arrialAirport;
  private List<Stopover> stopovers = new ArrayList<>();
  private List<Reservation> reservations = new ArrayList<>();

  /**
   * Gets the ID of the flight.
   * @return The ID of the flight.
   */
  public String getId() {
    return id;
  }

  /**
   * Sets the ID of the flight.
   * @param id The ID of the flight.
   */
  public void setId(String id) {
    this.id = id;
  }

  /**
   * Gets the departure time of the flight.
   * @return The departure time of the flight.
   */
  public Date getDepartureTime() {
    return departureTime;
  }

  /**
   * Sets the departure time of the flight.
   * @param t The departure time of the flight.
   */
  public void setDepartureTime(Date t) {
    this.departureTime = t;
  }

  /**
   * Gets the arrival time of the flight.
   * @return The arrival time of the flight.
   */
  public Date getArrivalTime() {
    return arrivalTime;
  }

  /**
   * Sets the arrival time of the flight.
   * @param t The arrival time of the flight.
   */
  public void setArrivalTime(Date t) {
    this.arrivalTime = t;
  }

  /**
   * Gets the departure airport of the flight.
   * @return The departure airport of the flight.
   */
  public Airport getDepartureAirport() {
    return departureAirport;
  }

  /**
   * Sets the departure airport of the flight.
   * @param D The departure airport of the flight.
   */
  public void setDepartureAirport(Airport D) {
    this.departureAirport = D;
  }

  /**
   * Gets the arrival airport of the flight.
   * @return The arrival airport of the flight.
   */
  public Airport getArrialAirport() {
    return arrialAirport;
  }

  /**
   * Sets the arrival airport of the flight.
   * @param A The arrival airport of the flight.
   */
  public void setArrialAirport(Airport A) {
    this.arrialAirport = A;
  }

  /**
   * Gets the list of stopovers on the flight.
   * @return The list of stopovers on the flight.
   */
  public List<Stopover> getStopovers() {
    return Collections.unmodifiableList(stopovers);
  }

  /**
   * Gets the list of reservations on the flight.
   * @return The list of reservations on the flight.
   */
  public List<Reservation> getReservations() {
    return Collections.unmodifiableList(reservations);
  }

  /**
   * Adds a stopover to the flight.
   * @param stop The stopover to add.
   * @param now The current date and time.
   * @return true if the stopover is added successfully, false otherwise.
   */
  public boolean addStopover(Stopover stop, Date now) {
    // Implementation logic here
    return false;
  }

  /**
   * Removes a stopover from the flight.
   * @param stop The stopover to remove.
   * @param now The current date and time.
   * @return true if the stopover is removed successfully, false otherwise.
   */
  public boolean removeStopover(Stopover stop, Date now) {
    // Implementation logic here
    return false;
  }

  /**
   * Gets all confirmed reservations for the flight.
   * @return A list of confirmed reservations.
   */
  public List<Reservation> getConfirmedReservations() {
    List<Reservation> result = new ArrayList<>();
    for (Reservation r : reservations) {
      if (r.getStatus() == ReservationStatus.CONFIRMED) {
        result.add(r);
      }
    }
    return result;
  }

  /**
   * Checks if the flight is open for booking.
   * @return true if the flight is open for booking, false otherwise.
   */
  public boolean isOpenForBooking() {
    return openForBooking;
  }

  /**
   * Sets the booking status of the flight.
   * @param openForBooking The booking status of the flight.
   */
  public void setOpenForBooking(boolean openForBooking) {
    this.openForBooking = openForBooking;
  }
}

/**
 * A stopover on a flight with departure and arrival times and an airport.
 */
 class Stopover {
  private Date departureTime;
  private Date arrivalTime;
  private Airport airport;

  /**
   * Gets the departure time of the stopover.
   * @return The departure time of the stopover.
   */
  public Date getDepartureTime() {
    return departureTime;
  }

  /**
   * Sets the departure time of the stopover.
   * @param d The departure time of the stopover.
   */
  public void setDepartureTime(Date d) {
    this.departureTime = d;
  }

  /**
   * Gets the arrival time of the stopover.
   * @return The arrival time of the stopover.
   */
  public Date getArrivalTime() {
    return arrivalTime;
  }

  /**
   * Sets the arrival time of the stopover.
   * @param d The arrival time of the stopover.
   */
  public void setArrivalTime(Date d) {
    this.arrivalTime = d;
  }

  /**
   * Gets the airport of the stopover.
   * @return The airport of the stopover.
   */
  public Airport getAirport() {
    return airport;
  }

  /**
   * Sets the airport of the stopover.
   * @param a The airport of the stopover.
   */
  public void setAirport(Airport a) {
    this.airport = a;
  }
}

/**
 * An airport with a unique ID and a list of cities it serves.
 */
 class Airport {
  private String id;
  private List<City> servesForCities = new ArrayList<>();

  /**
   * Gets the ID of the airport.
   * @return The ID of the airport.
   */
  public String getId() {
    return id;
  }

  /**
   * Sets the ID of the airport.
   * @param id The ID of the airport.
   */
  public void setId(String id) {
    this.id = id;
  }

  /**
   * Gets the list of cities served by the airport.
   * @return The list of cities served by the airport.
   */
  public List<City> getCities() {
    return Collections.unmodifiableList(servesForCities);
  }

  /**
   * Adds a city to the list of cities served by the airport.
   * @param c The city to add.
   */
  public void addCity(City c) {
    servesForCities.add(c);
  }
}

/**
 * A city served by one or more airports.
 */
 class City {
  // No specific methods needed as it only contains basic properties.
}

/**
 * A customer who can make bookings.
 */
 class Customer {
  private List<Booking> bookings = new ArrayList<>();

  /**
   * Gets the list of bookings made by the customer.
   * @return The list of bookings made by the customer.
   */
  public List<Booking> getBookings() {
    return Collections.unmodifiableList(bookings);
  }

  /**
   * Adds a booking for a customer.
   * @param f The flight for the booking.
   * @param now The current date and time.
   * @param listOfPassengerNames The list of passenger names.
   * @return true if the booking is added successfully, false otherwise.
   */
  public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
    // Implementation logic here
    return false;
  }

  /**
   * Confirms a reservation.
   * @param reservationID The ID of the reservation to confirm.
   * @param now The current date and time.
   * @return true if the reservation is confirmed successfully, false otherwise.
   */
  public boolean confirm(String reservationID, Date now) {
    // Implementation logic here
    return false;
  }

  /**
   * Cancels a reservation.
   * @param reservationID The ID of the reservation to cancel.
   * @param now The current date and time.
   * @return true if the reservation is canceled successfully, false otherwise.
   */
  public boolean cancel(String reservationID, Date now) {
    // Implementation logic here
    return false;
  }
}

/**
 * A passenger with a name.
 */
 class Passenger {
  private String name;

  /**
   * Gets the name of the passenger.
   * @return The name of the passenger.
   */
  public String getName() {
    return name;
  }
}

/**
 * A booking made by a customer for one or more flights.
 */
 class Booking {
  private Customer customer;
  private List<Reservation> reservations = new ArrayList<>();

  /**
   * Gets the list of reservations in the booking.
   * @return The list of reservations in the booking.
   */
  public List<Reservation> getReservations() {
    return Collections.unmodifiableList(reservations);
  }

  /**
   * Creates a reservation for a passenger.
   * @param f The flight for the reservation.
   * @param passenger The name of the passenger.
   * @param now The current date and time.
   * @return true if the reservation is created successfully, false otherwise.
   */
  public boolean createReservation(Flight f, String passenger, Date now) {
    // Implementation logic here
    return false;
  }
}

/**
 * A reservation for a passenger on a flight.
 */
 class Reservation {
  private String id;
  private ReservationStatus status = ReservationStatus.PENDING;
  private Passenger passenger;
  private Flight flight;

  /**
   * Gets the ID of the reservation.
   * @return The ID of the reservation.
   */
  public String getId() {
    return id;
  }

  /**
   * Gets the status of the reservation.
   * @return The status of the reservation.
   */
  public ReservationStatus getStatus() {
    return status;
  }

  /**
   * Sets the status of the reservation.
   * @param s The status of the reservation.
   */
  public void setStatus(ReservationStatus s) {
    this.status = s;
  }

  /**
   * Gets the passenger associated with the reservation.
   * @return The passenger associated with the reservation.
   */
  public Passenger getPassenger() {
    return passenger;
  }

  /**
   * Gets the flight associated with the reservation.
   * @return The flight associated with the reservation.
   */
  public Flight getFlight() {
    return flight;
  }
}

/**
 * Enumeration of reservation statuses.
 */
enum ReservationStatus {
  PENDING,
  CONFIRMED,
  CANCELED
}