import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a cinema management system that handles rooms, films, and screenings.
 */
 class Cinema {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();

    /**
     * Add a room to the cinema.
     * @param room The room to be added.
     * @return true if the room is added successfully, false if the room already exists.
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
     * Check a room's availability at a given time.
     * @param room The room to check.
     * @param timeStr The time string in the format "yyyy-MM-dd HH:mm:ss".
     * @return true if the room is available at the given time, false if the room is already assigned at that time, 
     *         the room is not in the cinema, or the time format is invalid.
     */
    public boolean checkRoomAvailability(Room room, String timeStr) {
        if (!rooms.contains(room)) {
            return false;
        }
        
        LocalDateTime time;
        try {
            time = parseDateTime(timeStr);
        } catch (DateTimeParseException e) {
            return false;
        }
        
        for (Screening screening : room.getScreenings()) {
            if (screening.getScreeningTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Add a film to the cinema.
     * @param film The film to be added.
     * @return true if the film is added successfully, false if the film already exists.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Remove a film and its future screenings from the cinema system.
     * @param film The film to be removed.
     * @param currentTimeStr The current time string in the format "yyyy-MM-dd HH:mm:ss".
     * @return true if the film is removed successfully, false if the film does not exist 
     *         or the time format is invalid.
     * @throws DateTimeParseException if the currentTimeStr has an invalid format.
     */
    public boolean removeFilm(Film film, String currentTimeStr) {
        if (!films.contains(film)) {
            return false;
        }
        
        LocalDateTime currentTime;
        try {
            currentTime = parseDateTime(currentTimeStr);
        } catch (DateTimeParseException e) {
            return false;
        }
        
        List<Screening> screeningsToRemove = new ArrayList<>();
        for (Screening screening : film.getScreenings()) {
            if (!screening.getScreeningTime().isBefore(currentTime)) {
                screeningsToRemove.add(screening);
            }
        }
        
        for (Screening screening : screeningsToRemove) {
            screening.getRoom().removeScreening(screening);
            film.removeScreening(screening);
        }
        
        films.remove(film);
        return true;
    }

    /**
     * Assign a screening to a film and room at a specific time.
     * @param film The film for the screening.
     * @param room The room for the screening.
     * @param screeningTimeStr The screening time string in the format "yyyy-MM-dd HH:mm:ss".
     * @param currentTimeStr The current time string in the format "yyyy-MM-dd HH:mm:ss".
     * @return true if the screening is assigned successfully, false if:
     *         - Time parsing fails
     *         - Current time is not before screening time
     *         - Film is not in the cinema
     *         - Room is not available at screening time
     */
    public boolean assignScreening(Film film, Room room, String screeningTimeStr, String currentTimeStr) {
        LocalDateTime screeningTime;
        LocalDateTime currentTime;
        try {
            screeningTime = parseDateTime(screeningTimeStr);
            currentTime = parseDateTime(currentTimeStr);
        } catch (DateTimeParseException e) {
            return false;
        }
        
        if (!currentTime.isBefore(screeningTime)) {
            return false;
        }
        if (!films.contains(film)) {
            return false;
        }
        if (!checkRoomAvailability(room, screeningTimeStr)) {
            return false;
        }
        
        Screening screening = new Screening(film, room, screeningTime);
        film.addScreening(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancel a future screening.
     * @param film The film of the screening.
     * @param room The room of the screening.
     * @param screeningTimeStr The screening time string in the format "yyyy-MM-dd HH:mm:ss".
     * @param currentTimeStr The current time string in the format "yyyy-MM-dd HH:mm:ss".
     * @return true if the screening is canceled successfully, false if:
     *         - Time parsing fails
     *         - Screening does not exist
     *         - Screening time is not after current time
     *         - Film or room not in cinema
     */
    public boolean cancelScreening(Film film, Room room, String screeningTimeStr, String currentTimeStr) {
        if (!films.contains(film) || !rooms.contains(room)) {
            return false;
        }
        
        LocalDateTime screeningTime;
        LocalDateTime currentTime;
        try {
            screeningTime = parseDateTime(screeningTimeStr);
            currentTime = parseDateTime(currentTimeStr);
        } catch (DateTimeParseException e) {
            return false;
        }
        
        Screening targetScreening = null;
        for (Screening screening : room.getScreenings()) {
            if (screening.getFilm().equals(film) && screening.getScreeningTime().equals(screeningTime)) {
                targetScreening = screening;
                break;
            }
        }
        
        if (targetScreening == null || !targetScreening.getScreeningTime().isAfter(currentTime)) {
            return false;
        }
        
        room.removeScreening(targetScreening);
        film.removeScreening(targetScreening);
        return true;
    }

    private LocalDateTime parseDateTime(String dateTimeStr) throws DateTimeParseException {
        return LocalDateTime.parse(dateTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}

/**
 * Represents a theater room in a cinema.
 */
class Room {
    private String id;
    private List<Screening> screenings = new ArrayList<>();

public Room() {
    }
    public Room(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public boolean removeScreening(Screening screening) {
        return screenings.remove(screening);
    }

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
 * Represents a film in the cinema system.
 */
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

    public boolean removeScreening(Screening screening) {
        return screenings.remove(screening);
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

/**
 * Represents a film screening in a specific room at a specific time.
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Screening screening = (Screening) o;
        return Objects.equals(film, screening.film) &&
               Objects.equals(room, screening.room) &&
               Objects.equals(screeningTime, screening.screeningTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(film, room, screeningTime);
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:37:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
