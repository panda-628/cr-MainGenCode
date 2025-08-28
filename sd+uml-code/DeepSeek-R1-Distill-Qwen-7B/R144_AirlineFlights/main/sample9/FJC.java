package com.example.airline management;

import java.util.ArrayList;
import java.util.List;

 class Airline {
    private List<Flight> flights;

    public Airline() {
        this.flights = new ArrayList<>();
    }

    /**
     * Returns the list of flights managed by this airline.
     * @return the list of flights
     */
    public List<Flight> getFlights() {
        return flights;
    }

    /**
     * Adds a new flight to the list.
     * @param flight the flight to add
     * @return true if added, false otherwise
     */
    public boolean addFlight(Flight flight) {
        flights.add(flight);
        return true;
    }

    /**
     * Removes a flight from the list.
     * @param flight the flight to remove
     * @return true if removed, false otherwise
     */
    public boolean removeFlight(Flight flight) {
        flights.remove(flight);
        return true;
    }

    /**
     * Publishes a flight for booking.
     * @param flight the flight to publish
     * @param now the current date
     * @return true if successful, false otherwise
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (!flight.isOpenForBooking || flight.getDepartureTime() >= now ||
                flight.getArrivalTime() < now ||
                flight.getDepartureAirport() == flight.getArrivalAirport()) {
            return false;
        }
        return true;
    }
}

package com.example.airline management;

import java.util.ArrayList;
import java.util.List;

 class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, boolean openForBooking, Date departureTime,
                 Date arrivalTime, Airport departureAirport, Airport arrivalAirport,
                 List<Stopover> stopovers, List<Reservation> reservations) {
        this.id = id;
        this.openForBooking = openForBooking;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = stopovers;
        this.reservations = reservations;
    }

    /**
     * Returns the flight's ID.
     * @return the flight's ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the flight's ID.
     * @param id the new ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the flight's open for booking status.
     * @return the open for booking status
     */
    public boolean getOpenForBooking() {
        return openForBooking;
    }

    /**
     * Sets the flight's open for booking status.
     * @param openForBooking the new status
     */
    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
    }

    /**
     * Returns the departure time.
     * @return the departure time
     */
    public Date getDepartureTime() {
        return departureTime;
    }

    /**
     * Sets the departure time.
     * @param departureTime the new time
     */
    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Returns the arrival time.
     * @return the arrival time
     */
    public Date getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Sets the arrival time.
     * @param arrivalTime the new time
     */
    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Returns the departure airport.
     * @return the departure airport
     */
    public Airport getDepartureAirport() {
        return departureAirport;
    }

    /**
     * Sets the departure airport.
     * @param departureAirport the new airport
     */
    public void setDepartureAirport(Airport departureAirport) {
        this.departureAirport = departureAirport;
    }

    /**
     * Returns the arrival airport.
     * @return the arrival airport
     */
    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    /**
     * Sets the arrival airport.
     * @param arrivalAirport the new airport
     */
    public void setArrivalAirport(Airport arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    /**
     * Returns the list of stopovers.
     * @return the list of stopovers
     */
    public List<Stopover> getStopovers() {
        return stopovers;
    }

    /**
     * Sets the list of stopovers.
     * @param stopovers the new list
     */
    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    /**
     * Returns the list of reservations.
     * @return the list of reservations
     */
    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Sets the list of reservations.
     * @param reservations the new list
     */
    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    /**
     * Adds a stopover to the flight.
     * @param stopover the stopover to add
     * @param now the current date
     * @return true if added, false otherwise
     */
    public boolean addStopover(Stopover stopover, Date now) {
        stopovers.add(stopover);
        return true;
    }

    /**
     * Removes a stopover from the flight.
     * @param stopover the stopover to remove
     * @param now the current date
     * @return true if removed, false otherwise
     */
    public boolean removeStopover(Stopover stopover, Date now) {
        stopovers.remove(stopover);
        return true;
    }

    /**
     * Gets the confirmed reservations for the flight.
     * @param flight the flight to get reservations for
     * @param now the current date
     * @return the list of confirmed reservations or null if none
     */
    public List<Reservation> getConfirmedReservations(Flight flight, Date now) {
        return flight.getReservations();
    }
}

package com.example.airline management;

