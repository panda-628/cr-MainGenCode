import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a cinema with multiple rooms and films.
 */
class Cinema {
    private Map<String, Room> rooms;
    private Map<String, Film> films;
    private Map<String, Screening> screenings;

    /**
     * Constructs a new Cinema.
     */
    public Cinema() {
        this.rooms = new HashMap<>();
        this.films = new HashMap<>();
        this.screenings = new HashMap<>();
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * 
     * @param room The room to add.
     * @return true if the room was added, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (!rooms.containsKey(room.getId())) {
            rooms.put(room.getId(), room);
            return true;
        }
        return false;
    }

    /**
     * Checks if a room is available at a given time.
     * 
     * @param roomId        The ID of the room to check.
     * @param screeningTime The time to check (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(String roomId, String screeningTime) {
        if (!rooms.containsKey(roomId)) {
            return false;
        }
        LocalDateTime time = LocalDateTime.parse(screeningTime);
        return screenings.values().stream()
                .noneMatch(screening -> screening.getRoomId().equals(roomId) && screening.getStartTime().equals(time));
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * 
     * @param film The film to add.
     * @return true if the film was added, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (!films.containsKey(film.getId())) {
            films.put(film.getId(), film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film from the cinema and cancels all future screenings.
     * 
     * @param filmId      The ID of the film to remove.
     * @param currentTime The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the film was removed, false otherwise.
     */
    public boolean removeFilm(String filmId, String currentTime) {
        if (!films.containsKey(filmId)) {
            return false;
        }
        LocalDateTime time = LocalDateTime.parse(currentTime);
        screenings.values()
                .removeIf(screening -> screening.getFilmId().equals(filmId) && screening.getStartTime().isAfter(time));
        films.remove(filmId);
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * 
     * @param filmId        The ID of the film.
     * @param roomId        The ID of the room.
     * @param screeningTime The screening time (format: yyyy-MM-dd HH:mm:ss).
     * @param currentTime   The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the screening was assigned, false otherwise.
     */
    public boolean assignScreening(String filmId, String roomId, String screeningTime, String currentTime) {
        if (!films.containsKey(filmId) || !rooms.containsKey(roomId)) {
            return false;
        }
        LocalDateTime time = LocalDateTime.parse(screeningTime);
        LocalDateTime currentTimeObj = LocalDateTime.parse(currentTime);
        if (!time.isAfter(currentTimeObj)) {
            return false;
        }
        Screening screening = new Screening(filmId, roomId, time);
        screenings.put(screening.getId(), screening);
        return true;
    }

    /**
     * Cancels a future screening.
     * 
     * @param screeningTime The screening time to cancel (format: yyyy-MM-dd
     *                      HH:mm:ss).
     * @param currentTime   The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the screening was canceled, false otherwise.
     */
    public boolean cancelScreening(String screeningTime, String currentTime) {
        LocalDateTime time = LocalDateTime.parse(screeningTime);
        LocalDateTime currentTimeObj = LocalDateTime.parse(currentTime);
        if (time.isBefore(currentTimeObj)) {
            return false;
        }
        screenings.values().removeIf(screening -> screening.getStartTime().equals(time));
        return true;
    }

    // Getters and setters
    public Map<String, Room> getRooms() {
        return rooms;
    }

    public void setRooms(Map<String, Room> rooms) {
        this.rooms = rooms;
    }

    public Map<String, Film> getFilms() {
        return films;
    }

    public void setFilms(Map<String, Film> films) {
        this.films = films;
    }

    public Map<String, Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(Map<String, Screening> screenings) {
        this.screenings = screenings;
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private String id;
    private String name;

    /**
     * Constructs a new Room.
     * 
     * @param id   The unique ID of the room.
     * @param name The name of the room.
     */
public Room() {
    }
    public Room(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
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
}

/**
 * Represents a film.
 */
class Film {
    private String id;
    private String title;

    /**
     * Constructs a new Film.
     * 
     * @param id    The unique ID of the film.
     * @param title The title of the film.
     */
public Film() {
    }
    public Film(String id, String title) {
        this.id = id;
        this.title = title;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

/**
 * Represents a screening of a film in a room.
 */
class Screening {
    private String id;
    private String filmId;
    private String roomId;
    private LocalDateTime startTime;

    /**
     * Constructs a new Screening.
     * 
     * @param filmId    The ID of the film.
     * @param roomId    The ID of the room.
     * @param startTime The start time of the screening.
     */
public Screening() {
    }
    public Screening(String filmId, String roomId, LocalDateTime startTime) {
        this.id = filmId + "-" + roomId + "-" + startTime;
        this.filmId = filmId;
        this.roomId = roomId;
        this.startTime = startTime;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFilmId() {
        return filmId;
    }

    public void setFilmId(String filmId) {
        this.filmId = filmId;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:29:14
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
