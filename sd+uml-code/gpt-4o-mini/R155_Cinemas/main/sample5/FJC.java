import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a cinema which manages rooms and screenings.
 */
 class Cinemas {
    private List<Room> rooms;
    private List<Screening> screenings;

    public Cinemas() {
        this.rooms = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema.
     * @param room The room to be added.
     * @return true if the room is added successfully, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Checks if a room is available at a given time.
     * @param room The room to check.
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        return rooms.contains(room) && room.checkAvailability(time);
    }

    /**
     * Adds a film to the cinema.
     * @param film The film to be added.
     * @return true if the film is added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (!screenings.stream().anyMatch(s -> s.getFilm().equals(film))) {
            screenings.add(new Screening(film));
            return true;
        }
        return false;
    }

    /**
     * Removes a film from the cinema and its future screenings.
     * @param film The film to be removed.
     * @param currentTime The current time to check against screenings.
     * @return true if the film is removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        boolean removed = screenings.removeIf(s -> s.getFilm().equals(film) && s.getTime().after(currentTime));
        return removed;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to be screened.
     * @param room The room where the film will be screened.
     * @param screening The screening details.
     * @param currentTime The current time to check against.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.before(screening.getTime()) && rooms.contains(room) && screenings.contains(screening)) {
            if (room.checkAvailability(screening.getTime())) {
                room.addScreening(screening);
                screenings.add(screening);
                return true;
            }
        }
        return false;
    }

    /**
     * Cancels a future screening.
     * @param screening The screening to cancel.
     * @param currentTime The current time to check against.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (screenings.contains(screening) && screening.getTime().after(currentTime)) {
            screenings.remove(screening);
            return true;
        }
        return false;
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private List<Screening> screenings;

    public Room() {
        this.screenings = new ArrayList<>();
    }

    /**
     * Checks if the room is available at the given time.
     * @param time The time to check availability.
     * @return true if available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        return screenings.stream().noneMatch(s -> s.getTime().equals(time));
    }

    /**
     * Adds a screening to the room.
     * @param screening The screening to be added.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }
}

/**
 * Represents a film in the cinema.
 */
class Film {
    // Film properties can be added here.
}

/**
 * Represents a screening of a film in a room.
 */
class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Film film) {
        this.film = film;
    }

    public Date getTime() {
        return time;
    }

    public Film getFilm() {
        return film;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:32:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
