import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

class Cinemas {
    private List<Room> rooms;
    private List<Screening> screenings;

    public Cinemas() {
        this.rooms = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    /**
     * Add a room to the cinema. If the room is not already registered, add it and
     * return true. If the room already exists, return false.
     * 
     * @param room The room to be added.
     * @return True if the room is added successfully, false otherwise.
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Check a room's availability at a given time (yyyy-MM-dd HH:mm:ss). Check if
     * the room is already added to the cinema and assigned for another screening at
     * the given time. Return true if the room is available. Return false if the
     * room is already assigned or the inputs are invalid.
     * 
     * @param room The room to check.
     * @param time The time to check availability.
     * @return True if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(Room room, String time) {
        if (!rooms.contains(room)) {
            return false;
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date screeningTime = dateFormat.parse(time);
            for (Screening screening : screenings) {
                if (screening.getRoom().equals(room) && screening.getTime().equals(screeningTime)) {
                    return false;
                }
            }
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    /**
     * Add a film to the cinema. If the film does not already exist, add it and
     * return true. If the film already exists, return false.
     * 
     * @param film The film to be added.
     * @return True if the film is added successfully, false otherwise.
     */
    public boolean addFilm(Film film) {
        if (!screenings.stream().anyMatch(screening -> screening.getFilm().equals(film))) {
            screenings.add(new Screening(film));
            return true;
        }
        return false;
    }

    /**
     * Remove a film from the cinema system at the specified current time
     * (yyyy-MM-dd HH:mm:ss), and remove all of its future scheduled screenings (the
     * screening time >= the current time). Return true if the film is removed
     * successfully. Return false if it does not exist.
     * 
     * @param film        The film to be removed.
     * @param currentTime The current time.
     * @return True if the film is removed successfully, false otherwise.
     */
    public boolean removeFilm(Film film, String currentTime) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date currentTimeDate = dateFormat.parse(currentTime);
            List<Screening> screeningsToRemove = screenings.stream()
                    .filter(screening -> screening.getFilm().equals(film) && screening.getTime().after(currentTimeDate))
                    .collect(Collectors.toList());
            screenings.removeAll(screeningsToRemove);
            return screeningsToRemove.size() > 0;
        } catch (ParseException e) {
            return false;
        }
    }

    /**
     * Assign a screening to a film and room at a specific screening time
     * (yyyy-MM-dd HH:mm:ss) and current time (yyyy-MM-dd HH:mm:ss). Verify that the
     * current time should be before (<) the screening time. Verify film added to
     * the cinema and room availability. If valid, assign the screening to the room.
     * Return true if the screening is assigned successfully. Otherwise, return
     * false.
     * 
     * @param film        The film for the screening.
     * @param room        The room for the screening.
     * @param time        The screening time.
     * @param currentTime The current time.
     * @return True if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, String time, String currentTime) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date screeningTime = dateFormat.parse(time);
            Date currentTimeDate = dateFormat.parse(currentTime);
            if (currentTimeDate.after(screeningTime)) {
                return false;
            }
            if (!rooms.contains(room) || !checkRoomAvailability(room, time)) {
                return false;
            }
            Screening screening = new Screening(film, room, screeningTime);
            screenings.add(screening);
            room.addScreening(screening);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    /**
     * Cancel a future screening at a given current time. Check if: the screening
     * exists in the cinema, the screening time is after the current time (screening
     * time > current time). Return true if canceled successfully, false otherwise.
     * 
     * @param screening   The screening to be canceled.
     * @param currentTime The current time.
     * @return True if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, String currentTime) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date currentTimeDate = dateFormat.parse(currentTime);
            if (screening.getTime().after(currentTimeDate) && screenings.contains(screening)) {
                screenings.remove(screening);
                screening.getRoom().removeScreening(screening);
                return true;
            }
            return false;
        } catch (ParseException e) {
            return false;
        }
    }
}

class Room {
    private List<Screening> screenings;

    public Room() {
        this.screenings = new ArrayList<>();
    }

    public boolean checkAvailability(String time) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date screeningTime = dateFormat.parse(time);
            for (Screening screening : screenings) {
                if (screening.getTime().equals(screeningTime)) {
                    return false;
                }
            }
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }
}

class Film {
    private String title;

    public Film(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Film film = (Film) o;
        return title.equals(film.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Film film, Room room, Date time) {
        this.film = film;
        this.room = room;
        this.time = time;
    }

    public Screening(Film film) {
        this.film = film;
        this.room = null;
        this.time = null;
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
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 13:36:20
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample5\src\FJC.java:76: 错误: 找不到符号
 * .collect(Collectors.toList());
 * ^
 * 符号: 变量 Collectors
 * 位置: 类 Cinemas
 * 1 个错误
 * === END COMPILE LOG ===
 */
