import java.util.ArrayList;
import java.util.List;

/**
 * Represents a cinema which manages rooms and films.
 */
class Cinema {
    private List<Room> rooms;
    private List<Film> films;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema.
     * 
     * @param room The room to be added.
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
     * Checks if a room is available at a given time.
     * 
     * @param room The room to check.
     * @param time The time to check availability in the format yyyy-MM-dd HH:mm:ss.
     * @return true if the room is available, false if it is already assigned or if
     *         the inputs are invalid.
     */
    public boolean checkRoomAvailability(Room room, String time) {
        if (!rooms.contains(room)) {
            return false; // Room not registered
        }
        return room.isAvailableAt(time);
    }

    /**
     * Adds a film to the cinema.
     * 
     * @param film The film to be added.
     * @return true if the film is added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film from the cinema system.
     * 
     * @param film        The film to be removed.
     * @param currentTime The current time in the format yyyy-MM-dd HH:mm:ss.
     * @return true if the film is removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, String currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        film.cancelFutureScreenings(currentTime);
        return true;
    }

    /**
     * Assigns a screening to a film and a room at a specific time.
     * 
     * @param film          The film to be screened.
     * @param room          The room to screen the film in.
     * @param screeningTime The screening time in the format yyyy-MM-dd HH:mm:ss.
     * @param currentTime   The current time in the format yyyy-MM-dd HH:mm:ss.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, String screeningTime, String currentTime) {
        if (!films.contains(film) || !rooms.contains(room)) {
            return false; // Film or room not registered
        }
        if (!isFutureTime(screeningTime, currentTime) || !room.isAvailableAt(screeningTime)) {
            return false; // Invalid time or room not available
        }
        room.addScreening(film, screeningTime);
        film.addScreening(room, screeningTime);
        return true;
    }

    /**
     * Cancels a future screening.
     * 
     * @param film        The film with the screening to cancel.
     * @param currentTime The current time in the format yyyy-MM-dd HH:mm:ss.
     * @return true if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Film film, String currentTime) {
        return film.cancelFutureScreenings(currentTime);
    }

    private boolean isFutureTime(String screeningTime, String currentTime) {
        // Implement logic to compare times and check if screeningTime is after
        // currentTime
        // This can be done using a date-time library or simple string comparison if
        // formatted correctly
        return screeningTime.compareTo(currentTime) > 0;
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private String roomNumber;
    private List<Screening> screenings;

public Room() {
        this.screenings = new ArrayList<>();
    }
    public Room(String roomNumber) {
        this.roomNumber = roomNumber;
        this.screenings = new ArrayList<>();
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    /**
     * Checks if the room is available at the given time.
     * 
     * @param time The time to check availability in the format yyyy-MM-dd HH:mm:ss.
     * @return true if the room is available, false otherwise.
     */
    public boolean isAvailableAt(String time) {
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false; // Room is already booked at this time
            }
        }
        return true;
    }

    /**
     * Adds a screening to the room.
     * 
     * @param film The film being screened.
     * @param time The time of the screening.
     */
    public void addScreening(Film film, String time) {
        screenings.add(new Screening(film, time));
    }
}

/**
 * Represents a film in the cinema.
 */
class Film {
    private String title;
    private List<Screening> screenings;

public Film() {
        this.screenings = new ArrayList<>();
    }
    public Film(String title) {
        this.title = title;
        this.screenings = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Adds a screening to the film.
     * 
     * @param room The room where the film is screened.
     * @param time The time of the screening.
     */
    public void addScreening(Room room, String time) {
        screenings.add(new Screening(this, time));
    }

    /**
     * Cancels future screenings for the film.
     * 
     * @param currentTime The current time in the format yyyy-MM-dd HH:mm:ss.
     * @return true if screenings are canceled successfully, false otherwise.
     */
    public boolean cancelFutureScreenings(String currentTime) {
        screenings.removeIf(screening -> screening.getTime().compareTo(currentTime) >= 0);
        return true;
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
 */
class Screening {
    private Film film;
    private String time; // Format: yyyy-MM-dd HH:mm:ss

public Screening() {
    }
    public Screening(Film film, String time) {
        this.film = film;
        this.time = time;
    }

    public Film getFilm() {
        return film;
    }

    public String getTime() {
        return time;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:26:32
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
