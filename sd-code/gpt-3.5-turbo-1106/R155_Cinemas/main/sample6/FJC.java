import java.util.HashMap;
import java.util.Map;

/**
 * Represents a cinema with multiple rooms and films.
 */
 class Cinema {
    private Map<String, Room> rooms;
    private Map<String, Film> films;

    public Cinema() {
        this.rooms = new HashMap<>();
        this.films = new HashMap<>();
    }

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

    /**
     * Add a room to the cinema. If the room is not already registered, add it and return true. If the room already exists, return false.
     * @param room The room to be added
     * @return true if the room is added, false if it already exists
     */
    public boolean addRoom(Room room) {
        if (!rooms.containsKey(room.getName())) {
            rooms.put(room.getName(), room);
            return true;
        }
        return false;
    }

    /**
     * Add a film to the cinema. If the film does not already exist, add it and return true. If the film already exists, return false.
     * @param film The film to be added
     * @return true if the film is added, false if it already exists
     */
    public boolean addFilm(Film film) {
        if (!films.containsKey(film.getName())) {
            films.put(film.getName(), film);
            return true;
        }
        return false;
    }

    /**
     * Remove a film from the cinema system at the specified current time, and remove all of its future scheduled screenings.
     * @param filmName The name of the film to be removed
     * @param currentTime The current time
     * @return true if the film is removed successfully, false if it does not exist
     */
    public boolean removeFilm(String filmName, String currentTime) {
        if (films.containsKey(filmName)) {
            Film film = films.get(filmName);
            film.cancelFutureScreenings(currentTime);
            films.remove(filmName);
            return true;
        }
        return false;
    }
}

/**
 * Represents a room in the cinema.
 */
 class Room {
    private String name;
    private Map<String, Screening> screenings;

public Room() {
        this.screenings = new HashMap<>();
    }
    public Room(String name) {
        this.name = name;
        this.screenings = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(Map<String, Screening> screenings) {
        this.screenings = screenings;
    }

    /**
     * Check a room’s availability at a given time.
     * @param time The time to check availability
     * @return true if the room is available, false if it is assigned or inputs are invalid
     */
    public boolean checkAvailability(String time) {
        if (screenings.isEmpty()) {
            return true;
        } else {
            return screenings.values().stream().noneMatch(screening -> screening.getScreeningTime().equals(time));
        }
    }

    /**
     * Assign a screening to the room at a specific screening time and current time.
     * @param screening The screening to be assigned
     * @param currentTime The current time
     * @return true if the screening is assigned successfully, false otherwise
     */
    public boolean assignScreening(Screening screening, String currentTime) {
        if (checkAvailability(screening.getScreeningTime()) && screening.getScreeningTime().compareTo(currentTime) > 0) {
            screenings.put(screening.getScreeningTime(), screening);
            return true;
        }
        return false;
    }

    /**
     * Cancel a future screening at a given current time.
     * @param time The current time
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancelScreening(String time) {
        if (screenings.containsKey(time) && time.compareTo(screenings.get(time).getScreeningTime()) < 0) {
            screenings.remove(time);
            return true;
        }
        return false;
    }
}

/**
 * Represents a film in the cinema.
 */
 class Film {
    private String name;
    private Map<String, Screening> screenings;

public Film() {
        this.screenings = new HashMap<>();
    }
    public Film(String name) {
        this.name = name;
        this.screenings = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(Map<String, Screening> screenings) {
        this.screenings = screenings;
    }

    /**
     * Remove all of the future scheduled screenings for the film.
     * @param currentTime The current time
     */
    public void cancelFutureScreenings(String currentTime) {
        screenings.entrySet().removeIf(entry -> entry.getKey().compareTo(currentTime) >= 0);
    }
}

/**
 * Represents a screening for a film in a room at a specific time.
 */
 class Screening {
    private String screeningTime;
    private Film film;
    private Room room;

public Screening() {
    }
    public Screening(String screeningTime, Film film, Room room) {
        this.screeningTime = screeningTime;
        this.film = film;
        this.room = room;
    }

    public String getScreeningTime() {
        return screeningTime;
    }

    public void setScreeningTime(String screeningTime) {
        this.screeningTime = screeningTime;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:47:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
