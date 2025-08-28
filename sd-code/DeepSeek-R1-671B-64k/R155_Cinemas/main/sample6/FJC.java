import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

 class Cinema {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it is not already registered.
     * @param room The room to be added.
     * @return true if the room is added successfully, false if it already exists.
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
     * @param room The room to check availability for.
     * @param timeString The time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the room is registered and not assigned at the given time, false otherwise (including invalid time format).
     */
    public boolean isRoomAvailable(Room room, String timeString) {
        if (!rooms.contains(room)) {
            return false;
        }
        try {
            LocalDateTime time = parseTime(timeString);
            return room.isAvailable(time);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Adds a film to the cinema if it does not already exist.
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
     * Removes a film and its future screenings (screening time >= current time).
     * @param film The film to be removed.
     * @param currentTimeString The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the film is removed successfully, false if it does not exist.
     * @throws DateTimeParseException if the currentTimeString is invalid.
     */
    public boolean removeFilm(Film film, String currentTimeString) throws DateTimeParseException {
        if (!films.contains(film)) {
            return false;
        }
        LocalDateTime currentTime = parseTime(currentTimeString);
        List<Screening> futureScreenings = new ArrayList<>();
        for (Screening s : film.getScreenings()) {
            if (s.getTime().compareTo(currentTime) >= 0) {
                futureScreenings.add(s);
            }
        }
        for (Screening s : futureScreenings) {
            screenings.remove(s);
            s.getRoom().removeScreening(s);
            s.getFilm().removeScreening(s);
        }
        films.remove(film);
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to be screened.
     * @param room The room where the screening occurs.
     * @param screeningTimeString The screening time in "yyyy-MM-dd HH:mm:ss" format.
     * @param currentTimeString The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the screening is assigned successfully, false otherwise (invalid times, film not found, room not available, etc.).
     */
    public boolean assignScreening(Film film, Room room, String screeningTimeString, String currentTimeString) {
        try {
            LocalDateTime screeningTime = parseTime(screeningTimeString);
            LocalDateTime currentTime = parseTime(currentTimeString);
            if (currentTime.compareTo(screeningTime) >= 0) {
                return false;
            }
            if (!films.contains(film) || !rooms.contains(room)) {
                return false;
            }
            if (!room.isAvailable(screeningTime)) {
                return false;
            }
            Screening screening = new Screening(film, room, screeningTime);
            screenings.add(screening);
            room.addScreening(screening);
            film.addScreening(screening);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Cancels a future screening (screening time > current time).
     * @param screening The screening to cancel.
     * @param currentTimeString The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the screening is canceled successfully, false otherwise (screening not found, not in future, invalid time).
     */
    public boolean cancelScreening(Screening screening, String currentTimeString) {
        if (!screenings.contains(screening)) {
            return false;
        }
        try {
            LocalDateTime currentTime = parseTime(currentTimeString);
            if (screening.getTime().compareTo(currentTime) <= 0) {
                return false;
            }
            screenings.remove(screening);
            screening.getRoom().removeScreening(screening);
            screening.getFilm().removeScreening(screening);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private LocalDateTime parseTime(String timeString) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.parse(timeString, formatter);
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Film> getFilms() {
        return films;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }
}

class Room {
    private String name;
    private List<Screening> screenings = new ArrayList<>();

public Room() {
    }
    public Room(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    /**
     * Checks if the room is available at a specific time.
     * @param time The time to check.
     * @return true if no screening exists at the given time, false otherwise.
     */
    public boolean isAvailable(LocalDateTime time) {
        for (Screening s : screenings) {
            if (s.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return Objects.equals(name, room.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

class Film {
    private String title;
    private List<Screening> screenings = new ArrayList<>();

public Film() {
    }
    public Film(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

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

class Screening {
    private Film film;
    private Room room;
    private LocalDateTime time;

public Screening() {
    }
    public Screening(Film film, Room room, LocalDateTime time) {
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

    public LocalDateTime getTime() {
        return time;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Screening screening = (Screening) o;
        return Objects.equals(film, screening.film) &&
               Objects.equals(room, screening.room) &&
               Objects.equals(time, screening.time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(film, room, time);
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:38:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
