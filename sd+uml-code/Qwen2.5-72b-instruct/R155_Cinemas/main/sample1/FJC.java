import java.util.*;

 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it is not already registered.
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
     * Adds a film to the cinema if it does not already exist.
     * @param film The film to be added.
     * @return true if the film is added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and cancels all its future screenings.
     * @param film The film to be removed.
     * @param currentTime The current time.
     * @return true if the film is removed successfully, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        // Remove all future screenings for the film
        screenings.removeIf(screening -> screening.getFilm().equals(film) && screening.getTime().after(currentTime));
        films.remove(film);
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to be screened.
     * @param room The room where the screening will take place.
     * @param screening The screening details.
     * @param currentTime The current time.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!films.contains(film) || !rooms.contains(room) || !screening.getTime().after(currentTime)) {
            return false;
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false;
        }
        // Assign the screening
        screening.setFilm(film);
        screening.setRoom(room);
        screenings.add(screening);
        room.addScreening(screening);
        film.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening at the given current time.
     * @param screening The screening to be canceled.
     * @param currentTime The current time.
     * @return true if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening) || !screening.getTime().after(currentTime)) {
            return false;
        }
        // Cancel the screening
        screenings.remove(screening);
        screening.getRoom().removeScreening(screening);
        screening.getFilm().removeScreening(screening);
        return true;
    }

    // Getters and Setters
    public List<Room> getRooms() {
        return rooms;
    }

    public List<Film> getFilms() {
        return films;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }
}

class Room {
    private String name;
    private List<Screening> screenings = new ArrayList<>();

    public Room(String name) {
        this.name = name;
    }

    /**
     * Checks if the room is available at the given time.
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    // Helper methods for managing screenings
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }
}

class Film {
    private String title;
    private List<Screening> screenings = new ArrayList<>();

    public Film(String title) {
        this.title = title;
    }

    // Helper methods for managing screenings
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }
}

class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Date time) {
        this.time = time;
    }

    // Getters and Setters
    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:38:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
