import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents a screening event.
 */
class Screening {
    private Film film;
    private Room room;
    private LocalDateTime screeningTime;

public Screening() {
    }
    public Screening(Film film, Room room, LocalDateTime screeningTime) {
        this.film = film;
        this.room = room;
        this.screeningTime = screeningTime;
    }

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDateTime getScreeningTime() {
        return screeningTime;
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private String roomId;
    private List<Screening> screenings;

public Room() {
        this.screenings = new ArrayList<>();
    }
    public Room(String roomId) {
        this.roomId = roomId;
        this.screenings = new ArrayList<>();
    }

    public String getRoomId() {
        return roomId;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    /**
     * Adds a screening to the room if no conflict exists.
     * 
     * @param screening The screening to add.
     * @return true if added successfully, false if a conflict exists.
     */
    public boolean addScreening(Screening screening) {
        for (Screening existingScreening : screenings) {
            if (existingScreening.getScreeningTime().isEqual(screening.getScreeningTime())) {
                return false; // Conflict detected
            }
        }
        screenings.add(screening);
        return true;
    }

    /**
     * Removes a screening from the room.
     * 
     * @param screening The screening to remove.
     * @return true if removed successfully, false if not found.
     */
    public boolean removeScreening(Screening screening) {
        return screenings.remove(screening);
    }
}

/**
 * Represents a film in the cinema.
 */
class Film {
    private String filmId;
    private List<Screening> screenings;

public Film() {
        this.screenings = new ArrayList<>();
    }
    public Film(String filmId) {
        this.filmId = filmId;
        this.screenings = new ArrayList<>();
    }

    public String getFilmId() {
        return filmId;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    /**
     * Adds a screening to the film.
     * 
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes future screenings from the film.
     * 
     * @param currentTime The current time.
     */
    public void removeFutureScreenings(LocalDateTime currentTime) {
        screenings.removeIf(screening -> !screening.getScreeningTime().isBefore(currentTime));
    }
}

/**
 * Represents the cinema system.
 */
class Cinema {
    private Map<String, Room> rooms;
    private Map<String, Film> films;

    public Cinema() {
        this.rooms = new HashMap<>();
        this.films = new HashMap<>();
    }

    /**
     * Adds a room to the cinema.
     * 
     * @param room The room to add.
     * @return true if added successfully, false if the room already exists.
     */
    public boolean addRoom(Room room) {
        if (!rooms.containsKey(room.getRoomId())) {
            rooms.put(room.getRoomId(), room);
            return true;
        }
        return false;
    }

    /**
     * Checks if a room is available at a given time.
     * 
     * @param roomId The room's ID.
     * @param time   The time to check (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(String roomId, String time) {
        try {
            LocalDateTime parsedTime = LocalDateTime.parse(time, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            Room room = rooms.get(roomId);
            if (room == null) {
                return false; // Room not found
            }
            for (Screening screening : room.getScreenings()) {
                if (screening.getScreeningTime().isEqual(parsedTime)) {
                    return false; // Room is occupied
                }
            }
            return true;
        } catch (Exception e) {
            return false; // Invalid time format
        }
    }

    /**
     * Adds a film to the cinema.
     * 
     * @param film The film to add.
     * @return true if added successfully, false if the film already exists.
     */
    public boolean addFilm(Film film) {
        if (!films.containsKey(film.getFilmId())) {
            films.put(film.getFilmId(), film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film and its future screenings from the cinema.
     * 
     * @param filmId      The film's ID.
     * @param currentTime The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if removed successfully, false if the film does not exist.
     */
    public boolean removeFilm(String filmId, String currentTime) {
        try {
            LocalDateTime parsedTime = LocalDateTime.parse(currentTime,
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            Film film = films.get(filmId);
            if (film == null) {
                return false; // Film not found
            }
            film.removeFutureScreenings(parsedTime);
            films.remove(filmId);
            return true;
        } catch (Exception e) {
            return false; // Invalid time format
        }
    }

    /**
     * Assigns a screening to a film and room.
     * 
     * @param filmId        The film's ID.
     * @param roomId        The room's ID.
     * @param screeningTime The screening time (format: yyyy-MM-dd HH:mm:ss).
     * @param currentTime   The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if assigned successfully, false otherwise.
     */
    public boolean assignScreening(String filmId, String roomId, String screeningTime, String currentTime) {
        try {
            LocalDateTime parsedScreeningTime = LocalDateTime.parse(screeningTime,
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            LocalDateTime parsedCurrentTime = LocalDateTime.parse(currentTime,
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            if (parsedCurrentTime.isAfter(parsedScreeningTime)) {
                return false; // Current time must be before screening time
            }

            Film film = films.get(filmId);
            Room room = rooms.get(roomId);
            if (film == null || room == null) {
                return false; // Film or room not found
            }

            if (!checkRoomAvailability(roomId, screeningTime)) {
                return false; // Room is not available
            }

            Screening screening = new Screening(film, room, parsedScreeningTime);
            if (room.addScreening(screening)) {
                film.addScreening(screening);
                return true;
            }
            return false;
        } catch (Exception e) {
            return false; // Invalid time format
        }
    }

    /**
     * Cancels a future screening.
     * 
     * @param filmId        The film's ID.
     * @param roomId        The room's ID.
     * @param screeningTime The screening time (format: yyyy-MM-dd HH:mm:ss).
     * @param currentTime   The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(String filmId, String roomId, String screeningTime, String currentTime) {
        try {
            LocalDateTime parsedScreeningTime = LocalDateTime.parse(screeningTime,
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            LocalDateTime parsedCurrentTime = LocalDateTime.parse(currentTime,
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            if (parsedScreeningTime.isBefore(parsedCurrentTime)) {
                return false; // Screening time must be after current time
            }

            Film film = films.get(filmId);
            Room room = rooms.get(roomId);
            if (film == null || room == null) {
                return false; // Film or room not found
            }

            Screening screeningToRemove = null;
            for (Screening screening : film.getScreenings()) {
                if (screening.getScreeningTime().isEqual(parsedScreeningTime)
                        && screening.getRoom().getRoomId().equals(roomId)) {
                    screeningToRemove = screening;
                    break;
                }
            }

            if (screeningToRemove != null) {
                film.getScreenings().remove(screeningToRemove);
                room.removeScreening(screeningToRemove);
                return true;
            }
            return false;
        } catch (Exception e) {
            return false; // Invalid time format
        }
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 10:04:06
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
