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
     * @param room The room to add
     * @return true if room was added, false if already exists
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks room availability by verifying cinema registration and schedule conflicts
     * @param room The room to check
     * @param time Target time slot to verify
     * @return true if room is available, false for invalid inputs or conflicts
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        if (time == null || !rooms.contains(room)) {
            return false;
        }
        return room.getScreenings().stream().noneMatch(s -> s.getTime().equals(time));
    }

    /**
     * Adds film to cinema's catalog if not already registered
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
     * Removes film and its future screenings from the system
     * @param film Film to remove
     * @param currentTime Reference time for determining future screenings
     * @return true if removal successful, false if film not found
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.remove(film)) return false;
        
        List<Screening> toRemove = new ArrayList<>();
        for (Screening s : screenings) {
            if (s.getFilm().equals(film) && !s.getTime().before(currentTime)) {
                toRemove.add(s);
            }
        }
        
        toRemove.forEach(s -> {
            screenings.remove(s);
            s.getRoom().removeScreening(s);
            s.getFilm().removeScreening(s);
        });
        return true;
    }

    /**
     * Assigns screening after validating temporal constraints and resource availability
     * @param film Film to screen
     * @param room Screening location
     * @param screening Screening details
     * @param currentTime Validation timestamp
     * @return true if assignment successful
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (film == null || room == null || screening == null || currentTime == null) return false;
        if (!films.contains(film) || !rooms.contains(room)) return false;
        if (!screening.getFilm().equals(film) || !screening.getRoom().equals(room)) return false;
        if (currentTime.after(screening.getTime()) || currentTime.equals(screening.getTime())) return false;
        if (!checkRoomAvailability(room, screening.getTime())) return false;
        
        screenings.add(screening);
        room.addScreening(screening);
        film.addScreening(screening);
        return true;
    }

    /**
     * Cancels future screenings relative to current time
     * @param screening Screening to cancel
     * @param currentTime Validation timestamp
     * @return true if cancellation successful
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) return false;
        if (screening.getTime().before(currentTime)) return false;
        
        screenings.remove(screening);
        screening.getRoom().removeScreening(screening);
        screening.getFilm().removeScreening(screening);
        return true;
    }

    // Accessors for testing
    public List<Room> getRooms() { return rooms; }
    public List<Film> getFilms() { return films; }
    public List<Screening> getScreenings() { return screenings; }
}

class Room {
    private final String id;
    private final List<Screening> screenings = new ArrayList<>();

    public Room(String id) {
        this.id = id;
    }

    public boolean addScreening(Screening s) {
        if (screenings.contains(s)) return false;
        return screenings.add(s);
    }

    public boolean removeScreening(Screening s) {
        return screenings.remove(s);
    }

    public String getId() { return id; }
    public List<Screening> getScreenings() { return screenings; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return Objects.equals(id, room.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Film {
    private final String title;
    private final List<Screening> screenings = new ArrayList<>();

    public Film(String title) {
        this.title = title;
    }

    public boolean addScreening(Screening s) {
        if (screenings.contains(s)) return false;
        return screenings.add(s);
    }

    public boolean removeScreening(Screening s) {
        return screenings.remove(s);
    }

    public String getTitle() { return title; }
    public List<Screening> getScreenings() { return screenings; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return Objects.equals(title, film.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

class Screening {
    private final Date time;
    private final Film film;
    private final Room room;

    public Screening(Date time, Film film, Room room) {
        this.time = time;
        this.film = film;
        this.room = room;
    }

    public Date getTime() { return time; }
    public Film getFilm() { return film; }
    public Room getRoom() { return room; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Screening s = (Screening) o;
        return Objects.equals(time, s.time) &&
               Objects.equals(film, s.film) &&
               Objects.equals(room, s.room);
    }

    @Override
    public int hashCode() {
        return Objects.hash(time, film, room);
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:34:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
