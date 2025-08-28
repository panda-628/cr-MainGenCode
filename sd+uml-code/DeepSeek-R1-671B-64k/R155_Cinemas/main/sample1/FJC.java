import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it is not already registered.
     * @param room the room to add
     * @return true if the room was added, false if it already exists
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks if a room is available at a given time. The room must be registered in the cinema and have no conflicting screenings.
     * @param room the room to check
     * @param time the time to check availability for
     * @return true if available, false if room is not registered or has a conflicting screening
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        return rooms.contains(room) && room.checkAvailability(time);
    }

    /**
     * Adds a film to the cinema if it does not already exist.
     * @param film the film to add
     * @return true if the film was added, false if it already exists
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film from the cinema and cancels all its future screenings scheduled at or after the current time.
     * @param film the film to remove
     * @param currentTime the cutoff time for screening cancellations
     * @return true if the film was removed, false if it did not exist
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);

        List<Screening> toRemove = new ArrayList<>();
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film) && !screening.getTime().before(currentTime)) {
                toRemove.add(screening);
            }
        }

        for (Screening screening : toRemove) {
            screenings.remove(screening);
            screening.getFilm().removeScreening(screening);
            screening.getRoom().removeScreening(screening);
        }
        return true;
    }

    /**
     * Assigns a screening to a film and room after validating current time, film registration, and room availability.
     * @param film the film to be screened
     * @param room the room where the screening occurs
     * @param screening the screening details including time
     * @param currentTime the current time to ensure the screening is in the future
     * @return true if the screening is successfully assigned, false otherwise
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.after(screening.getTime()) || currentTime.equals(screening.getTime())) {
            return false;
        }
        if (!films.contains(film) || !rooms.contains(room)) {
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
     * Cancels a future screening if it exists and the current time is before the screening time.
     * @param screening the screening to cancel
     * @param currentTime the current time to validate the screening is in the future
     * @return true if the screening is canceled, false otherwise
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening) || screening.getTime().before(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        screening.getFilm().removeScreening(screening);
        screening.getRoom().removeScreening(screening);
        return true;
    }

    // Getters for testing
    public List<Room> getRooms() {
        return rooms;
    }

    public List<Film> getFilms() {
        return films;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }
}

class Room {
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Checks if the room has no screenings scheduled at the specified time.
     * @param time the time to check for availability
     * @return true if available, false if a conflicting screening exists
     */
    public boolean checkAvailability(Date time) {
        return screenings.stream().noneMatch(s -> s.getTime().equals(time));
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    void addScreening(Screening screening) {
        screenings.add(screening);
    }

    void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        return o instanceof Room && super.equals(o);
    }
}

class Film {
    private List<Screening> screenings = new ArrayList<>();

    public List<Screening> getScreenings() {
        return screenings;
    }

    void addScreening(Screening screening) {
        screenings.add(screening);
    }

    void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        return o instanceof Film && super.equals(o);
    }
}

class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Date time, Film film, Room room) {
        this.time = time;
        setFilm(film);
        setRoom(room);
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
        if (this.film != null) {
            this.film.removeScreening(this);
        }
        this.film = film;
        film.addScreening(this);
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        if (this.room != null) {
            this.room.removeScreening(this);
        }
        this.room = room;
        room.addScreening(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Screening screening = (Screening) o;
        return Objects.equals(time, screening.time) &&
                Objects.equals(film, screening.film) &&
                Objects.equals(room, screening.room);
    }

    @Override
    public int hashCode() {
        return Objects.hash(time, film, room);
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:31:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
