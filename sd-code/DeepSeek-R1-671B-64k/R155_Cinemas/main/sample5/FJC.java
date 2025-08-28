import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

class Cinema {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Helper method to parse date-time strings
public Cinema() {
    }
    private LocalDateTime parseDateTime(String datetimeStr) {
        try {
            return LocalDateTime.parse(datetimeStr, formatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /**
     * Add a new room to the cinema.
     * 
     * @param room Room object to add
     * @return true if room was added, false if room already exists
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Check room availability at a specific time.
     * 
     * @param room       Room to check availability for
     * @param timeString Time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if room is available, false if room is occupied, not found, or
     *         invalid time
     */
    public boolean isRoomAvailable(Room room, String timeString) {
        LocalDateTime time = parseDateTime(timeString);
        if (time == null || !rooms.contains(room)) {
            return false;
        }

        return room.getScreenings().stream()
                .noneMatch(s -> s.getScreeningTime().equals(time));
    }

    /**
     * Add a new film to the cinema.
     * 
     * @param film Film object to add
     * @return true if film was added, false if film already exists
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Remove a film and all its future screenings.
     * 
     * @param film              Film to remove
     * @param currentTimeString Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if film was removed, false if film not found or invalid time
     */
    public boolean removeFilm(Film film, String currentTimeString) {
        LocalDateTime currentTime = parseDateTime(currentTimeString);
        if (currentTime == null || !films.contains(film)) {
            return false;
        }

        // Remove future screenings
        new ArrayList<>(film.getScreenings()).forEach(screening -> {
            if (!screening.getScreeningTime().isBefore(currentTime)) {
                removeScreening(screening);
            }
        });

        films.remove(film);
        return true;
    }

    /**
     * Assign a new screening to a room/film at specific time.
     * 
     * @param film                Film to screen
     * @param room                Room for screening
     * @param screeningTimeString Screening time in "yyyy-MM-dd HH:mm:ss" format
     * @param currentTimeString   Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if screening was scheduled, false for invalid conditions
     */
    public boolean assignScreening(Film film, Room room, String screeningTimeString, String currentTimeString) {
        LocalDateTime screeningTime = parseDateTime(screeningTimeString);
        LocalDateTime currentTime = parseDateTime(currentTimeString);

        if (screeningTime == null || currentTime == null)
            return false;
        if (!currentTime.isBefore(screeningTime))
            return false;
        if (!films.contains(film) || !rooms.contains(room))
            return false;
        if (!isRoomAvailable(room, screeningTimeString))
            return false;

        Screening screening = new Screening(film, room, screeningTime);
        screenings.add(screening);
        film.addScreening(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancel a future screening.
     * 
     * @param screening         Screening to cancel
     * @param currentTimeString Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if screening was canceled, false for invalid conditions
     */
    public boolean cancelScreening(Screening screening, String currentTimeString) {
        LocalDateTime currentTime = parseDateTime(currentTimeString);
        if (currentTime == null || !screenings.contains(screening)) {
            return false;
        }

        if (screening.getScreeningTime().isAfter(currentTime)) {
            removeScreening(screening);
            return true;
        }
        return false;
    }

    // Helper to remove screening from all associations
    private void removeScreening(Screening screening) {
        screenings.remove(screening);
        screening.getFilm().removeScreening(screening);
        screening.getRoom().removeScreening(screening);
    }

    // Getters and setters
    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}

class Room {
    private String id;
    private List<Screening> screenings = new ArrayList<>();

public Room() {
    }
    public Room(String id) {
        this.id = id;
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public boolean removeScreening(Screening screening) {
        return screenings.remove(screening);
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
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

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public boolean removeScreening(Screening screening) {
        return screenings.remove(screening);
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}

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

    // Getters and setters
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

    public LocalDateTime getScreeningTime() {
        return screeningTime;
    }

    public void setScreeningTime(LocalDateTime screeningTime) {
        this.screeningTime = screeningTime;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 17:31:46
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
