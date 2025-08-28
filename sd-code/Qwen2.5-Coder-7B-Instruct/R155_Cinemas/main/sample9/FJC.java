import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a cinema with multiple rooms and films.
 */
class Cinema {
    private List<Room> rooms;
    private List<Film> films;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * 
     * @param room The room to be added.
     * @return true if the room is added successfully, false otherwise.
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Checks if a room is available at the given time.
     * 
     * @param roomName The name of the room.
     * @param time     The time to check availability (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the room is available, false otherwise.
     */
    public boolean isRoomAvailable(String roomName, String time) {
        LocalDateTime screeningTime = LocalDateTime.parse(time);
        for (Room room : rooms) {
            if (room.getName().equals(roomName)) {
                for (Screening screening : room.getScreenings()) {
                    if (screening.getScreeningTime().equals(screeningTime)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * 
     * @param film The film to be added.
     * @return true if the film is added successfully, false otherwise.
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film and all its future screenings.
     * 
     * @param filmName    The name of the film.
     * @param currentTime The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the film is removed successfully, false otherwise.
     */
    public boolean removeFilm(String filmName, String currentTime) {
        LocalDateTime currentTimeParse = LocalDateTime.parse(currentTime);
        for (Film film : films) {
            if (film.getName().equals(filmName)) {
                film.getScreenings().removeIf(screening -> screening.getScreeningTime().isAfter(currentTimeParse));
                films.remove(film);
                return true;
            }
        }
        return false;
    }

    /**
     * Assigns a screening to a film and room.
     * 
     * @param roomName      The name of the room.
     * @param filmName      The name of the film.
     * @param screeningTime The screening time (format: yyyy-MM-dd HH:mm:ss).
     * @param currentTime   The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(String roomName, String filmName, String screeningTime, String currentTime) {
        LocalDateTime currentTimeParse = LocalDateTime.parse(currentTime);
        LocalDateTime screeningTimeParse = LocalDateTime.parse(screeningTime);
        Room room = findRoomByName(roomName);
        Film film = findFilmByName(filmName);
        if (room != null && film != null && room.isAvailable(screeningTimeParse)
                && currentTimeParse.isBefore(screeningTimeParse)) {
            Screening screening = new Screening();
            screening.setRoom(room);
            screening.setFilm(film);
            screening.setScreeningTime(screeningTimeParse);
            room.addScreening(screening);
            film.addScreening(screening);
            return true;
        }
        return false;
    }

    /**
     * Cancels a future screening.
     * 
     * @param screeningTime The screening time to cancel (format: yyyy-MM-dd
     *                      HH:mm:ss).
     * @param currentTime   The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(String screeningTime, String currentTime) {
        LocalDateTime currentTimeParse = LocalDateTime.parse(currentTime);
        LocalDateTime screeningTimeParse = LocalDateTime.parse(screeningTime);
        for (Room room : rooms) {
            for (Screening screening : room.getScreenings()) {
                if (screening.getScreeningTime().equals(screeningTimeParse)
                        && screening.getScreeningTime().isAfter(currentTimeParse)) {
                    room.removeScreening(screening);
                    screening.getFilm().removeScreening(screening);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Helper method to find a room by name.
     * 
     * @param roomName The name of the room.
     * @return The room if found, null otherwise.
     */
    private Room findRoomByName(String roomName) {
        for (Room room : rooms) {
            if (room.getName().equals(roomName)) {
                return room;
            }
        }
        return null;
    }

    /**
     * Helper method to find a film by name.
     * 
     * @param filmName The name of the film.
     * @return The film if found, null otherwise.
     */
    private Film findFilmByName(String filmName) {
        for (Film film : films) {
            if (film.getName().equals(filmName)) {
                return film;
            }
        }
        return null;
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

    /**
     * Returns the room's name.
     * 
     * @return The room's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the room's name.
     * 
     * @param name The room's name.
     */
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
     * Checks if the room is available at the given time.
     * 
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean isAvailable(LocalDateTime time) {
        for (Screening screening : screenings) {
            if (screening.getScreeningTime().equals(time)) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a film shown in the cinema.
 */
class Film {
    private String name;
    private List<Screening> screenings;

public Film() {
        this.screenings = new ArrayList<>();
    }
    public Film(String name) {
        this.name = name;
        this.screenings = new ArrayList<>();
    }

    /**
     * Returns the film's name.
     * 
     * @return The film's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the film's name.
     * 
     * @param name The film's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a screening to the film.
     * 
     * @param screening The screening to be added.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from the film.
     * 
     * @param screening The screening to be removed.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }
}

/**
 * Represents a screening of a film in a room.
 */
class Screening {
    private Room room;
    private Film film;
    private LocalDateTime screeningTime;

    /**
     * Sets the room where the screening takes place.
     * 
     * @param room The room where the screening takes place.
     */
public Screening() {
    }
    public void setRoom(Room room) {
        this.room = room;
    }

    /**
     * Sets the film being shown.
     * 
     * @param film The film being shown.
     */
    public void setFilm(Film film) {
        this.film = film;
    }

    /**
     * Sets the screening time.
     * 
     * @param time The screening time.
     */
    public void setScreeningTime(LocalDateTime time) {
        this.screeningTime = time;
    }

    /**
     * Returns the room where the screening takes place.
     * 
     * @return The room where the screening takes place.
     */
    public Room getRoom() {
        return room;
    }

    /**
     * Returns the film being shown.
     * 
     * @return The film being shown.
     */
    public Film getFilm() {
        return film;
    }

    /**
     * Returns the screening time.
     * 
     * @return The screening time.
     */
    public LocalDateTime getScreeningTime() {
        return screeningTime;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:16:44
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample9\src\FJC.java:40: 错误: 找不到符号
 * for (Screening screening : room.getScreenings()) {
 * ^
 * 符号: 方法 getScreenings()
 * 位置: 类型为Room的变量 room
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample9\src\FJC.java:74: 错误: 找不到符号
 * film.getScreenings().removeIf(screening ->
 * screening.getScreeningTime().isAfter(currentTimeParse));
 * ^
 * 符号: 方法 getScreenings()
 * 位置: 类型为Film的变量 film
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample9\src\FJC.java:117: 错误: 找不到符号
 * for (Screening screening : room.getScreenings()) {
 * ^
 * 符号: 方法 getScreenings()
 * 位置: 类型为Room的变量 room
 * 3 个错误
 * === END COMPILE LOG ===
 */
