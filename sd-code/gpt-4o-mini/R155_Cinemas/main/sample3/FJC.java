import java.util.ArrayList;
import java.util.List;

/**
 * Represents a room in the cinema.
 */
class Room {
    private String id;
    private List<String> screenings; // List of screening times

public Room() {
        this.screenings = new ArrayList<>();
    }
    public Room(String id) {
        this.id = id;
        this.screenings = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<String> getScreenings() {
        return screenings;
    }

    public void addScreening(String time) {
        screenings.add(time);
    }

    public void removeScreening(String time) {
        screenings.remove(time);
    }

    /**
     * Check if the room is available at the given time.
     * 
     * @param time The time to check availability in format yyyy-MM-dd HH:mm:ss
     * @return True if the room is available, false otherwise.
     */
    public boolean isAvailable(String time) {
        return !screenings.contains(time);
    }
}

/**
 * Represents a film that can be screened in the cinema.
 */
class Film {
    private String title;
    private List<String> screenings; // List of screening times

public Film() {
        this.screenings = new ArrayList<>();
    }
    public Film(String title) {
        this.title = title;
        this.screenings = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public List<String> getScreenings() {
        return screenings;
    }

    public void addScreening(String time) {
        screenings.add(time);
    }

    public void removeScreening(String time) {
        screenings.remove(time);
    }
}

/**
 * Represents the cinema that manages rooms and films.
 */
class Cinema {
    private List<Room> rooms;
    private List<Film> films;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema if it does not already exist.
     * 
     * @param room The room to add.
     * @return True if the room was added, false if it already exists.
     */
    public boolean addRoom(Room room) {
        for (Room r : rooms) {
            if (r.getId().equals(room.getId())) {
                return false; // Room already exists
            }
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks if a room is available at a given time.
     * 
     * @param roomId The ID of the room.
     * @param time   The time to check in format yyyy-MM-dd HH:mm:ss.
     * @return True if the room is available, false otherwise.
     */
    public boolean isRoomAvailable(String roomId, String time) {
        for (Room room : rooms) {
            if (room.getId().equals(roomId)) {
                return room.isAvailable(time);
            }
        }
        return false; // Room does not exist
    }

    /**
     * Adds a film to the cinema if it does not already exist.
     * 
     * @param film The film to add.
     * @return True if the film was added, false if it already exists.
     */
    public boolean addFilm(Film film) {
        for (Film f : films) {
            if (f.getTitle().equals(film.getTitle())) {
                return false; // Film already exists
            }
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and all its future screenings.
     * 
     * @param currentTime The current time in format yyyy-MM-dd HH:mm:ss.
     * @param filmTitle   The title of the film to remove.
     * @return True if the film was removed, false if it does not exist.
     */
    public boolean removeFilm(String currentTime, String filmTitle) {
        for (Film film : films) {
            if (film.getTitle().equals(filmTitle)) {
                // Remove all future screenings
                film.getScreenings().removeIf(screening -> screening.compareTo(currentTime) >= 0);
                films.remove(film);
                return true;
            }
        }
        return false; // Film does not exist
    }

    /**
     * Assigns a screening to a film in a specified room.
     * 
     * @param filmTitle     The title of the film.
     * @param roomId        The ID of the room.
     * @param screeningTime The screening time in format yyyy-MM-dd HH:mm:ss.
     * @param currentTime   The current time in format yyyy-MM-dd HH:mm:ss.
     * @return True if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(String filmTitle, String roomId, String screeningTime, String currentTime) {
        if (currentTime.compareTo(screeningTime) >= 0) {
            return false; // Current time must be before screening time
        }

        Film film = null;
        for (Film f : films) {
            if (f.getTitle().equals(filmTitle)) {
                film = f;
                break;
            }
        }

        Room room = null;
        for (Room r : rooms) {
            if (r.getId().equals(roomId)) {
                room = r;
                break;
            }
        }

        if (film != null && room != null && room.isAvailable(screeningTime)) {
            film.addScreening(screeningTime);
            room.addScreening(screeningTime);
            return true; // Screening assigned successfully
        }
        return false; // Either film or room does not exist or room is not available
    }

    /**
     * Cancels a future screening at a given current time.
     * 
     * @param screeningTime The screening time to cancel in format yyyy-MM-dd
     *                      HH:mm:ss.
     * @param currentTime   The current time in format yyyy-MM-dd HH:mm:ss.
     * @return True if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(String screeningTime, String currentTime) {
        if (currentTime.compareTo(screeningTime) >= 0) {
            return false; // Screening time must be after current time
        }

        for (Film film : films) {
            if (film.getScreenings().remove(screeningTime)) {
                return true; // Screening canceled successfully
            }
        }
        return false; // Screening does not exist
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:22:41
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
