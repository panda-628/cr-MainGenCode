import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

// Cinema Management Classes

class Film {
    private String name;
    private List<Screening> screenings = new ArrayList<>();

    public Film(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addScreening(Screening screening) {
        if (!screenings.contains(screening)) {
            screenings.add(screening);
        }
    }

    public boolean removeScreening(Screening screening) {
        return screenings.remove(screening);
    }

    public List<Screening> getScreenings() {
        return new ArrayList<>(screenings);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return Objects.equals(name, film.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

class Room {
    private int number;
    private List<Screening> screenings = new ArrayList<>();

    public Room(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    /**
     * Checks room availability at a specified time.
     * @param time The screening time to check.
     * @return true if no conflicting screening exists, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        for (Screening s : screenings) {
            if (s.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    public void addScreening(Screening screening) {
        if (!screenings.contains(screening)) {
            screenings.add(screening);
        }
    }

    public boolean removeScreening(Screening screening) {
        return screenings.remove(screening);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return number == room.number;
    }

    @Override
    public int hashCode() {
        return number;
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

 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Registers a new room in the cinema system.
     * @param room The room to be added.
     * @return true if registration succeeds, false if room exists.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Adds a film to the cinema catalog.
     * @param film The film to be registered.
     * @return true if film is new, false for duplicates.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and its future screenings from the system.
     * @param film The film to remove.
     * @param currentTime Threshold for future screenings.
     * @return true if film was removed, false if not found.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }

        List<Screening> toRemove = new ArrayList<>();
        for (Screening s : film.getScreenings()) {
            if (s.getTime().compareTo(currentTime) >= 0) {
                toRemove.add(s);
            }
        }

        for (Screening s : toRemove) {
            screenings.remove(s);
            s.getRoom().removeScreening(s);
        }

        films.remove(film);
        return true;
    }

    /**
     * Schedules a new screening after validating constraints.
     * @param film Associated film.
     * @param room Target room.
     * @param screening Screening details.
     * @param currentTime Validation timestamp.
     * @return true if scheduling succeeds, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.after(screening.getTime()) || currentTime.equals(screening.getTime())) {
            return false;
        }
        if (!films.contains(film) || !rooms.contains(room)) {
            return false;
        }
        if (!screening.getFilm().equals(film) || !screening.getRoom().equals(room)) {
            return false;
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false;
        }

        screenings.add(screening);
        film.addScreening(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening.
     * @param screening Screening to cancel.
     * @param currentTime Validation timestamp.
     * @return true if canceled, false if invalid or past.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening) || screening.getTime().compareTo(currentTime) <= 0) {
            return false;
        }

        screenings.remove(screening);
        screening.getFilm().removeScreening(screening);
        screening.getRoom().removeScreening(screening);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:31:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
