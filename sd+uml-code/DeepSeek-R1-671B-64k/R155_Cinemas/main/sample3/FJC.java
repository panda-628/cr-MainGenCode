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

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }

    /**
     * Checks availability of this room at specified time.
     * @param time Target time to check for existing screenings
     * @return true if no screenings exist at this time, false otherwise
     */
    public boolean checkAvailability(Date time) {
        return screenings.stream().noneMatch(s -> s.getTime().equals(time));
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
        if (this.film != null) {
            this.film.getScreenings().remove(this);
        }
        this.film = film;
        if (film != null) {
            film.getScreenings().add(this);
        }
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        if (this.room != null) {
            this.room.getScreenings().remove(this);
        }
        this.room = room;
        if (room != null) {
            room.getScreenings().add(this);
        }
    }
}

 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();
    private List<Film> films = new ArrayList<>();

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public List<Film> getFilms() {
        return films;
    }

    /**
     * Adds a room to the cinema system.
     * @param room Room to be added
     * @return true if room was not previously registered, false otherwise
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) return false;
        return rooms.add(room);
    }

    /**
     * Adds a film to the cinema catalog.
     * @param film Film to be added
     * @return true if film was not previously registered, false otherwise
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) return false;
        return films.add(film);
    }

    /**
     * Removes a film and its future screenings from the system.
     * @param film Film to remove
     * @param currentTime Reference time for determining future screenings
     * @return true if film existed and was removed, false otherwise
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.remove(film)) return false;

        List<Screening> toRemove = new ArrayList<>();
        for (Screening s : screenings) {
            if (s.getFilm().equals(film) && s.getTime().compareTo(currentTime) >= 0) {
                toRemove.add(s);
            }
        }
        toRemove.forEach(s -> {
            screenings.remove(s);
            s.setRoom(null);
            s.setFilm(null);
        });
        return true;
    }

    /**
     * Assigns a screening after validating temporal and operational constraints.
     * @param film Film to screen
     * @param room Room to use
     * @param screening Screening details
     * @param currentTime Validation timestamp
     * @return true if assignment succeeded, false otherwise
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.after(screening.getTime())) return false;
        if (!films.contains(film) || !rooms.contains(room)) return false;
        if (!room.checkAvailability(screening.getTime())) return false;
        if (screenings.contains(screening)) return false;

        screening.setFilm(film);
        screening.setRoom(room);
        return screenings.add(screening);
    }

    /**
     * Cancels a future screening operation.
     * @param screening Screening to cancel
     * @param currentTime Validation timestamp
     * @return true if cancellation succeeded, false otherwise
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) return false;
        if (screening.getTime().compareTo(currentTime) <= 0) return false;

        screenings.remove(screening);
        screening.setRoom(null);
        screening.setFilm(null);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:33:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
