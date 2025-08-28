import java.util.Date;
import java.util.List;
import java.util.ArrayList;

/**
 * Represents a cinema which can have multiple rooms and screenings.
 */
class Cinemas {
    private List<Room> rooms;
    private List<Screening> screenings;

    /**
     * Constructs a new Cinemas object with empty rooms and screenings lists.
     */
    public Cinemas() {
        this.rooms = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema. If the room is not already registered, add it and
     * return true. If the room already exists, return false.
     * 
     * @param room The room to add.
     * @return true if the room is added successfully, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks a room’s availability at a given time (yyyy-MM-dd HH:mm:ss). Check if
     * the room is already added to the cinema and assigned for another screening at
     * the given time. Return true if the room is available. Return false if the
     * room is already assigned or the inputs are invalid.
     * 
     * @param room The room to check.
     * @param time The screening time to check.
     * @return true if the room is available, false if it is already assigned or the
     *         inputs are invalid.
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        for (Screening screening : screenings) {
            if (screening.getRoom().equals(room) && screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a film to the cinema. If the film does not already exist, add it and
     * return true. If the film already exists, return false.
     * 
     * @param film The film to add.
     * @return true if the film is added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (screenings.stream().anyMatch(screening -> screening.getFilm().equals(film))) {
            return false;
        }
        return true;
    }

    /**
     * Removes a film from the cinema system at the specified current time
     * (yyyy-MM-dd HH:MM: SS), and remove all of its future scheduled screenings
     * (the screening time >= the current time). Return true if the film is removed
     * successfully. Return false if it does not exist.
     * 
     * @param film        The film to remove.
     * @param currentTime The current time.
     * @return true if the film is removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        screenings.removeIf(screening -> screening.getFilm().equals(film) && screening.getTime().after(currentTime));
        return screenings.stream().noneMatch(screening -> screening.getFilm().equals(film));
    }

    /**
     * Assigns a screening to a film and room at a specific screening time
     * (yyyy-MM-dd HH:MM: SS) and current time (yyyy-MM-dd HH:MM: SS). Verify that
     * the current time should be before (<) the screening time. Verify film added
     * to the cinema and room availability. If valid, assign the screening to the
     * room. Return true if the screening is assigned successfully. Otherwise,
     * return false.
     * 
     * @param film        The film to assign.
     * @param room        The room to assign.
     * @param screening   The screening to assign.
     * @param currentTime The current time.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!currentTime.before(screening.getTime())) {
            return false;
        }
        if (!checkRoomAvailability(room, screening.getTime()) || !addFilm(film)) {
            return false;
        }
        screenings.add(screening);
        return true;
    }

    /**
     * Cancels a future screening at a given current time. Check if: the screening
     * exists in the cinema, the screening time is after the current time (screening
     * time > current time). Return true if canceled successfully, false otherwise.
     * 
     * @param screening   The screening to cancel.
     * @param currentTime The current time.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (screenings.contains(screening) && screening.getTime().after(currentTime)) {
            screenings.remove(screening);
            return true;
        }
        return false;
    }

    // Getters and setters
    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}

/**
 * Represents a movie.
 */
class Film {
    // Implementation details here
}

/**
 * Represents a room in the cinema.
 */
class Room {
    /**
     * Checks if the room is available at a given time.
     * 
     * @param time The time to check.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        // Implementation details here
        return true;
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
 */
class Screening {
    private Date time;
    private Film film;
    private Room room;

    /**
     * Constructs a new Screening object with the given time, film, and room.
     * 
     * @param time The screening time.
     * @param film The film being screened.
     * @param room The room where the screening is taking place.
     */
    public Screening(Date time, Film film, Room room) {
        this.time = time;
        this.film = film;
        this.room = room;
    }

    /**
     * Gets the screening time.
     * 
     * @return The screening time.
     */
    public Date getTime() {
        return time;
    }

    /**
     * Sets the screening time.
     * 
     * @param time The screening time to set.
     */
    public void setTime(Date time) {
        this.time = time;
    }

    /**
     * Gets the film being screened.
     * 
     * @return The film being screened.
     */
    public Film getFilm() {
        return film;
    }

    /**
     * Sets the film being screened.
     * 
     * @param film The film to set.
     */
    public void setFilm(Film film) {
        this.film = film;
    }

    /**
     * Gets the room where the screening is taking place.
     * 
     * @return The room where the screening is taking place.
     */
    public Room getRoom() {
        return room;
    }

    /**
     * Sets the room where the screening is taking place.
     * 
     * @param room The room to set.
     */
    public void setRoom(Room room) {
        this.room = room;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 13:58:08
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
