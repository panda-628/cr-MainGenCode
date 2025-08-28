import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a cinema that contains multiple rooms and films.
 */
class Cinemas {
    private List<Room> rooms;
    private List<Screening> screenings;

    public Cinemas() {
        rooms = new ArrayList<>();
        screenings = new ArrayList<>();
    }

    /**
     * Add a room to the cinema.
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
     * Check if the room is available at a given time.
     * @param room The room to check.
     * @param time The time to check for availability.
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
     * @param film The film to be added.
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
     * Remove a film from the cinema system.
     * @param film The film to be removed.
     * @param currentTime The current time for checking future screenings.
     * @return true if the film was removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        return screenings.removeIf(screening -> 
            screening.getFilm().equals(film) && 
            screening.getTime().after(currentTime)
        );
    }

    /**
     * Assign a screening to a film and room at a specific screening time.
     * @param film The film for the screening.
     * @param room The room for the screening.
     * @param screeningTime The scheduled time of the screening.
     * @param currentTime The current time for validation.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Date screeningTime, Date currentTime) {
        if (currentTime.before(screeningTime) && screenings.stream().anyMatch(s -> s.getFilm().equals(film)) && checkRoomAvailability(room, screeningTime)) {
            Screening screening = new Screening(screeningTime, film, room);
            screenings.add(screening);
            room.addScreening(screening);
            return true;
        }
        return false;
    }

    /**
     * Cancel a future screening.
     * @param screening The screening to be canceled.
     * @param currentTime The current time for validation.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (screenings.contains(screening) && screening.getTime().after(currentTime)) {
            screenings.remove(screening);
            screening.getRoom().removeScreening(screening);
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
        screenings = new ArrayList<>();
    }

    /**
     * Check if the room is available at a specific time.
     * @param time The time to check.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        return screenings.stream().noneMatch(s -> s.getTime().equals(time));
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
}

/**
 * Represents a film in the cinema.
 */
class Film {
    private String title;  // Assuming films have a title for identification

    public Film(String title) {
        this.title = title;
    }

    // Getter and Setter
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Film)) return false;
        Film film = (Film) obj;
        return title.equals(film.title);
    }
}

/**
 * Represents a screening of a film in a specific room at a specific time.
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

    public Screening(Film film) {
        this.film = film;
    }

    // Getters
    public Date getTime() {
        return time;
    }

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:29:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
