import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
            return false; // Room already exists
        }
        rooms.add(room);
        return true; // Room added successfully
    }

    /**
     * Checks if a room is available at a given time.
     * 
     * @param room The room to check.
     * @param time The time to check availability (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the room is available, false otherwise.
     */
    public boolean isRoomAvailable(Room room, String time) {
        if (!rooms.contains(room)) {
            return false; // Room not registered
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
            return false; // Film already exists
        }
        films.add(film);
        return true; // Film added successfully
    }

    /**
     * Removes a film and its future screenings from the cinema.
     * 
     * @param film        The film to be removed.
     * @param currentTime The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the film was removed successfully, false if it does not
     *         exist.
     */
    public boolean removeFilm(Film film, String currentTime) {
        if (!films.contains(film)) {
            return false; // Film does not exist
        }
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        film.removeFutureScreenings(now);
        films.remove(film);
        return true; // Film removed successfully
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * 
     * @param film          The film to be screened.
     * @param room          The room where the film will be screened.
     * @param screeningTime The time of the screening (format: yyyy-MM-dd HH:mm:ss).
     * @param currentTime   The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, String screeningTime, String currentTime) {
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        LocalDateTime screeningDateTime = LocalDateTime.parse(screeningTime,
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        if (now.isAfter(screeningDateTime) || !films.contains(film) || !rooms.contains(room)) {
            return false; // Invalid conditions
        }
        Screening screening = new Screening(screeningDateTime, film);
        room.addScreening(screening);
        film.addScreening(screening);
        return true; // Screening assigned successfully
    }

    /**
     * Cancels a future screening.
     * 
     * @param screening   The screening to be canceled.
     * @param currentTime The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, String currentTime) {
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        if (screening.getScreeningTime().isBefore(now)) {
            return false; // Screening time is not in the future
        }
        screening.getRoom().removeScreening(screening);
        screening.getFilm().removeScreening(screening);
        return true; // Screening canceled successfully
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
     * Removes a screening from the room.
     * 
     * @param screening The screening to be removed.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    /**
     * Checks if the room is available at a specific time.
     * 
     * @param time The time to check availability.
     * @return true if the room is available, false if it is already booked.
     */
    public boolean isAvailable(LocalDateTime time) {
        for (Screening screening : screenings) {
            if (screening.getScreeningTime().equals(time)) {
                return false; // Room is already booked at this time
            }
        }
        return true; // Room is available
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Adds a screening for this film.
     * 
     * @param screening The screening to be added.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes future screenings of this film.
     * 
     * @param currentTime The current time to check against future screenings.
     */
    public void removeFutureScreenings(LocalDateTime currentTime) {
        screenings.removeIf(screening -> screening.getScreeningTime().isAfter(currentTime));
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
 */
class Screening {
    private LocalDateTime screeningTime;
    private Film film;
    private Room room;

public Screening() {
    }
    public Screening(LocalDateTime screeningTime, Film film) {
        this.screeningTime = screeningTime;
        this.film = film;
    }

    public LocalDateTime getScreeningTime() {
        return screeningTime;
    }

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:07:21
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\
 * R155_Cinemas_sample9\src\FJC.java:109: 错误: 找不到符号
 * screening.getFilm().removeScreening(screening);
 * ^
 * 符号: 方法 removeScreening(Screening)
 * 位置: 类 Film
 * 1 个错误
 * === END COMPILE LOG ===
 */
