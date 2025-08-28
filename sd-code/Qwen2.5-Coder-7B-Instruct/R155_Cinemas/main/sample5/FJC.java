import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a cinema with multiple rooms and films.
 */
 class Cinema {
    private Map<String, Room> rooms;
    private Map<String, Film> films;

    /**
     * Constructs a new cinema.
     */
    public Cinema() {
        this.rooms = new HashMap<>();
        this.films = new HashMap<>();
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * @param roomName The name of the room to add.
     * @return true if the room is added successfully, false if it already exists.
     */
    public boolean addRoom(String roomName) {
        if (rooms.containsKey(roomName)) {
            return false;
        }
        rooms.put(roomName, new Room(roomName));
        return true;
    }

    /**
     * Checks if a room is available at a given time.
     * @param roomName The name of the room to check.
     * @param screeningTime The screening time to check.
     * @return true if the room is available, false otherwise.
     */
    public boolean isRoomAvailable(String roomName, LocalDateTime screeningTime) {
        Room room = rooms.get(roomName);
        if (room == null) {
            return false;
        }
        return room.isAvailable(screeningTime);
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * @param filmName The name of the film to add.
     * @return true if the film is added successfully, false if it already exists.
     */
    public boolean addFilm(String filmName) {
        if (films.containsKey(filmName)) {
            return false;
        }
        films.put(filmName, new Film(filmName));
        return true;
    }

    /**
     * Removes a film from the cinema at a specified current time and cancels all future screenings.
     * @param filmName The name of the film to remove.
     * @param currentTime The current time.
     * @return true if the film is removed successfully, false otherwise.
     */
    public boolean removeFilm(String filmName, LocalDateTime currentTime) {
        Film film = films.get(filmName);
        if (film == null) {
            return false;
        }
        for (Screening screening : film.getScreenings()) {
            if (screening.getScreeningTime().isAfter(currentTime)) {
                screening.setRoom(null);
            }
        }
        films.remove(filmName);
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific screening time.
     * @param filmName The name of the film to assign the screening to.
     * @param roomName The name of the room to assign the screening to.
     * @param screeningTime The screening time.
     * @param currentTime The current time.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(String filmName, String roomName, LocalDateTime screeningTime, LocalDateTime currentTime) {
        Film film = films.get(filmName);
        Room room = rooms.get(roomName);
        if (film == null || room == null || !room.isAvailable(screeningTime)) {
            return false;
        }
        if (!currentTime.isBefore(screeningTime)) {
            return false;
        }
        Screening screening = new Screening(film, room, screeningTime);
        film.addScreening(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening at a given current time.
     * @param screeningTime The screening time to cancel.
     * @param currentTime The current time.
     * @return true if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(LocalDateTime screeningTime, LocalDateTime currentTime) {
        for (Film film : films.values()) {
            for (Screening screening : film.getScreenings()) {
                if (screening.getScreeningTime().equals(screeningTime) && screening.getScreeningTime().isAfter(currentTime)) {
                    screening.setRoom(null);
                    return true;
                }
            }
        }
        return false;
    }

    // Getters and setters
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
}

/**
 * Represents a room in the cinema.
 */
 class Room {
    private String name;
    private List<Screening> screenings;

    /**
     * Constructs a new room.
     * @param name The name of the room.
     */
public Room() {
        this.screenings = new ArrayList<>();
    }
    public Room(String name) {
        this.name = name;
        this.screenings = new ArrayList<>();
    }

    /**
     * Checks if the room is available at a given time.
     * @param screeningTime The screening time to check.
     * @return true if the room is available, false otherwise.
     */
    public boolean isAvailable(LocalDateTime screeningTime) {
        return screenings.stream().noneMatch(screening -> screening.getScreeningTime().equals(screeningTime));
    }

    // Getters and setters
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
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }
}

/**
 * Represents a film in the cinema.
 */
 class Film {
    private String name;
    private List<Screening> screenings;

    /**
     * Constructs a new film.
     * @param name The name of the film.
     */
public Film() {
        this.screenings = new ArrayList<>();
    }
    public Film(String name) {
        this.name = name;
        this.screenings = new ArrayList<>();
    }

    // Getters and setters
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
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }
}

/**
 * Represents a screening of a film in a room.
 */
 class Screening {
    private Film film;
    private Room room;
    private LocalDateTime screeningTime;

    /**
     * Constructs a new screening.
     * @param film The film to be screened.
     * @param room The room where the screening takes place.
     * @param screeningTime The screening time.
     */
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
/*=== COMPILE LOG ===
2025-06-30 00:16:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R155_Cinemas_sample5\src\FJC.java:153: 错误: 找不到符号
        this.screenings = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 Room
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R155_Cinemas_sample5\src\FJC.java:204: 错误: 找不到符号
        this.screenings = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 Film
2 个错误
=== END COMPILE LOG ===*/