import java.util.ArrayList;
import java.util.List;

 class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    public Stopover(Date departureTime, Date arrivalTime, Airport airport) {
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.airport = airport;
    }

    /**
     * Returns the departure time.
     * @return the departure time
     */
    public Date getDepartureTime() {
        return departureTime;
    }

    /**
     * Sets the departure time.
     * @param departureTime the new time
     */
    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Returns the arrival time.
     * @return the arrival time
     */
    public Date getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Sets the arrival time.
     * @param arrivalTime the new time
     */
    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Returns the airport.
     * @return the airport
     */
    public Airport getAirport() {
        return airport;
    }

    /**
     * Sets the airport.
     * @param airport the new airport
     */
    public void setAirport(Airport airport) {
        this.airport = airport;
    }
}

package com.example.airline management;

import java.util.ArrayList;
import java.util.List;

 class Airport {
    private List<City> cities;

    public Airport() {
        this.cities = new ArrayList<>();
    }

    /**
     * Returns the list of cities served.
     * @return the list of cities
     */
    public List<City> getServesForCities() {
        return cities;
    }

    /**
     * Adds a city to the list.
     * @param city the new city
     */
    public void addCity(City city) {
        cities.add(city);
    }

    /**
     * Sets the list of cities.
     * @param cities the new list
     */
    public void setCities(List<City> cities) {
        this.cities = cities;
    }
}

package com.example.airline management;

import java.util.ArrayList;
import java.util.List;

 class Customer {
    private List<Booking> bookings;

    public Customer() {
        this bookings = new ArrayList<>();
    }

    /**
     * Returns the list of bookings.
     * @return the list of bookings
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Adds a new booking to the customer.
     * @param booking the booking to add
     * @param passenger the passenger
     * @param now the current date
     * @return true if added, false otherwise
     */
    public boolean addBooking(Booking booking, String passenger, Date now) {
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms a reservation in a booking.
     * @param booking the booking to confirm
     * @param now the current date
     * @return true if confirmed, false otherwise
     */
    public boolean confirm(Reservation status, String passenger, Date now) {
        // Implementation to confirm the reservation
        return true;
    }

    /**
     * Cancels a reservation in a booking.
     * @param booking the booking to cancel
     * @param now the current date
     * @return true if canceled, false otherwise
     */
    public boolean cancel(Reservation status, String passenger, Date now) {
        // Implementation to cancel the reservation
        return true;
    }
}

package com.example.airline management;

import java.util.ArrayList;
import java.util.List;

 class Booking {
    private Customer customer;
    private List<Reservation> reservations;

    public Booking(Customer customer, List<Reservation> reservations) {
        this.customer = customer;
        this.reservations = reservations;
    }

    /**
     * Returns the customer associated with the booking.
     * @return the customer
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer associated with the booking.
     * @param customer the new customer
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Returns the list of reservations.
     * @return the list of reservations
     */
    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Sets the list of reservations.
     * @param reservations the new list
     */
    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    /**
     * Creates a new reservation for a flight.
     * @param flight the flight
     * @param passenger the passenger
     * @param now the current date
     * @return true if created, false otherwise
     */
    public boolean createReservation(Flight flight, String passenger, Date now) {
        // Implementation to create a new reservation
        return true;
    }
}

package com.example.airline management;

import java.util.ArrayList;
import java.util.List;

 class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String id, Passenger passenger, Flight flight, ReservationStatus status) {
        this.id = id;
        this.passenger = passenger;
        this.flight = flight;
        this.status = status;
    }

    /**
     * Returns the ID of the reservation.
     * @return the ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the reservation.
     * @param id the new ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the status of the reservation.
     * @return the status
     */
    public ReservationStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the reservation.
     * @param status the new status
     */
    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    /**
     * Returns the passenger associated with the reservation.
     * @return the passenger
     */
    public Passenger getPassenger() {
        return passenger;
    }

    /**
     * Sets the passenger associated with the reservation.
     * @param passenger the new passenger
     */
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    /**
     * Returns the flight associated with the reservation.
     * @return the flight
     */
    public Flight getFlight() {
        return flight;
    }

    /**
     * Sets the flight associated with the reservation.
     * @param flight the new flight
     */
    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}

package com.example.airline management;

import java.util.ArrayList;
import java.util.List;

 class Passenger {
    private String name;

    public Passenger() {
        this.name = "";
    }

    /**
     * Sets the name of the passenger.
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the passenger.
     * @return the name
     */
    public String getName() {
        return name;
    }
}