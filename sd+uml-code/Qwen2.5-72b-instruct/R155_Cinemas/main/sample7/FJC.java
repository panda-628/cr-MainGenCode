import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a cinema with rooms, films, and screenings.
 */
 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it is not already registered.
     * @param room The room to add.
     * @return true if the room was added successfully, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Adds a film to the cinema if it is not already registered.
     * @param film The film to add.
     * @return true if the film was added successfully, false if it already exists.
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
     * Removes a film and all its future screenings from the cinema system.
     * @param film The film to remove.
     * @param currentTime The current time.
     * @return true if the film was removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        boolean removed = false;
        screenings.removeIf(screening -> {
            if (screening.getFilm().equals(film) && screening.getTime().after(currentTime)) {
                removed = true;
                return true;
            }
            return false;
        });
        return removed;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to screen.
     * @param room The room where the screening will take place.
     * @param screening The screening details.
     * @param currentTime The current time.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!rooms.contains(room) || !screening.getTime().after(currentTime)) {
            return false;
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false;
        }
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
        if (!screenings.contains(screening) || !screening.getTime().after(currentTime)) {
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
 * Represents a cinema room.
 */
 class Room {
    /**
     * Checks if the room is available at a specific time.
     * @param time The time to check.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        // Logic to check availability (e.g., against existing screenings)
        return true; // Placeholder for actual logic
    }
}

/**
 * Represents a film.
 */
 class Film {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

/**
 * Represents a screening event.
 */
 class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Date time, Film film, Room room) {
        this.time = time;
        this.film = film;
        this.room = room;
    }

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
}
/*=== COMPILE LOG ===
2025-07-02 15:37:34
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R155_Cinemas_sample12\src\FJC.java:49: 错误: 从lambda 表达式引用的本地变量必须是最终变量或实际上的最终变量
                removed = true;
                ^
1 个错误
=== END COMPILE LOG ===*/
