import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a cinema.
 */
class Cinemas {
    private List<Room> rooms;
    private List<Screening> screenings;

    /**
     * Constructs a new Cinemas object with empty lists of rooms and screenings.
     */
    public Cinemas() {
        this.rooms = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema. If the room is not already registered, add it and
     * return true.
     * If the room already exists, return false.
     *
     * @param room The room to add.
     * @return true if the room is added successfully, false otherwise.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks a room’s availability at a given time (yyyy-MM-dd HH:mm:ss).
     * Check if the room is already added to the cinema and assigned for another
     * screening at the given time.
     * Return true if the room is available. Return false if the room is already
     * assigned or the inputs are invalid.
     *
     * @param room The room to check availability for.
     * @param time The time to check availability at.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        if (!rooms.contains(room)) {
            return false;
        }
        for (Screening screening : screenings) {
            if (screening.getRoom().equals(room) && screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a film to the cinema. If the film does not already exist, add it and
     * return true.
     * If the film already exists, return false.
     *
     * @param film The film to add.
     * @return true if the film is added successfully, false otherwise.
     */
    public boolean addFilm(Film film) {
        // Assuming Film is a unique object based on some property
        for (Film f : screenings.stream().map(Screening::getFilm).toList()) {
            if (f.equals(film)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Removes a film from the cinema system at the specified current time
     * (yyyy-MM-dd HH:MM: SS),
     * and remove all of its future scheduled screenings (the screening time >= the
     * current time).
     * Return true if the film is removed successfully. Return false if it does not
     * exist.
     *
     * @param film        The film to remove.
     * @param currentTime The current time.
     * @return true if the film is removed successfully, false otherwise.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        boolean removed = screenings.stream()
                .filter(screening -> screening.getFilm().equals(film) && screening.getTime().after(currentTime))
                .map(screenings::remove)
                .reduce(false, Boolean::logicalOr);

        if (removed) {
            screenings.removeIf(screening -> screening.getFilm().equals(film));
        }
        return removed;
    }

    /**
     * Assigns a screening to a film and room at a specific screening time
     * (yyyy-MM-dd HH:MM: SS)
     * and current time (yyyy-MM-dd HH:MM: SS). Verify that the current time should
     * be before (<)
     * the screening time. Verify film added to the cinema and room availability.
     * If valid, assign the screening to the room. Return true if the screening is
     * assigned successfully.
     * Otherwise, return false.
     *
     * @param film        The film to screen.
     * @param room        The room to screen in.
     * @param screening   The screening details.
     * @param currentTime The current time.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.after(screening.getTime()) || !addFilm(film) || !addRoom(room)
                || !checkRoomAvailability(room, screening.getTime())) {
            return false;
        }
        screening.setFilm(film);
        screening.setRoom(room);
        screenings.add(screening);
        return true;
    }

    /**
     * Cancels a future screening at a given current time.
     * Check if: the screening exists in the cinema, the screening time is after the
     * current time (screening time > current time).
     * Return true if canceled successfully, false otherwise.
     *
     * @param screening   The screening to cancel.
     * @param currentTime The current time.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (screenings.contains(screening) && screening.getTime().after(currentTime)) {
            screenings.remove(screening);
            return true;
        }
        return false;
    }

    // Getters and setters for rooms and screenings
    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}

/**
 * Represents a room in a cinema.
 */
class Room {
    private String name;

    /**
     * Constructs a new Room object with a name.
     *
     * @param name The name of the room.
     */
    public Room(String name) {
        this.name = name;
    }

    // Getter and setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a film being screened.
 */
class Film {
    private String title;

    /**
     * Constructs a new Film object with a title.
     *
     * @param title The title of the film.
     */
    public Film(String title) {
        this.title = title;
    }

    // Getter and setter for title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
 */
class Screening {
    private Date time;
    private Film film;
    private Room room;

    /**
     * Constructs a new Screening object with a time.
     *
     * @param time The time of the screening.
     */
    public Screening(Date time) {
        this.time = time;
    }

    // Getter and setter for time
    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    // Getter and setter for film
    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    // Getter and setter for room
    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 13:54:38
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
