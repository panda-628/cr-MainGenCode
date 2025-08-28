import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a cinema with rooms, films, and screenings.
 */
 class Cinema {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema.
     * @param room The room to add.
     * @return true if the room was added, false if it already exists.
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
     * Checks if a room is available at a given time.
     * @param room The room to check.
     * @param timeString The time to check in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the room is available and exists in the cinema, false otherwise.
     * @throws DateTimeParseException If the time format is invalid.
     */
    public boolean checkRoomAvailability(Room room, String timeString) {
        if (!rooms.contains(room)) {
            return false;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime time = LocalDateTime.parse(timeString, formatter);
            for (Screening s : room.getScreenings()) {
                if (s.getScreeningTime().equals(time)) {
                    return false;
                }
            }
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Adds a film to the cinema.
     * @param film The film to add.
     * @return true if the film was added, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and its future screenings from the cinema.
     * @param film The film to remove.
     * @param currentTimeString The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the film was removed, false if it doesn't exist.
     * @throws DateTimeParseException If the time format is invalid.
     */
    public boolean removeFilm(Film film, String currentTimeString) {
        if (!films.contains(film)) {
            return false;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeString, formatter);
            List<Screening> toRemove = new ArrayList<>();
            for (Screening s : film.getScreenings()) {
                if (!s.getScreeningTime().isBefore(currentTime)) {
                    toRemove.add(s);
                }
            }
            for (Screening s : toRemove) {
                removeScreening(s);
            }
            films.remove(film);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Assigns a screening to a room at a specific time.
     * @param film The film to screen.
     * @param room The room for the screening.
     * @param screeningTimeString The screening time in "yyyy-MM-dd HH:mm:ss" format.
     * @param currentTimeString The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the screening was assigned, false otherwise.
     * @throws DateTimeParseException If time formats are invalid.
     */
    public boolean assignScreening(Film film, Room room, String screeningTimeString, String currentTimeString) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeString, formatter);
            LocalDateTime screeningTime = LocalDateTime.parse(screeningTimeString, formatter);
            if (!currentTime.isBefore(screeningTime) || 
                !films.contains(film) || 
                !checkRoomAvailability(room, screeningTimeString)) {
                return false;
            }
            Screening screening = new Screening();
            screening.setScreeningTime(screeningTime);
            screening.setFilm(film);
            screening.setRoom(room);
            screenings.add(screening);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Cancels a future screening.
     * @param screening The screening to cancel.
     * @param currentTimeString The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if canceled, false if screening is in the past or doesn't exist.
     * @throws DateTimeParseException If the time format is invalid.
     */
    public boolean cancelScreening(Screening screening, String currentTimeString) {
        if (!screenings.contains(screening)) {
            return false;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeString, formatter);
            if (screening.getScreeningTime().isAfter(currentTime)) {
                removeScreening(screening);
                return true;
            }
            return false;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private void removeScreening(Screening screening) {
        screenings.remove(screening);
        screening.setRoom(null);
        screening.setFilm(null);
    }

    // Getters and Setters
    public List<Room> getRooms() { return rooms; }
    public void setRooms(List<Room> rooms) { this.rooms = rooms; }
    public List<Film> getFilms() { return films; }
    public void setFilms(List<Film> films) { this.films = films; }
    public List<Screening> getScreenings() { return screenings; }
    public void setScreenings(List<Screening> screenings) { this.screenings = screenings; }
}

/**
 * Represents a cinema room.
 */
class Room {
    private String id;
    private List<Screening> screenings = new ArrayList<>();

public Room() {
    }
    public Room(String id) {
        this.id = id;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<Screening> getScreenings() { return screenings; }
    public void setScreenings(List<Screening> screenings) { this.screenings = screenings; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return Objects.equals(id, room.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a film.
 */
class Film {
    private String title;
    private List<Screening> screenings = new ArrayList<>();

public Film() {
    }
    public Film(String title) {
        this.title = title;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<Screening> getScreenings() { return screenings; }
    public void setScreenings(List<Screening> screenings) { this.screenings = screenings; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return Objects.equals(title, film.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

/**
 * Represents a film screening in a room at a specific time.
 */
class Screening {
    private Film film;
    private Room room;
    private LocalDateTime screeningTime;

    /**
     * Sets the film for this screening and updates bidirectional relationship.
     * @param film The film to set.
     */
public Screening() {
    }
    public void setFilm(Film film) {
        if (this.film == film) return;
        if (this.film != null) {
            this.film.getScreenings().remove(this);
        }
        this.film = film;
        if (film != null) {
            film.getScreenings().add(this);
        }
    }

    /**
     * Sets the room for this screening and updates bidirectional relationship.
     * @param room The room to set.
     */
    public void setRoom(Room room) {
        if (this.room == room) return;
        if (this.room != null) {
            this.room.getScreenings().remove(this);
        }
        this.room = room;
        if (room != null) {
            room.getScreenings().add(this);
        }
    }

    // Getters and Setters
    public Film getFilm() { return film; }
    public Room getRoom() { return room; }
    public LocalDateTime getScreeningTime() { return screeningTime; }
    public void setScreeningTime(LocalDateTime screeningTime) { this.screeningTime = screeningTime; }
}
/*=== COMPILE LOG ===
2025-07-01 17:42:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
