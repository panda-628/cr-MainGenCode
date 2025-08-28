import java.time.LocalDateTime;
import java.util.*;

/**
 * Represents an Airport with unique ID and serves multiple cities.
 */
 class Airport {
    private String id;
    private String name;
    private List<City> cities;

public Airport() {
        this.cities = new ArrayList<>();
    }
    public Airport(String id, String name) {
        this.id = id;
        this.name = name;
        this.cities = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<City> getCities() {
        return cities;
    }

    public void setCities(List<City> cities) {
        this.cities = cities;
    }

    // Method to add a city to the airport
    public void addCity(City city) {
        if (!cities.contains(city)) {
            cities.add(city);
        }
    }
}

/**
 * Represents a City served by one or more airports.
 */
 class City {
    private String name;

public City() {
    }
    public City(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a Passenger with a name.
 */
 class Passenger {
    private String name;

public Passenger() {
    }
    public Passenger(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a Reservation with a unique ID and status.
 */
 class Reservation {
    private String id;
    private Passenger passenger;
    private Flight flight;
    private boolean isConfirmed;

public Reservation() {
        this.isConfirmed = false;
    }
    public Reservation(String id, Passenger passenger, Flight flight) {
        this.id = id;
        this.passenger = passenger;
        this.flight = flight;
        this.isConfirmed = false;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setConfirmed(boolean confirmed) {
        isConfirmed = confirmed;
    }
}

/**
 * Represents a Flight with unique ID, departure and arrival airports, departure and arrival times.
 */
 class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Reservation> reservations;
    private List<Stopover> stopovers;
    private boolean isOpen;

public Flight() {
        this.reservations = new ArrayList<>();
        this.stopovers = new ArrayList<>();
        this.isOpen = true;
    }
    public Flight(String id, Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.reservations = new ArrayList<>();
        this.stopovers = new ArrayList<>();
        this.isOpen = true;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    /**
     * Publish a flight for booking.
     * @param airline The airline offering the flight.
     * @return true if the flight is successfully published, false otherwise.
     */
    public boolean publishForBooking(Airline airline) {
        if (!isOpen) return false;
        if (departureTime.isBefore(LocalDateTime.now()) || arrivalTime.isBefore(departureTime)) return false;
        if (departureAirport.getId().equals(arrivalAirport.getId())) return false;
        return airline.addFlight(this);
    }

    /**
     * Create a booking for passengers on a flight.
     * @param airline The airline offering the flight.
     * @param customerName The name of the customer.
     * @param passengerNames A list of passenger names.
     * @return true if the booking is successfully created, false otherwise.
     */
    public boolean createBooking(Airline airline, String customerName, List<String> passengerNames) {
        if (!isOpen || LocalDateTime.now().isAfter(departureTime)) return false;
        if (passengerNames.stream().distinct().count() != passengerNames.size()) return false;

        Passenger customer = new Passenger(customerName);
        List<Reservation> newReservations = new ArrayList<>();
        for (String passengerName : passengerNames) {
            Passenger passenger = new Passenger(passengerName);
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), passenger, this);
            newReservations.add(reservation);
            passenger.getReservations().add(reservation);
        }
        customer.getReservations().addAll(newReservations);
        airline.addPassenger(customer);
        reservations.addAll(newReservations);
        return true;
    }

    /**
     * Confirm or cancel an existing reservation in a booking.
     * @param airline The airline offering the flight.
     * @param reservationId The ID of the reservation to confirm or cancel.
     * @param confirm Whether to confirm or cancel the reservation.
     * @return true if the reservation is successfully confirmed or canceled, false otherwise.
     */
    public boolean confirmOrCancelReservation(Airline airline, String reservationId, boolean confirm) {
        if (!isOpen || LocalDateTime.now().isAfter(departureTime)) return false;
        Reservation reservation = reservations.stream().filter(r -> r.getId().equals(reservationId)).findFirst().orElse(null);
        if (reservation == null) return false;
        reservation.setConfirmed(confirm);
        return true;
    }

    /**
     * Close an open flight.
     * @param airline The airline offering the flight.
     * @return true if the flight is successfully closed, false otherwise.
     */
    public boolean closeFlight(Airline airline) {
        if (!isOpen) return false;
        for (Reservation reservation : reservations) {
            if (reservation.isConfirmed()) {
                airline.cancelReservation(reservation);
            }
        }
        isOpen = false;
        return true;
    }

    /**
     * Retrieve all confirmed reservations for a specific flight.
     * @param airline The airline offering the flight.
     * @return An array of confirmed reservation IDs, or null if none exist.
     */
    public String[] getConfirmedReservations(Airline airline) {
        if (!isOpen) return null;
        List<String> confirmedReservations = reservations.stream()
                .filter(Reservation::isConfirmed)
                .map(Reservation::getId)
                .collect(Collectors.toList());
        return confirmedReservations.toArray(new String[0]);
    }

    /**
     * Add or delete a stopover on a flight.
     * @param airline The airline offering the flight.
     * @param stopoverDetails A list of stopover details including airport ID, departure time, and arrival time.
     * @param add Whether to add or delete the stopover.
     * @return true if the stopover is successfully added or deleted, false otherwise.
     */
    public boolean addOrDeleteStopover(Airline airline, List<String> stopoverDetails, boolean add) {
        if (!isOpen) return false;
        LocalDateTime currentDepartureTime = departureTime;
        LocalDateTime currentArrivalTime = arrivalTime;
        for (String detail : stopoverDetails) {
            String[] parts = detail.split(",");
            String airportId = parts[0];
            LocalDateTime departureTime = LocalDateTime.parse(parts[1]);
            LocalDateTime arrivalTime = LocalDateTime.parse(parts[2]);
            if (departureTime.isBefore(currentArrivalTime) || arrivalTime.isBefore(departureTime)) return false;
            if (!airline.hasAirport(airportId)) return false;
            if (add) {
                stopovers.add(new Stopover(airportId, departureTime, arrivalTime));
                currentDepartureTime = arrivalTime;
            } else {
                stopovers.removeIf(stopover -> stopover.getAirportId().equals(airportId));
                currentArrivalTime = departureTime;
            }
        }
        this.departureTime = currentDepartureTime;
        this.arrivalTime = currentArrivalTime;
        return true;
    }
}

/**
 * Represents a Stopover on a flight with departure and arrival times.
 */
 class Stopover {
    private String airportId;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

public Stopover() {
    }
    public Stopover(String airportId, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.airportId = airportId;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    // Getters and Setters
    public String getAirportId() {
        return airportId;
    }

    public void setAirportId(String airportId) {
        this.airportId = airportId;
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
}

/**
 * Represents an Airline with a list of flights and passengers.
 */
 class Airline {
    private List<Flight> flights;
    private List<Passenger> passengers;

    public Airline() {
        this.flights = new ArrayList<>();
        this.passengers = new ArrayList<>();
    }

    // Getters and Setters
    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }

    public void setPassengers(List<Passenger> passengers) {
        this.passengers = passengers;
    }

    // Helper methods
    public boolean addFlight(Flight flight) {
        return flights.add(flight);
    }

    public boolean removeFlight(Flight flight) {
        return flights.remove(flight);
    }

    public boolean addPassenger(Passenger passenger) {
        return passengers.add(passenger);
    }

    public boolean removePassenger(Passenger passenger) {
        return passengers.remove(passenger);
    }

    public boolean hasAirport(String airportId) {
        for (Passenger passenger : passengers) {
            for (Reservation reservation : passenger.getReservations()) {
                if (reservation.getFlight().getDepartureAirport().getId().equals(airportId) || reservation.getFlight().getArrivalAirport().getId().equals(airportId)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean cancelReservation(Reservation reservation) {
        return reservation.getFlight().getReservations().remove(reservation) && reservation.getPassenger().getReservations().remove(reservation);
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:59:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample8\src\FJC.java:259: 错误: 找不到符号
            passenger.getReservations().add(reservation);
                     ^
  符号:   方法 getReservations()
  位置: 类型为Passenger的变量 passenger
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample8\src\FJC.java:261: 错误: 找不到符号
        customer.getReservations().addAll(newReservations);
                ^
  符号:   方法 getReservations()
  位置: 类型为Passenger的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample8\src\FJC.java:308: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample8\src\FJC.java:432: 错误: 找不到符号
            for (Reservation reservation : passenger.getReservations()) {
                                                    ^
  符号:   方法 getReservations()
  位置: 类型为Passenger的变量 passenger
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample8\src\FJC.java:442: 错误: 找不到符号
        return reservation.getFlight().getReservations().remove(reservation) && reservation.getPassenger().getReservations().remove(reservation);
                                                                                                          ^
  符号:   方法 getReservations()
  位置: 类 Passenger
5 个错误
=== END COMPILE LOG ===*/
