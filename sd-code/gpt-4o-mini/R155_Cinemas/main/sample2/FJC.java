import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a cinema containing rooms and films.
 */
class Cinema {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private Map<String, Screening> screenings = new HashMap<>();

    /**
     * Adds a room to the cinema.
     * 
     * @param room The room to add.
     * @return true if the room was added successfully, false if it already exists.
     */
public Cinema() {
    }
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks if a room is available at a specific time.
     * 
     * @param room The room to check.
     * @param time The time to check availability in format yyyy-MM-dd HH:mm:ss.
     * @return true if the room is available, false if it is assigned or the inputs
     *         are invalid.
     */
    public boolean isRoomAvailable(Room room, String time) {
        if (!rooms.contains(room)) {
            return false;
        }
        return screenings.values().stream()
                .noneMatch(screening -> screening.getRoom().equals(room) && screening.getTime().equals(time));
    }

    /**
     * Adds a film to the cinema.
     * 
     * @param film The film to add.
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
     * Removes a film from the cinema and its future screenings.
     * 
     * @param film        The film to remove.
     * @param currentTime The current time in format yyyy-MM-dd HH:mm:ss.
     * @return true if the film was removed successfully, false if it does not
     *         exist.
     */
    public boolean removeFilm(Film film, String currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        screenings.values().removeIf(
                screening -> screening.getFilm().equals(film) && screening.getTime().compareTo(currentTime) >= 0);
        return true;
    }

    /**
     * Assigns a screening to a film and a room.
     * 
     * @param film          The film to assign for screening.
     * @param room          The room for the screening.
     * @param screeningTime The time of the screening in format yyyy-MM-dd HH:mm:ss.
     * @param currentTime   The current time in format yyyy-MM-dd HH:mm:ss.
     * @return true if successfully assigned, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, String screeningTime, String currentTime) {
        if (currentTime.compareTo(screeningTime) >= 0 || !films.contains(film)
                || !isRoomAvailable(room, screeningTime)) {
            return false;
        }
        Screening screening = new Screening(film, room, screeningTime);
        screenings.put(screeningTime, screening);
        return true;
    }

    /**
     * Cancels a future screening.
     * 
     * @param screeningTime The time of the screening to cancel.
     * @param currentTime   The current time in format yyyy-MM-dd HH:mm:ss.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(String screeningTime, String currentTime) {
        Screening screening = screenings.get(screeningTime);
        if (screening == null || screening.getTime().compareTo(currentTime) <= 0) {
            return false;
        }
        screenings.remove(screeningTime);
        return true;
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private String name;

public Room() {
    }
    public Room(String name) {
        this.name = name;
    }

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

public Film() {
    }
    public Film(String title) {
        this.title = title;
    }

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
    private Room room;
    private String time;

public Screening() {
    }
    public Screening(Film film, Room room, String time) {
        this.film = film;
        this.room = room;
        this.time = time;
    }

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
    }

    public String getTime() {
        return time;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:23:39
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
