package cinema management;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Cinema {
    private List<Room> rooms;
    private List<Screening> screenings;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    /**
     * Adds a new room to the cinema if it doesn't exist.
     * @param room The room to add.
     * @return true if the room was added, false if it already existed.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Adds a new film to the cinema if it doesn't exist.
     * @param film The film to add.
     * @return true if the film was added, false if it already existed.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes all future screenings for a film and returns true if removed.
     * @param film The film to remove.
     * @param currentTime The current time.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }

        // Remove all screenings for this film with time >= currentTime
        List<Screening> toRemove = new ArrayList<>();
        for (Screening screening : screenings) {
            if (screening.getFilm() == film && screening.getTime() >= currentTime) {
                toRemove.add(screening);
            }
        }
        for (Screening screening : toRemove) {
            screenings.remove(screening);
        }

        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to assign.
     * @param room The room to assign.
     * @param screening The screening details.
     * @param currentTime The current time.
     * @return true if assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime >= screening.getTime()) {
            return false;
        }

        if (!checkRoomAvailability(room, currentTime)) {
            return false;
        }

        // Check if the film already has a screening at this room at this time
        for (Screening existing : screenings) {
            if (existing.getFilm() == film && existing.getRoom() == room && existing.getTime() == currentTime) {
                return false;
            }
        }

        // Add the new screening
        screenings.add(screening);
        return true;
    }

    /**
     * Cancels a future screening at a given current time.
     * @param screening The screening to cancel.
     * @param currentTime The current time.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (screenings.contains(screening)) {
            if (screening.getTime() > currentTime) {
                screenings.remove(screening);
                return true;
            }
        }
        return false;
    }

    private boolean checkRoomAvailability(Room room, Date currentTime) {
        for (Screening screening : screenings) {
            if (screening.getRoom() == room && screening.getTime() == currentTime) {
                return false;
            }
        }
        return true;
    }
}

 class Room {
    private String roomId;

    public Room(String roomId) {
        this.roomId = roomId;
    }

    /**
     * Checks if the room is available at the given time.
     * @param time The time to check.
     * @return true if available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        for (Screening screening : screenings) {
            if (screening.getRoom() == this) && screening.getTime() == time) {
                return false;
            }
        }
        return true;
    }
}

 class Film {
    private String title;

    public Film(String title) {
        this.title = title;
    }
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

    // Getters and Setters (omitted for brevity)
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
2025-06-29 03:13:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample7\src\FJC.java:1: 错误: 需要';'
package cinema management;
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample7\src\FJC.java:136: 错误: 非法的表达式开始
            if (screening.getRoom() == this) && screening.getTime() == time) {
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample7\src\FJC.java:136: 错误: 需要';'
            if (screening.getRoom() == this) && screening.getTime() == time) {
                                                                           ^
3 个错误
=== END COMPILE LOG ===*/
