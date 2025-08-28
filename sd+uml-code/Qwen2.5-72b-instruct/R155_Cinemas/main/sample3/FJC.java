import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * Represents a cinema system with rooms, films, and screenings.
 */
 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it does not already exist.
     * @param room The room to add.
     * @return True if the room was added successfully, false if it already exists.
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
     * @param film The film to add.
     * @return True if the film was added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and all its future screenings from the cinema.
     * @param film The film to remove.
     * @param currentTime The current time as a Date object.
     * @return True if the film was removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        screenings.removeIf(screening -> screening.getFilm().equals(film) && screening.getTime().after(currentTime));
        return true;
    }

    /**
     * Assigns a screening to a film and room if all conditions are met.
     * @param film The film to screen.
     * @param room The room to screen the film in.
     * @param screening The screening details.
     * @param currentTime The current time as a Date object.
     * @return True if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!films.contains(film) || !rooms.contains(room) || screening.getTime().before(currentTime)) {
            return false;
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false;
        }
        screenings.add(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening if it exists.
     * @param screening The screening to cancel.
     * @param currentTime The current time as a Date object.
     * @return True if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening) || !screening.getTime().after(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        screening.getRoom().removeScreening(screening);
        return true;
    }
}

/**
 * Represents a cinema room.
 */
class Room {
    private String id;
    private List<Screening> screenings = new ArrayList<>();

    public Room(String id) {
        this.id = id;
    }

    /**
     * Checks if the room is available at a specific time.
     * @param time The time to check availability.
     * @return True if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a screening to the room.
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from the room.
     * @param screening The screening to remove.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Room room = (Room) obj;
        return Objects.equals(id, room.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a film.
 */
class Film {
    private String title;

    public Film(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Film film = (Film) obj;
        return Objects.equals(title, film.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

/**
 * Represents a screening event.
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
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Screening screening = (Screening) obj;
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
2025-07-02 15:38:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
