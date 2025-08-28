import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * Represents a cinema with multiple rooms and screenings.
 */
 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it is not already registered.
     * @param room The room to add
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
     * Adds a film to the cinema if it does not already exist.
     * @param film The film to add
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
     * Removes a film and its future screenings from the cinema system.
     * @param film The film to remove
     * @param currentTime The reference time to determine future screenings
     * @return true if the film was removed, false if it didn't exist
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        
        List<Screening> toRemove = new ArrayList<>();
        for (Screening s : screenings) {
            if (s.getFilm().equals(film) && !s.getTime().before(currentTime)) {
                toRemove.add(s);
            }
        }
        for (Screening s : toRemove) {
            screenings.remove(s);
            s.getRoom().removeScreening(s);
            s.getFilm().removeScreening(s);
        }
        return true;
    }

    /**
     * Assigns a screening to a film and room after validating constraints.
     * @param film The film to associate
     * @param room The room to use
     * @param screening The screening details
     * @param currentTime The current validation time
     * @return true if assignment succeeded, false otherwise
     * @throws IllegalArgumentException if any parameter is null
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (film == null || room == null || screening == null || currentTime == null) {
            throw new IllegalArgumentException("Parameters cannot be null");
        }
        if (currentTime.after(screening.getTime()) || currentTime.equals(screening.getTime())) {
            return false;
        }
        if (!films.contains(film) || !rooms.contains(room)) {
            return false;
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false;
        }
        if (screenings.contains(screening)) {
            return false;
        }
        if (!screening.getFilm().equals(film) || !screening.getRoom().equals(room)) {
            return false;
        }
        
        screenings.add(screening);
        room.addScreening(screening);
        film.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening if it exists and hasn't occurred yet.
     * @param screening The screening to cancel
     * @param currentTime The reference time
     * @return true if cancellation succeeded, false otherwise
     * @throws IllegalArgumentException if any parameter is null
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (screening == null || currentTime == null) {
            throw new IllegalArgumentException("Parameters cannot be null");
        }
        if (!screenings.contains(screening)) {
            return false;
        }
        if (screening.getTime().before(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        screening.getRoom().removeScreening(screening);
        screening.getFilm().removeScreening(screening);
        return true;
    }

    /**
     * Checks room availability considering cinema registration status.
     * @param room The room to check
     * @param time The time to verify
     * @return true if available and registered, false otherwise
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        if (!rooms.contains(room) || time == null) {
            return false;
        }
        return room.checkAvailability(time);
    }
}

/**
 * Represents a cinema room with scheduled screenings.
 */
class Room {
    private String name;
    private List<Screening> screenings = new ArrayList<>();

    public Room(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * Checks if the room is available at a specific time.
     * @param time The time to check
     * @return true if no screening is scheduled at that time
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
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return Objects.equals(name, room.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a film with associated screenings.
 */
class Film {
    private String title;
    private List<Screening> screenings = new ArrayList<>();

    public Film(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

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

/**
 * Represents a movie screening with time, film, and room.
 */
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

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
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
2025-06-27 13:30:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
