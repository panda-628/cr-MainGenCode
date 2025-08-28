import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a cinema that contains rooms and screenings of films.
 */
class Cinemas {
    private List<Room> rooms;
    private List<Screening> screenings;

    public Cinemas() {
        this.rooms = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    /**
     * Add a room to the cinema.
     * @param room The room to add.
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
     * Check if a room is available at a given time.
     * @param room The room to check.
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        if (rooms.contains(room)) {
            return room.checkAvailability(time);
        }
        return false;
    }

    /**
     * Add a film to the cinema.
     * @param film The film to add.
     * @return true if the film was added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (!screenings.stream().anyMatch(s -> s.getFilm().equals(film))) {
            screenings.add(new Screening(film));
            return true;
        }
        return false;
    }

    /**
     * Remove a film from the cinema system and its future scheduled screenings.
     * @param film The film to remove.
     * @param currentTime The current time for validation.
     * @return true if the film was removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        boolean removed = screenings.removeIf(screening -> 
            screening.getFilm().equals(film) && screening.getTime().after(currentTime));
        return removed;
    }

    /**
     * Assign a screening to a film and room at a specific time.
     * @param film The film to assign.
     * @param room The room for the screening.
     * @param screening The screening details.
     * @param currentTime The current time for validation.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.before(screening.getTime()) && 
            screenings.contains(screening) && 
            room.checkAvailability(screening.getTime())) {
            screening.setRoom(room);
            return true;
        }
        return false;
    }

    /**
     * Cancel a future screening.
     * @param screening The screening to cancel.
     * @param currentTime The current time for validation.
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
     * Check if the room is available at a given time.
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        return screenings.stream().noneMatch(s -> s.getTime().equals(time));
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }
    
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }
}

/**
 * Represents a film in the cinema.
 */
class Film {
    private String title; // Assuming films have titles for identification.

    public Film(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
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
        room.addScreening(this); // Maintaining bidirectional relationship
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:39:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
