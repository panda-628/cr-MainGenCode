import java.time.LocalDateTime;
import java.util.*;

 class Cinema {
    private Map<String, Room> rooms;
    private Map<String, Film> films;

    public Cinema() {
        this.rooms = new HashMap<>();
        this.films = new HashMap<>();
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * @param room The room to add.
     * @return true if the room is added successfully, false otherwise.
     */
    public boolean addRoom(Room room) {
        if (rooms.containsKey(room.getName())) {
            return false;
        }
        rooms.put(room.getName(), room);
        return true;
    }

    /**
     * Checks if a room is available at a given time.
     * @param roomName The name of the room.
     * @param time The time to check for availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(String roomName, LocalDateTime time) {
        Room room = rooms.get(roomName);
        if (room == null) {
            return false;
        }
        for (Screening screening : room.getScreenings()) {
            if (screening.getScreeningTime().isEqual(time) || screening.getScreeningTime().isBefore(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * @param film The film to add.
     * @return true if the film is added successfully, false otherwise.
     */
    public boolean addFilm(Film film) {
        if (films.containsKey(film.getName())) {
            return false;
        }
        films.put(film.getName(), film);
        return true;
    }

    /**
     * Removes a film and all its future screenings.
     * @param film The film to remove.
     * @param currentTime The current time to remove future screenings.
     * @return true if the film is removed successfully, false otherwise.
     */
    public boolean removeFilm(Film film, LocalDateTime currentTime) {
        if (!films.containsKey(film.getName())) {
            return false;
        }
        film.removeScreenings(currentTime);
        films.remove(film.getName());
        return true;
    }

    /**
     * Assigns a screening to a film and room.
     * @param film The film to assign the screening to.
     * @param room The room to assign the screening to.
     * @param screeningTime The time of the screening.
     * @param currentTime The current time.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, LocalDateTime screeningTime, LocalDateTime currentTime) {
        if (!films.containsKey(film.getName()) || !rooms.containsKey(room.getName())) {
            return false;
        }
        if (currentTime.isAfter(screeningTime)) {
            return false;
        }
        if (!room.checkAvailability(screeningTime)) {
            return false;
        }
        Screening screening = new Screening(film, room, screeningTime);
        film.addScreening(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening.
     * @param film The film to cancel the screening for.
     * @param currentTime The current time.
     * @return true if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Film film, LocalDateTime currentTime) {
        if (!films.containsKey(film.getName())) {
            return false;
        }
        for (Screening screening : film.getScreenings()) {
            if (screening.getScreeningTime().isAfter(currentTime)) {
                screening.cancel();
                film.removeScreening(screening);
                room.removeScreening(screening);
                return true;
            }
        }
        return false;
    }
}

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

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    /**
     * Checks if the room is available at a given time.
     * @param time The time to check for availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(LocalDateTime time) {
        for (Screening screening : screenings) {
            if (screening.getScreeningTime().isEqual(time) || screening.getScreeningTime().isBefore(time)) {
                return false;
            }
        }
        return true;
    }
}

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

    public String getName() {
        return name;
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

    /**
     * Removes all future screenings.
     * @param currentTime The current time.
     */
    public void removeScreenings(LocalDateTime currentTime) {
        screenings.removeIf(screening -> screening.getScreeningTime().isAfter(currentTime));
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

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDateTime getScreeningTime() {
        return screeningTime;
    }

    /**
     * Assigns the screening to the film and room.
     */
    public void assign() {
        film.addScreening(this);
        room.addScreening(this);
    }

    /**
     * Cancels the future screening.
     */
    public void cancel() {
        film.removeScreening(this);
        room.removeScreening(this);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:16:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R155_Cinemas_sample7\src\FJC.java:111: 错误: 找不到符号
                room.removeScreening(screening);
                ^
  符号:   变量 room
  位置: 类 Cinema
1 个错误
=== END COMPILE LOG ===*/
