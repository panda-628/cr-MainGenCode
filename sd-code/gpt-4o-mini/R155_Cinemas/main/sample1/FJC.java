import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a cinema containing multiple rooms and films.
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
     * @return True if the room was added, false if it was already present.
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Checks if a room is available at a given time.
     * 
     * @param room The room to check.
     * @param time The time to check availability in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the room is available, false otherwise.
     */
    public boolean isRoomAvailable(Room room, String time) {
        LocalDateTime screeningTime = LocalDateTime.parse(time, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        if (!rooms.contains(room)) {
            return false; // Room not registered
        }
        return room.isAvailable(screeningTime);
    }

    /**
     * Adds a film to the cinema.
     * 
     * @param film The film to be added.
     * @return True if the film was added, false if it was already present.
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film from the cinema system.
     * 
     * @param film        The film to remove.
     * @param currentTime The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the film was removed successfully, false if it does not
     *         exist.
     */
    public boolean removeFilm(Film film, String currentTime) {
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        if (films.contains(film)) {
            films.remove(film);
            film.removeFutureScreenings(now);
            return true;
        }
        return false;
    }

    /**
     * Assigns a screening to a film and room.
     * 
     * @param film          The film to assign.
     * @param room          The room to assign the film to.
     * @param screeningTime The screening time in "yyyy-MM-dd HH:mm:ss" format.
     * @param currentTime   The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, String screeningTime, String currentTime) {
        LocalDateTime screeningDateTime = LocalDateTime.parse(screeningTime,
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        if (now.isBefore(screeningDateTime) && films.contains(film) && rooms.contains(room)
                && room.isAvailable(screeningDateTime)) {
            Screening screening = new Screening(screeningDateTime, room, film);
            room.addScreening(screening);
            film.addScreening(screening);
            return true;
        }
        return false;
    }

    /**
     * Cancels a future screening.
     * 
     * @param screening   The screening to cancel.
     * @param currentTime The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, String currentTime) {
        LocalDateTime now = LocalDateTime.parse(currentTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        if (screening != null && screening.getScreeningTime().isAfter(now)) {
            screening.getRoom().removeScreening(screening);
            screening.getFilm().removeScreening(screening);
            return true;
        }
        return false;
    }
}

/**
 * Represents a room in a cinema.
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

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    /**
     * Checks if the room is available at a given time.
     * 
     * @param time The time to check availability.
     * @return True if the room is available, false otherwise.
     */
    public boolean isAvailable(LocalDateTime time) {
        for (Screening screening : screenings) {
            if (screening.getScreeningTime().equals(time)) {
                return false; // Room is already booked
            }
        }
        return true;
    }

    /**
     * Adds a screening to the room.
     * 
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from the room.
     * 
     * @param screening The screening to remove.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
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

    public void setFilmId(String filmId) {
        this.filmId = filmId;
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
     * Removes a future screening from the film.
     * 
     * @param currentTime The current time to compare against.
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
    private Room room;
    private Film film;

public Screening() {
    }
    public Screening(LocalDateTime screeningTime, Room room, Film film) {
        this.screeningTime = screeningTime;
        this.room = room;
        this.film = film;
    }

    public LocalDateTime getScreeningTime() {
        return screeningTime;
    }

    public Room getRoom() {
        return room;
    }

    public Film getFilm() {
        return film;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:07:15
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\
 * R155_Cinemas_sample1\src\FJC.java:105: 错误: 找不到符号
 * screening.getFilm().removeScreening(screening);
 * ^
 * 符号: 方法 removeScreening(Screening)
 * 位置: 类 Film
 * 1 个错误
 * === END COMPILE LOG ===
 */
