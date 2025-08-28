import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a cinema that manages rooms and films.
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
     * @return true if the room was added successfully, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Checks if a room is available at a given time.
     * 
     * @param room The room to check for availability.
     * @param time The time to check for availability in yyyy-MM-dd HH:mm:ss format.
     * @return true if the room is available, false if it is already assigned or the
     *         inputs are invalid.
     */
    public boolean checkRoomAvailability(Room room, LocalDateTime time) {
        if (!rooms.contains(room)) {
            return false;
        }
        return room.isAvailable(time);
    }

    /**
     * Adds a film to the cinema.
     * 
     * @param film The film to be added.
     * @return true if the film was added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film from the cinema system and all its future screenings.
     * 
     * @param film        The film to be removed.
     * @param currentTime The current time in yyyy-MM-dd HH:mm:ss format.
     * @return true if the film was removed successfully, false if it does not
     *         exist.
     */
    public boolean removeFilm(Film film, LocalDateTime currentTime) {
        if (films.contains(film)) {
            films.remove(film);
            for (Room room : rooms) {
                room.cancelFutureScreenings(film, currentTime);
            }
            return true;
        }
        return false;
    }

    /**
     * Assigns a screening to a film and room at a specific screening time.
     * 
     * @param film          The film to be screened.
     * @param room          The room where the film will be screened.
     * @param screeningTime The time of the screening in yyyy-MM-dd HH:mm:ss format.
     * @param currentTime   The current time in yyyy-MM-dd HH:mm:ss format.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, LocalDateTime screeningTime, LocalDateTime currentTime) {
        if (screeningTime.isAfter(currentTime) && films.contains(film) && rooms.contains(room)
                && room.isAvailable(screeningTime)) {
            room.addScreening(new Screening(film, screeningTime));
            return true;
        }
        return false;
    }

    /**
     * Cancels a future screening at a given current time.
     * 
     * @param screening   The screening to be canceled.
     * @param currentTime The current time in yyyy-MM-dd HH:mm:ss format.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, LocalDateTime currentTime) {
        for (Room room : rooms) {
            if (room.cancelScreening(screening, currentTime)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private String name;
    private List<Screening> screenings;

public Room() {
        this.screenings = new ArrayList<>();
    }
    public Room(String name) {
        this.name = name;
        this.screenings = new ArrayList<>();
    }

    /**
     * Checks if the room is available at a given time.
     * 
     * @param time The time to check.
     * @return true if available, false otherwise.
     */
    public boolean isAvailable(LocalDateTime time) {
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a screening to the room.
     * 
     * @param screening The screening to be added.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Cancels future screenings of a specific film.
     * 
     * @param film        The film whose screenings are to be canceled.
     * @param currentTime The current time for comparison.
     */
    public void cancelFutureScreenings(Film film, LocalDateTime currentTime) {
        screenings.removeIf(screening -> screening.getFilm().equals(film) && screening.getTime().isAfter(currentTime));
    }

    /**
     * Cancels a specific screening.
     * 
     * @param screening   The screening to cancel.
     * @param currentTime The current time to compare.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, LocalDateTime currentTime) {
        if (screenings.contains(screening) && screening.getTime().isAfter(currentTime)) {
            screenings.remove(screening);
            return true;
        }
        return false;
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

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
 */
class Screening {
    private Film film;
    private LocalDateTime time;

public Screening() {
    }
    public Screening(Film film, LocalDateTime time) {
        this.film = film;
        this.time = time;
    }

    public Film getFilm() {
        return film;
    }

    public LocalDateTime getTime() {
        return time;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:24:45
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
