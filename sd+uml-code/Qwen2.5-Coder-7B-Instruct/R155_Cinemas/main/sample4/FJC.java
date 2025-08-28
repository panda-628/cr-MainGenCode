import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a cinema system with multiple rooms and films.
 */
 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema. If the room is not already registered, add it and return true. If the room already exists, return false.
     * @param room The room to be added.
     * @return true if the room is added successfully, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Checks a room’s availability at a given time. Check if the room is already added to the cinema and assigned for another screening at the given time.
     * @param room The room to check.
     * @param time The time to check availability.
     * @return true if the room is available, false if the room is already assigned or the inputs are invalid.
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        if (!rooms.contains(room)) {
            return false;
        }
        for (Screening screening : screenings) {
            if (screening.getRoom().equals(room) && screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a film to the cinema. If the film does not already exist, add it and return true. If the film already exists, return false.
     * @param film The film to be added.
     * @return true if the film is added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        // Assuming Film class has a unique identifier or some method to check uniqueness
        return screenings.stream().noneMatch(screening -> screening.getFilm().equals(film));
    }

    /**
     * Removes a film from the cinema system at the specified current time, and remove all of its future scheduled screenings.
     * @param film The film to remove.
     * @param currentTime The current time.
     * @return true if the film is removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        screenings.removeIf(screening -> screening.getFilm().equals(film) && screening.getTime().after(currentTime));
        return screenings.stream().noneMatch(screening -> screening.getFilm().equals(film));
    }

    /**
     * Assigns a screening to a film and room at a specific screening time and current time.
     * @param film The film to screen.
     * @param room The room to screen in.
     * @param screening The screening details.
     * @param currentTime The current time.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.after(screening.getTime())) {
            return false;
        }
        if (!checkRoomAvailability(room, screening.getTime())) {
            return false;
        }
        screenings.add(screening);
        screening.setFilm(film);
        screening.setRoom(room);
        film.addScreening(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening at a given current time.
     * @param screening The screening to cancel.
     * @param currentTime The current time.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (screening.getTime().after(currentTime)) {
            screenings.remove(screening);
            screening.getFilm().removeScreening(screening);
            screening.getRoom().removeScreening(screening);
            return true;
        }
        return false;
    }

    // Getters and setters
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

class Room {
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Checks if the room is available at a given time.
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    // Getters and setters
    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}

class Film {
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a screening to the film.
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from the film.
     * @param screening The screening to remove.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    // Getters and setters
    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}

class Screening {
    private Date time;
    private Film film;
    private Room room;

    /**
     * Gets the screening time.
     * @return The screening time.
     */
    public Date getTime() {
        return time;
    }

    /**
     * Sets the screening time.
     * @param time The screening time.
     */
    public void setTime(Date time) {
        this.time = time;
    }

    /**
     * Gets the film being screened.
     * @return The film.
     */
    public Film getFilm() {
        return film;
    }

    /**
     * Sets the film being screened.
     * @param film The film.
     */
    public void setFilm(Film film) {
        this.film = film;
    }

    /**
     * Gets the room where the screening is held.
     * @return The room.
     */
    public Room getRoom() {
        return room;
    }

    /**
     * Sets the room where the screening is held.
     * @param room The room.
     */
    public void setRoom(Room room) {
        this.room = room;
    }
}
/*=== COMPILE LOG ===
2025-06-29 13:36:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-Coder-7B-Instruct\R155_Cinemas_sample4\src\FJC.java:83: 错误: 找不到符号
        room.addScreening(screening);
            ^
  符号:   方法 addScreening(Screening)
  位置: 类型为Room的变量 room
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-Coder-7B-Instruct\R155_Cinemas_sample4\src\FJC.java:97: 错误: 找不到符号
            screening.getRoom().removeScreening(screening);
                               ^
  符号:   方法 removeScreening(Screening)
  位置: 类 Room
2 个错误
=== END COMPILE LOG ===*/
