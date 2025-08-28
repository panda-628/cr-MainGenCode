import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * Represents a cinema with rooms, films, and screenings.
 */
class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * 
     * @param room The room to be added.
     * @return true if the room is added successfully, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * 
     * @param film The film to be added.
     * @return true if the film is added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (screenings.stream().anyMatch(s -> s.getFilm().equals(film))) {
            return false;
        }
        return true;
    }

    /**
     * Removes a film and all its future screenings from the cinema.
     * 
     * @param film        The film to be removed.
     * @param currentTime The current time.
     * @return true if the film is removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        boolean removed = false;
        Iterator<Screening> iterator = screenings.iterator();
        while (iterator.hasNext()) {
            Screening screening = iterator.next();
            if (screening.getFilm().equals(film) && screening.getTime().after(currentTime)) {
                iterator.remove();
                removed = true;
            }
        }
        return removed;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * 
     * @param film        The film to be screened.
     * @param room        The room where the screening will take place.
     * @param screening   The screening details.
     * @param currentTime The current time.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!rooms.contains(room) || !screenings.stream().anyMatch(s -> s.getFilm().equals(film))) {
            return false;
        }
        if (!screening.getTime().after(currentTime)) {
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
     * Cancels a future screening at the given current time.
     * 
     * @param screening   The screening to be canceled.
     * @param currentTime The current time.
     * @return true if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening) || !screening.getTime().after(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        screening.getRoom().removeScreening(screening);
        return true;
    }

    public List<Screening> getScreenings() {
        return new ArrayList<>(screenings);
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Checks if the room is available at the given time.
     * 
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        return screenings.stream().noneMatch(s -> s.getTime().equals(time));
    }

    /**
     * Adds a screening to the room.
     * 
     * @param screening The screening to be added.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from the room.
     * 
     * @param screening The screening to be removed.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    public List<Screening> getScreenings() {
        return new ArrayList<>(screenings);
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
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Film film = (Film) obj;
        return Objects.equals(title, film.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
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
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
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
/*
 * === COMPILE LOG ===
 * 2025-06-28 03:17:35
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:37:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
