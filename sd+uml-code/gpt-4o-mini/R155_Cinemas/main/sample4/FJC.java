import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Cinemas {
    private List<Room> rooms;
    private List<Screening> screenings;

    public Cinemas() {
        this.rooms = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    /**
     * Add a room to the cinema. If the room is not already registered, add it and return true.
     * If the room already exists, return false.
     * @param room The room to be added.
     * @return true if the room was added successfully, false if it already exists.
     */
    public boolean addRoom(Room room) {
        for (Room r : rooms) {
            if (r.equals(room)) {
                return false; // Room already exists
            }
        }
        rooms.add(room);
        return true;
    }

    /**
     * Add a film to the cinema. If the film does not already exist, add it and return true.
     * If the film already exists, return false.
     * @param film The film to be added.
     * @return true if the film was added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film)) {
                return false; // Film already exists
            }
        }
        screenings.add(new Screening(null, film, null)); // Placeholder for future screenings
        return true;
    }

    /**
     * Remove a film from the cinema system at the specified current time,
     * and remove all of its future scheduled screenings.
     * @param film The film to be removed.
     * @param currentTime The current time for validation.
     * @return true if the film was removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        boolean removed = false;

        screenings.removeIf(screening -> {
            if (screening.getFilm().equals(film) && screening.getTime().after(currentTime)) {
                removed = true;
                return true; // Remove this screening
            }
            return false;
        });

        return removed;
    }

    /**
     * Assign a screening to a film and room at a specific screening time.
     * @param film The film to be screened.
     * @param room The room where the film will be screened.
     * @param screening The screening details including time.
     * @param currentTime The current time for validation.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.after(screening.getTime())) {
            return false; // Current time is not before screening time
        }
        
        if (!rooms.contains(room) || !screenings.contains(screening)) {
            return false; // Either room or film does not exist
        }
        
        if (!room.checkAvailability(screening.getTime())) {
            return false; // Room is not available
        }
        
        screening.setFilm(film);
        screening.setRoom(room);
        screenings.add(screening);
        return true;
    }

    /**
     * Cancel a future screening at a given current time.
     * @param screening The screening to be canceled.
     * @param currentTime The current time for validation.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (screenings.contains(screening) && screening.getTime().after(currentTime)) {
            screenings.remove(screening);
            return true; // Cancel the screening
        }
        return false; // Screening cannot be canceled
    }
}

class Room {
    private List<Date> scheduledScreenings;

    public Room() {
        this.scheduledScreenings = new ArrayList<>();
    }

    /**
     * Check if the room is available at a given time.
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        return !scheduledScreenings.contains(time);
    }

    // Add the scheduled screening time
    public void addScreeningTime(Date time) {
        scheduledScreenings.add(time);
    }

    // Remove the scheduled screening time
    public void removeScreeningTime(Date time) {
        scheduledScreenings.remove(time);
    }
}

class Film {
    // Film properties can be added here
}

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

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public void setTime(Date time) {
        this.time = time;
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:04:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R155_Cinemas_sample4\src\FJC.java:58: 错误: 从lambda 表达式引用的本地变量必须是最终变量或实际上的最终变量
                removed = true;
                ^
1 个错误
=== END COMPILE LOG ===*/
