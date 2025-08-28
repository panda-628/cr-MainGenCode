import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();
    private List<Film> films = new ArrayList<>();

    /**
     * Adds a room to the cinema if not already registered.
     * @param room Room to add
     * @return true if added successfully, false if room exists
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) return false;
        rooms.add(room);
        return true;
    }

    /**
     * Checks room availability considering cinema registration and time conflicts
     * @param room Room to check
     * @param time Target time in Date format
     * @return true if available and registered, false otherwise
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        return rooms.contains(room) && room.checkAvailability(time);
    }

    /**
     * Adds a film to the cinema if not already exists
     * @param film Film to add
     * @return true if added successfully, false if film exists
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) return false;
        films.add(film);
        return true;
    }

    /**
     * Removes film and its future screenings from the cinema system
     * @param film Film to remove
     * @param currentTime Threshold time for screening removal
     * @return true if removed successfully, false if film not found
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.remove(film)) return false;
        
        List<Screening> toRemove = new ArrayList<>();
        for (Screening s : film.getScreenings()) {
            if (s.getTime().compareTo(currentTime) >= 0) {
                toRemove.add(s);
            }
        }
        
        for (Screening s : toRemove) {
            screenings.remove(s);
            s.getRoom().getScreenings().remove(s);
            s.setFilm(null);
        }
        return true;
    }

    /**
     * Assigns screening after validating time order and availability
     * @param film Film to screen
     * @param room Theater room
     * @param screening Screening instance
     * @param currentTime Validation timestamp
     * @return true if assignment succeeded
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.after(screening.getTime())) return false;
        if (!films.contains(film) || !rooms.contains(room)) return false;
        if (!room.checkAvailability(screening.getTime())) return false;

        screening.setFilm(film);
        screening.setRoom(room);
        screenings.add(screening);
        return true;
    }

    /**
     * Cancels future screenings after validation
     * @param screening Screening to cancel
     * @param currentTime Validation timestamp
     * @return true if cancellation succeeded
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) return false;
        if (screening.getTime().compareTo(currentTime) <= 0) return false;

        screenings.remove(screening);
        screening.setFilm(null);
        screening.setRoom(null);
        return true;
    }

    // Getters for test access
    public List<Room> getRooms() { return new ArrayList<>(rooms); }
    public List<Screening> getScreenings() { return new ArrayList<>(screenings); }
    public List<Film> getFilms() { return new ArrayList<>(films); }
}

class Room {
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Checks for time slot availability
     * @param time Target time to check
     * @return true if no screening exists at this time
     */
    public boolean checkAvailability(Date time) {
        for (Screening s : screenings) {
            if (s.getTime().equals(time)) return false;
        }
        return true;
    }

    // Getters/setters for bidirectional management
    public List<Screening> getScreenings() { return screenings; }
    public void setScreenings(List<Screening> screenings) { this.screenings = screenings; }
}

class Film {
    private List<Screening> screenings = new ArrayList<>();

    // Getters/setters for bidirectional management
    public List<Screening> getScreenings() { return screenings; }
    public void setScreenings(List<Screening> screenings) { this.screenings = screenings; }
}

class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Date getTime() { return time; }
    public void setTime(Date time) { this.time = time; }

    public Film getFilm() { return film; }
    public void setFilm(Film newFilm) {
        if (this.film != null) this.film.getScreenings().remove(this);
        this.film = newFilm;
        if (newFilm != null) newFilm.getScreenings().add(this);
    }

    public Room getRoom() { return room; }
    public void setRoom(Room newRoom) {
        if (this.room != null) this.room.getScreenings().remove(this);
        this.room = newRoom;
        if (newRoom != null) newRoom.getScreenings().add(this);
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:32:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
