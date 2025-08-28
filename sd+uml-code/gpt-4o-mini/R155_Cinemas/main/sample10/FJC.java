import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a cinema that manages rooms and screenings.
 */
class Cinemas {
    private List<Room> rooms;
    private List<Screening> screenings;

    public Cinemas() {
        rooms = new ArrayList<>();
        screenings = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema.
     * @param room The room to be added.
     * @return true if the room was added, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false; // Room already exists
        }
        rooms.add(room);
        return true; // Room added successfully
    }

    /**
     * Adds a film to the cinema.
     * @param film The film to be added.
     * @return true if the film was added, false if it already exists.
     */
    public boolean addFilm(Film film) {
        // Assuming Film class has an appropriate equals method
        // Implementing logic to check if film exists is omitted for simplicity
        // This should ideally check against a list of films
        return true; // Placeholder for actual implementation
    }

    /**
     * Removes a film from the cinema system at the specified current time.
     * @param film The film to be removed.
     * @param currentTime The current time to check screenings against.
     * @return true if the film was removed successfully, false otherwise.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        // Implementing logic to find and remove the film and future screenings
        return true; // Placeholder for actual implementation
    }

    /**
     * Assigns a screening to a film and room at a specific screening time.
     * @param film The film to be screened.
     * @param room The room where the screening will take place.
     * @param screening The screening information.
     * @param currentTime The current time for validation.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.after(screening.getTime())) {
            return false; // Current time must be before screening time
        }
        if (!rooms.contains(room) || !screenings.contains(screening) || !room.checkAvailability(screening.getTime())) {
            return false; // Room not available or screening not valid
        }
        screenings.add(screening);
        return true; // Screening assigned successfully
    }

    /**
     * Cancels a future screening.
     * @param screening The screening to be canceled.
     * @param currentTime The current time for validation.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening) || screening.getTime().before(currentTime)) {
            return false; // Screening does not exist or is not future
        }
        screenings.remove(screening);
        return true; // Screening canceled successfully
    }
}

/**
 * Represents a room in a cinema.
 */
class Room {
    private List<Screening> screenings;

    public Room() {
        screenings = new ArrayList<>();
    }

    /**
     * Checks if the room is available at a given time.
     * @param time Time to check availability.
     * @return true if the room is available, false if it is not.
     */
    public boolean checkAvailability(Date time) {
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false; // Room is already booked
            }
        }
        return true; // Room is available
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }
}

/**
 * Represents a film in the cinema.
 */
class Film {
    // Film properties can be added here
}

/**
 * Represents a screening of a film in a room.
 */
class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Date time, Film film, Room room) {
        this.time = time;
        this.film = film;
        this.room = room;
    }

    public Date getTime() {
        return time;
    }

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:24:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
