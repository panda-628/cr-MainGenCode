package com.example.airline management;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

 interface ReservationStatus {
    enum {
        PENDING,
        CONFIRMED,
        CANCELED
    };
}

class Airline {
    private final List<Flight> flights;

    public Airline() {
        this.flights = new ArrayList<>();
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    public Flight getFlight(String id) {
        return flights.stream().filter(f -> f.getId().equals(id)).findFirst();
    }

    public boolean publishFlight(Flight flight, Date now) {
        // Validate flight
        if (!flight.isOpenForBooking() || 
            flight.getDepartureTime() >= now ||
            flight.getArrivalTime() <= now ||
            flight.getDepartureAirport() == flight.getArrivalAirport()) {
            return false;
        }

        return true;
    }

    public boolean closeFlight(String flightId, Date now) {
        Flight flight = getFlight(flightId);
        if (flight == null || !flight.isOpenForBooking()) {
            return false;
        }
        flight.setOpenForBooking(false);
        return true;
    }
}

class Flight {
    private final String id;
    private final boolean openForBooking;
    private final Date departureTime;
    private final Date arrivalTime;
    private final Airport departureAirport;
    private final Airport arrivalAirport;
    private final List<Stopover> stopovers;
    private final List<Reservation> reservations;

    public Flight(String id, boolean openForBooking, Date departureTime, Date arrivalTime,
                Airport departureAirport, Airport arrivalAirport, List<Stopover> stopovers,
                List<Reservation> reservations) {
        this.id = id;
        this.openForBooking = openForBooking;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = stopovers;
        this.reservations = reservations;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public void setDepartureAirport(Airport departureAirport) {
        this.departureAirport = departureAirport;
    }

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(Airport arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void getStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void createReservation(String passengerName, Date now) {
        if (!openForBooking || 
                departureTime >= now ||
                arrivalTime <= now) {
            return false;
        }

        // Create new reservation
        Reservation newRes = new Reservation();
        newRes.setId(GenerateId());
        newRes.setFlight(flight);
        newRes.setPassenger(passenger);
        newRes.setStatus(RESERVATION_STATUS_PENDING);
        newRes.setNow(now);

        reservations.add(newRes);
        return true;
    }

    public void confirmReservation(String passengerName, Date now) {
        Flight currentFlight = getReservations()[0].getFlight();
        if (!currentFlight.isOpenForBooking() || 
                currentFlight.getDepartureTime() >= now ||
                currentFlight.getArrivalTime() <= now) {
            return false;
        }

        for (Reservation res : getReservations()) {
            if (res.getStatus() != ReservationStatus.PENDING) {
                continue;
            }
            res.setStatus(RESERVATION_STATUS CONFIRMED);
            res.setNow(now);
            return true;
        }
        return false;
    }

    public void cancelReservation(String passengerName, Date now) {
        Flight currentFlight = getReservations()[0].getFlight();
        if (!currentFlight.isOpenForBooking() || 
                currentFlight.getDepartureTime() >= now ||
                currentFlight.getArrivalTime() <= now) {
            return false;
        }

        for (Reservation res : getReservations()) {
            if (res.getStatus() != ReservationStatus.PENDING) {
                continue;
            }
            res.setStatus(RESERVATION_STATUS CANCELED);
            res.setNow(now);
            return true;
        }
        return false;
    }

    public boolean isClosed() {
        return !openForBooking;
    }

    public void close() {
        if (isOpenForBooking) {
            openForBooking = false;
            for (Reservation res : getReservations()) {
                cancelReservation(res.getPassenger().getName(), Date.now());
            }
            return true;
        }
        return false;
    }

    public Flight getFlight(String flightId) {
        return getFlight(flightId);
    }
}

class Stopover {
    private final String departureTime;
    private final String arrivalTime;
    private final String airport;

    public Stopover(String departureTime, String arrivalTime, String airport) {
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.airport = airport;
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

    public String getAirport() {
        return airport;
    }

    public void setAirport(String airport) {
        this.airport = airport;
    }

    public List<Flight> getFlights() {
        return this.airport.getFlights();
    }

    public void addFlight(Airport airport) {
        this.airport = airport;
    }

    public void removeFlight(Airport airport) {
        this.airport = airport;
    }
}

class Airport {
    private final String id;
    private final List<City> cities;

    public Airport(String id, List<City> cities) {
        this.id = id;
        this.cities = cities;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<City> getCities() {
        return cities;
    }

    public void addCity(City city) {
        cities.add(city);
    }

    public void removeCity(City city) {
        cities.remove(city);
    }

    public void getFlights() {
        return this.getFlights();
    }

    public void addFlight(Airport airport) {
        getFlights().add(Flight(flightId, openForBooking, departureTime, arrivalTime,
                                departureAirport, arrivalAirport, stopovers, reservations));
    }

    public void removeFlight(Airport airport) {
        getFlights().remove(Flight(flightId, openForBooking, departureTime, arrivalTime,
                                departureAirport, arrivalAirport, stopovers, reservations));
    }
}

// ... (remaining classes)