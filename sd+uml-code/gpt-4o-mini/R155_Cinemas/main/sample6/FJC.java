import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a cinema consisting of multiple rooms and screenings.
 */
class Cinemas {
    private List<Room> rooms;
    private List<Screening> screenings;

    public Cinemas() {
        rooms = new ArrayList<>();
        screenings = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema.
     * @param room The room to be added.
     * @return true if the room was added successfully, false if it already exists.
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
     * @param time The time to check the availability.
     * @return true if the room is available, false if it is already assigned or the inputs are invalid.
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        if (!rooms.contains(room)) {
            return false; // Room not registered
        }
        for (Screening screening : screenings) {
            if (screening.getRoom().equals(room) && screening.getTime().equals(time)) {
                return false; // Room is already assigned for this time
            }
        }
        return true; // Room is available
    }

    /**
     * Adds a film to the cinema.
     * @param film The film to be added.
     * @return true if the film was added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (!screenings.stream().anyMatch(screening -> screening.getFilm().equals(film))) {
            screenings.add(new Screening(film));
            return true;
        }
        return false;
    }

    /**
     * Removes a film from the cinema and its future screenings.
     * @param film The film to remove.
     * @param currentTime The current time for comparison.
     * @return true if the film was removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        boolean removed = screenings.removeIf(screening -> 
            screening.getFilm().equals(film) && screening.getTime().after(currentTime));
        return removed;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to assign.
     * @param room The room where the film will be screened.
     * @param screening The screening details including time.
     * @param currentTime The current time for checking.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.before(screening.getTime()) && screenings.contains(screening) &&
            rooms.contains(room) && checkRoomAvailability(room, screening.getTime())) {
            screening.setRoom(room);
            screenings.add(screening);
            return true;
        }
        return false;
    }

    /**
     * Cancels a future screening.
     * @param screening The screening to cancel.
     * @param currentTime The current time for checking.
     * @return true if the screening was canceled successfully, false otherwise.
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
    private String name;

    public Room(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a film in the cinema.
 */
class Film {
    private String title;

    public Film(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

/**
 * Represents a screening of a film in a specific room at a certain time.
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

    public void setTime(Date time) {
        this.time = time;
    }

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:30:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
