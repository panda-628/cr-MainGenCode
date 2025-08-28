import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Film {
    private List<Screening> screenings = new ArrayList<>();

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
     * Check availability of this room at specified time
     * 
     * @param time Target screening time to check
     * @return true if no screening exists at this time
     */
    public boolean checkAvailability(Date time) {
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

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

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public Film getFilm() {
        return film;
    }

    /**
     * Update film association with bidirectional synchronization
     * 
     * @param newFilm New film to associate
     */
    public void setFilm(Film newFilm) {
        if (this.film != null) {
            this.film.getScreenings().remove(this);
        }
        this.film = newFilm;
        if (newFilm != null) {
            newFilm.getScreenings().add(this);
        }
    }

    public Room getRoom() {
        return room;
    }

    /**
     * Update room association with bidirectional synchronization
     * 
     * @param newRoom New room to associate
     */
    public void setRoom(Room newRoom) {
        if (this.room != null) {
            this.room.getScreenings().remove(this);
        }
        this.room = newRoom;
        if (newRoom != null) {
            newRoom.getScreenings().add(this);
        }
    }
}

class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public Cinemas() {
        dateFormat.setLenient(false);
    }

    /**
     * Add a room to cinema registry
     * 
     * @param room Room to add
     * @return true if added, false if duplicate
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Add a film to cinema registry
     * 
     * @param film Film to add
     * @return true if added, false if duplicate
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Check room availability considering both registration status and schedule
     * conflicts
     * 
     * @param room    Room to check
     * @param timeStr Time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if available and valid inputs
     */
    public boolean checkRoomAvailability(Room room, String timeStr) {
        Date time = parseTime(timeStr);
        return time != null && rooms.contains(room) && room.checkAvailability(time);
    }

    /**
     * Remove film and its future screenings
     * 
     * @param film           Film to remove
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if removed, false if invalid time or film not found
     */
    public boolean removeFilm(Film film, String currentTimeStr) {
        Date currentTime = parseTime(currentTimeStr);
        if (currentTime == null || !films.remove(film)) {
            return false;
        }

        List<Screening> toRemove = new ArrayList<>();
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film) && screening.getTime().compareTo(currentTime) >= 0) {
                toRemove.add(screening);
            }
        }

        for (Screening screening : toRemove) {
            screenings.remove(screening);
            screening.setFilm(null);
            screening.setRoom(null);
        }
        return true;
    }

    /**
     * Assign screening after validating temporal constraints and availability
     * 
     * @param film           Film to screen
     * @param room           Room to use
     * @param screening      Screening instance to add
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if assignment succeeded
     */
    public boolean assignScreening(Film film, Room room, Screening screening, String currentTimeStr) {
        Date currentTime = parseTime(currentTimeStr);
        Date screeningTime = screening.getTime();
        if (currentTime == null || screeningTime == null)
            return false;

        if (currentTime.compareTo(screeningTime) >= 0 ||
                !films.contains(film) ||
                !rooms.contains(room) ||
                !room.checkAvailability(screeningTime)) {
            return false;
        }

        screening.setFilm(film);
        screening.setRoom(room);
        screenings.add(screening);
        return true;
    }

    /**
     * Cancel future screening
     * 
     * @param screening      Screening to cancel
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if cancellation succeeded
     */
    public boolean cancelScreening(Screening screening, String currentTimeStr) {
        Date currentTime = parseTime(currentTimeStr);
        if (currentTime == null ||
                !screenings.contains(screening) ||
                currentTime.compareTo(screening.getTime()) >= 0) {
            return false;
        }

        screenings.remove(screening);
        screening.setFilm(null);
        screening.setRoom(null);
        return true;
    }

    private Date parseTime(String timeStr) {
        try {
            return dateFormat.parse(timeStr);
        } catch (ParseException e) {
            return null;
        }
    }

    // Getters and setters for testing
    public List<Room> getRooms() {
        return rooms;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public List<Film> getFilms() {
        return films;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-27 13:28:37
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
