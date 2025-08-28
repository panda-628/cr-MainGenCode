import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a cinema with rooms and screenings.
 */
 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * @param room The room to add.
     * @return true if the room was added, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * @param film The film to add.
     * @return true if the film was added, false if it already exists.
     */
    public boolean addFilm(Film film) {
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Removes a film and all its future screenings from the cinema.
     * @param film The film to remove.
     * @param currentTime The current time.
     * @return true if the film was removed successfully, false if it doesn't exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        boolean filmExists = false;
        screenings.removeIf(screening -> {
            if (screening.getFilm().equals(film)) {
                filmExists = true;
                return screening.getTime().compareTo(currentTime) >= 0;
            }
            return false;
        });
        return filmExists;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to screen.
     * @param room The room to screen in.
     * @param screening The screening details.
     * @param currentTime The current time.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!rooms.contains(room) || !addFilm(film)) {
            return false;
        }
        if (screening.getTime().compareTo(currentTime) <= 0) {
            return false;
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false;
        }
        screening.setFilm(film);
        screening.setRoom(room);
        screenings.add(screening);
        return true;
    }

    /**
     * Cancels a future screening at the given current time.
     * @param screening The screening to cancel.
     * @param currentTime The current time.
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) {
            return false;
        }
        if (screening.getTime().compareTo(currentTime) <= 0) {
            return false;
        }
        screenings.remove(screening);
        return true;
    }

    // Getters and Setters
    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private String name;

    public Room(String name) {
        this.name = name;
    }

    /**
     * Checks if the room is available at a specific time.
     * @param time The time to check.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        for (Screening screening : Cinemas.this.getScreenings()) {
            if (screening.getRoom().equals(this) && screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Room room = (Room) obj;
        return name.equals(room.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}

/**
 * Represents a film.
 */
class Film {
    private String title;

    public Film(String title) {
        this.title = title;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Film film = (Film) obj;
        return title.equals(film.title);
    }

    @Override
    public int hashCode() {
        return title.hashCode();
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
 */
class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Date time) {
        this.time = time;
    }

    // Getters and Setters
    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Screening screening = (Screening) obj;
        return time.equals(screening.time) && film.equals(screening.film) && room.equals(screening.room);
    }

    @Override
    public int hashCode() {
        int result = time.hashCode();
        result = 31 * result + film.hashCode();
        result = 31 * result + room.hashCode();
        return result;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:37:31
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R155_Cinemas_sample11\src\FJC.java:49: 错误: 从lambda 表达式引用的本地变量必须是最终变量或实际上的最终变量
                filmExists = true;
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R155_Cinemas_sample11\src\FJC.java:132: 错误: 不是封闭类: Cinemas
        for (Screening screening : Cinemas.this.getScreenings()) {
                                          ^
2 个错误
=== END COMPILE LOG ===*/
