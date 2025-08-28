import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a cinema that contains multiple rooms and films.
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
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks if a room is available at a specified time.
     * 
     * @param room The room to check.
     * @param time The time to check availability in yyyy-MM-dd HH:mm:ss format.
     * @return true if the room is available, false otherwise.
     */
    public boolean isRoomAvailable(Room room, String time) {
        if (!rooms.contains(room)) {
            return false;
        }
        LocalDateTime screeningTime = LocalDateTime.parse(time, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return room.isAvailable(screeningTime);
    }

    /**
     * Adds a film to the cinema.
     * 
     * @param film The film to be added.
     * @return true if the film was added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and all its future screenings.
     * 
     * @param film        The film to be removed.
     * @param currentTime The current time in yyyy-MM-dd HH:mm:ss format.
     * @return true if the film was removed successfully, false if it does not
     *         exist.
     */
    public boolean removeFilm(Film film, String currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        film.removeFutureScreenings(now);
        films.remove(film);
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * 
     * @param film          The film to assign.
     * @param room          The room to assign.
     * @param screeningTime The time of the screening in yyyy-MM-dd HH:mm:ss format.
     * @param currentTime   The current time in yyyy-MM-dd HH:mm:ss format.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, String screeningTime, String currentTime) {
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        LocalDateTime screeningDateTime = LocalDateTime.parse(screeningTime,
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        if (screeningDateTime.isBefore(now) || !films.contains(film) || !isRoomAvailable(room, screeningTime)) {
            return false;
        }
        room.addScreening(screeningDateTime);
        film.addScreening(screeningDateTime);
        return true;
    }

    /**
     * Cancels a future screening.
     * 
     * @param screeningTime The time of the screening in yyyy-MM-dd HH:mm:ss format.
     * @param currentTime   The current time in yyyy-MM-dd HH:mm:ss format.
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(String screeningTime, String currentTime) {
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        LocalDateTime screeningDateTime = LocalDateTime.parse(screeningTime,
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        if (screeningDateTime.isBefore(now)) {
            return false;
        }
        for (Film film : films) {
            if (film.cancelScreening(screeningDateTime)) {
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
    private List<LocalDateTime> scheduledScreenings;

public Room() {
        this.scheduledScreenings = new ArrayList<>();
    }
    public Room(String name) {
        this.name = name;
        this.scheduledScreenings = new ArrayList<>();
    }

    /**
     * Checks if the room is available for a specified time.
     * 
     * @param time The time to check for availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean isAvailable(LocalDateTime time) {
        return !scheduledScreenings.contains(time);
    }

    /**
     * Adds a screening time to the room.
     * 
     * @param screeningTime The time of the screening.
     */
    public void addScreening(LocalDateTime screeningTime) {
        scheduledScreenings.add(screeningTime);
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<LocalDateTime> getScheduledScreenings() {
        return scheduledScreenings;
    }

    public void setScheduledScreenings(List<LocalDateTime> scheduledScreenings) {
        this.scheduledScreenings = scheduledScreenings;
    }
}

/**
 * Represents a film in the cinema.
 */
class Film {
    private String title;
    private List<LocalDateTime> scheduledScreenings;

public Film() {
        this.scheduledScreenings = new ArrayList<>();
    }
    public Film(String title) {
        this.title = title;
        this.scheduledScreenings = new ArrayList<>();
    }

    /**
     * Adds a screening time to the film.
     * 
     * @param screeningTime The time of the screening.
     */
    public void addScreening(LocalDateTime screeningTime) {
        scheduledScreenings.add(screeningTime);
    }

    /**
     * Removes all future screenings after a given time.
     * 
     * @param currentTime The current time to compare against.
     */
    public void removeFutureScreenings(LocalDateTime currentTime) {
        scheduledScreenings.removeIf(screening -> screening.isAfter(currentTime));
    }

    /**
     * Cancels a specific screening.
     * 
     * @param screeningTime The time of the screening to cancel.
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(LocalDateTime screeningTime) {
        return scheduledScreenings.remove(screeningTime);
    }

    // Getter and Setter methods
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<LocalDateTime> getScheduledScreenings() {
        return scheduledScreenings;
    }

    public void setScheduledScreenings(List<LocalDateTime> scheduledScreenings) {
        this.scheduledScreenings = scheduledScreenings;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:23:43
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
