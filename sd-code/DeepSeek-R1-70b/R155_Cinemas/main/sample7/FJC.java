import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Screening in the cinema system.
 */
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

    // Getters and Setters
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

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }
}

/**
 * Represents a Room in the cinema.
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

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }

    public void addScreening(Screening screening) {
        this.screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        this.screenings.remove(screening);
    }
}

/**
 * Represents a Film in the cinema system.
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

    // Getters and Setters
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

    public void addScreening(Screening screening) {
        this.screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        this.screenings.remove(screening);
    }
}

/**
 * Represents a Cinema with rooms, films, and screenings management.
 */
class Cinema {
    private List<Room> rooms;
    private List<Film> films;
    private List<Screening> screenings;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * 
     * @param room The room to be added
     * @return true if added successfully, false otherwise
     */
    public boolean addRoom(Room room) {
        for (Room existingRoom : rooms) {
            if (existingRoom.getName().equals(room.getName())) {
                return false;
            }
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks if a room is available at a specific time.
     * 
     * @param room    The room to check
     * @param timeStr The time to check in "yyyy-MM-dd HH:mm:ss" format
     * @return true if available, false otherwise
     */
    public boolean isRoomAvailable(Room room, String timeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime time = LocalDateTime.parse(timeStr, formatter);

            if (!rooms.contains(room)) {
                return false;
            }

            for (Screening screening : room.getScreenings()) {
                if (screening.getTime().equals(time)) {
                    return false;
                }
            }
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * 
     * @param film The film to be added
     * @return true if added successfully, false otherwise
     */
    public boolean addFilm(Film film) {
        for (Film existingFilm : films) {
            if (existingFilm.getTitle().equals(film.getTitle())) {
                return false;
            }
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and all its future screenings from the cinema system.
     * 
     * @param film           The film to remove
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if removed successfully, false otherwise
     */
    public boolean removeFilm(Film film, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr);

            if (!films.contains(film)) {
                return false;
            }

            films.remove(film);

            for (Screening screening : new ArrayList<>(screenings)) {
                if (screening.getFilm().equals(film) &&
                        screening.getTime().isAfter(currentTime)) {
                    removeScreening(screening);
                }
            }
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Assigns a screening to a film and room after validating all conditions.
     * 
     * @param film             The film to assign
     * @param room             The room to assign
     * @param screeningTimeStr Screening time in "yyyy-MM-dd HH:mm:ss" format
     * @param currentTimeStr   Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if assigned successfully, false otherwise
     */
    public boolean assignScreening(Film film, Room room, String screeningTimeStr, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime screeningTime = LocalDateTime.parse(screeningTimeStr);
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr);

            if (film == null || room == null) {
                return false;
            }

            if (!films.contains(film) || !rooms.contains(room)) {
                return false;
            }

            if (!currentTime.isBefore(screeningTime)) {
                return false;
            }

            if (!isRoomAvailable(room, screeningTimeStr)) {
                return false;
            }

            Screening screening = new Screening(film, room, screeningTime);
            screenings.add(screening);
            film.addScreening(screening);
            room.addScreening(screening);

            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Cancels a future screening if it exists and is after the current time.
     * 
     * @param screening      The screening to cancel
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancelScreening(Screening screening, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr);

            if (screening == null) {
                return false;
            }

            if (!screenings.contains(screening)) {
                return false;
            }

            if (screening.getTime().isAfter(currentTime)) {
                screenings.remove(screening);
                screening.getFilm().removeScreening(screening);
                screening.getRoom().removeScreenings.remove(screening);
                return true;
            }
            return false;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Helper method to remove screenings from room
    private void removeScreening(Screening screening) {
        screenings.remove(screening);
        Film film = screening.getFilm();
        film.removeScreening(screening);
        Room room = screening.getRoom();
        room.getScreenings().remove(screening);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 20:44:00
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-
 * DeepSeek-R1-70b\R155_Cinemas_sample7\src\FJC.java:246: 错误: 找不到符号
 * screening.getRoom().removeScreenings.remove(screening);
 * ^
 * 符号: 变量 removeScreenings
 * 位置: 类 Room
 * 1 个错误
 * === END COMPILE LOG ===
 */
