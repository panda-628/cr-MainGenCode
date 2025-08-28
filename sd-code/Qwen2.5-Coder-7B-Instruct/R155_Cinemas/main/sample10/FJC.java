import java.time.LocalDateTime;
import java.util.*;

 class Cinema {
    private List<Room> rooms;
    private List<Film> films;

    public Cinema() {
        rooms = new ArrayList<>();
        films = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * @param room The room to add.
     * @return true if the room was added successfully, false if it already exists.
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
     * @param room The room to check.
     * @param time The time to check.
     * @return true if the room is available, false if it is already assigned or inputs are invalid.
     */
    public boolean isRoomAvailable(Room room, LocalDateTime time) {
        if (!rooms.contains(room)) {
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
     * Adds a film to the cinema if it doesn't already exist.
     * @param film The film to add.
     * @return true if the film was added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film and its future screenings from the cinema.
     * @param film The film to remove.
     * @param currentTime The current time.
     * @return true if the film was removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, LocalDateTime currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        for (Room room : rooms) {
            room.removeScreening(new Screening(film, null, currentTime));
        }
        return true;
    }

    /**
     * Assigns a screening to a film in a room at a specific time.
     * @param film The film to assign.
     * @param room The room to assign.
     * @param screeningTime The screening time.
     * @param currentTime The current time.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, LocalDateTime screeningTime, LocalDateTime currentTime) {
        if (!films.contains(film) || !rooms.contains(room) || screeningTime.isBefore(currentTime) || !isRoomAvailable(room, screeningTime)) {
            return false;
        }
        Screening screening = new Screening(film, room, screeningTime);
        film.addScreening(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening.
     * @param screeningTime The screening time to cancel.
     * @param currentTime The current time.
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(LocalDateTime screeningTime, LocalDateTime currentTime) {
        for (Room room : rooms) {
            for (Screening screening : room.getScreenings()) {
                if (screening.getScreeningTime().equals(screeningTime) && screeningTime.isAfter(currentTime)) {
                    screening.getRoom().removeScreening(screening);
                    screening.getFilm().removeScreening(screening);
                    return true;
                }
            }
        }
        return false;
    }
}

 class Room {
    private String name;
    private int capacity;
    private List<Screening> screenings;

public Room() {
    }
    public Room(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        screenings = new ArrayList<>();
    }

    /**
     * Adds a screening to the room.
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from the room.
     * @param screening The screening to remove.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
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
    private List<Screening> screenings;

public Film() {
    }
    public Film(String title) {
        this.title = title;
        screenings = new ArrayList<>();
    }

    /**
     * Adds a screening to the film.
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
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

    public LocalDateTime getScreeningTime() {
        return screeningTime;
    }

    public void setScreeningTime(LocalDateTime screeningTime) {
        this.screeningTime = screeningTime;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:16:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R155_Cinemas_sample10\src\FJC.java:103: 错误: 找不到符号
                    screening.getFilm().removeScreening(screening);
                                       ^
  符号:   方法 removeScreening(Screening)
  位置: 类 Film
1 个错误
=== END COMPILE LOG ===*/
