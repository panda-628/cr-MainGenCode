import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema system.
     * @param room Room to be added
     * @return true if added successfully, false if already exists
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) return false;
        rooms.add(room);
        return true;
    }

    /**
     * Checks room availability at a specific time.
     * @param room Room to check availability for
     * @param time Target time for availability check
     * @return true if room exists and is available, false otherwise
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        return rooms.contains(room) && room.checkAvailability(time);
    }

    /**
     * Adds a film to the cinema system.
     * @param film Film to be added
     * @return true if added successfully, false if already exists
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) return false;
        films.add(film);
        return true;
    }

    /**
     * Removes a film and its future screenings from the cinema system.
     * @param film Film to remove
     * @param currentTime Reference time for determining future screenings
     * @return true if removal successful, false if film not found
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) return false;
        
        List<Screening> toRemove = new ArrayList<>();
        for (Screening s : screenings) {
            if (s.getFilm().equals(film) && s.getTime().compareTo(currentTime) >= 0) {
                toRemove.add(s);
            }
        }
        
        toRemove.forEach(s -> {
            screenings.remove(s);
            s.getRoom().getScreenings().remove(s);
            s.getFilm().getScreenings().remove(s);
        });
        
        films.remove(film);
        return true;
    }

    /**
     * Assigns a screening to a film and room after validation.
     * @param film Film to associate with screening
     * @param room Room to host screening
     * @param screening Screening object with scheduled time
     * @param currentTime Reference time for validation
     * @return true if assignment successful, false otherwise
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
     * Cancels a future screening.
     * @param screening Screening to cancel
     * @param currentTime Reference time for validation
     * @return true if cancellation successful, false otherwise
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) return false;
        if (screening.getTime().before(currentTime)) return false;
        
        screenings.remove(screening);
        screening.getFilm().getScreenings().remove(screening);
        screening.getRoom().getScreenings().remove(screening);
        return true;
    }

    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }

    public List<Film> getFilms() {
        return new ArrayList<>(films);
    }

    public List<Screening> getScreenings() {
        return new ArrayList<>(screenings);
    }
}

class Room {
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Checks availability at specified time.
     * @param time Time slot to check
     * @return true if no conflicting screenings exist
     */
    public boolean checkAvailability(Date time) {
        return screenings.stream().noneMatch(s -> s.getTime().equals(time));
    }

    public List<Screening> getScreenings() {
        return new ArrayList<>(screenings);
    }
}

class Film {
    private List<Screening> screenings = new ArrayList<>();

    public List<Screening> getScreenings() {
        return new ArrayList<>(screenings);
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

    public void setFilm(Film film) {
        if (this.film != null) this.film.getScreenings().remove(this);
        this.film = film;
        if (film != null) film.getScreenings().add(this);
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        if (this.room != null) this.room.getScreenings().remove(this);
        this.room = room;
        if (room != null) room.getScreenings().add(this);
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:34:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
