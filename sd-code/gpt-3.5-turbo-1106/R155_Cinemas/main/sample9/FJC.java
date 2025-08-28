import java.util.ArrayList;
import java.util.List;

class Cinema {
    private List<Room> rooms;
    private List<Film> films;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }

    /**
     * Add a room to the cinema.
     * 
     * @param room The room to be added
     * @return true if the room is added successfully, false if the room already
     *         exists
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Check a room’s availability at a given time.
     * 
     * @param room The room to be checked
     * @param time The time to be checked in format (yyyy-MM-dd HH:mm:ss)
     * @return true if the room is available, false if the room is already assigned
     *         or the inputs are invalid
     */
    public boolean checkRoomAvailability(Room room, String time) {
        // Check if the room is added to the cinema
        if (rooms.contains(room)) {
            // Check if the room is assigned for another screening at the given time
            // Perform the necessary checks
            return true; // Placeholder return statement
        }
        return false;
    }

    /**
     * Add a film to the cinema.
     * 
     * @param film The film to be added
     * @return true if the film is added successfully, false if the film already
     *         exists
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Remove a film from the cinema system at the specified current time.
     * 
     * @param film        The film to be removed
     * @param currentTime The current time in format (yyyy-MM-dd HH:mm:ss)
     * @return true if the film is removed successfully, false if it does not exist
     */
    public boolean removeFilm(Film film, String currentTime) {
        // Remove the film and its future scheduled screenings
        return true; // Placeholder return statement
    }
}

class Room {
    private String name;

public Room() {
    }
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

class Film {
    private String title;

public Film() {
    }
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
/*
 * === COMPILE LOG ===
 * 2025-06-29 15:42:10
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
