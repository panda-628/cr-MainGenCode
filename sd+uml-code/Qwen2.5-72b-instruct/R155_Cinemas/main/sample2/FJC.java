import java.util.*;

 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it does not already exist.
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
     * Removes a film from the cinema and cancels all its future screenings.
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
        if (!films.contains(film) || !rooms.contains(room)) {
            return false; // Film or room not registered
        }
        if (!screening.getTime().after(currentTime)) {
            return false; // Screening time must be after current time
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false; // Room is not available
        }
        // Assign the screening
        screenings.add(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening at the given current time.
     * @param screening The screening to be canceled.
     * @param currentTime The current time.
     * @return true if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) {
            return false; // Screening does not exist
        }
        if (!screening.getTime().after(currentTime)) {
            return false; // Screening time must be in the future
        }
        // Cancel the screening
        screenings.remove(screening);
        screening.getRoom().removeScreening(screening);
        return true;
    }

    // Getters and setters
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
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Checks if the room is available at the given time.
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false; // Room is occupied at this time
            }
        }
        return true;
    }

    /**
     * Adds a screening to the room.
     * @param screening The screening to be added.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from the room.
     * @param screening The screening to be removed.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    // Getters and setters
    public List<Screening> getScreenings() {
        return screenings;
    }
}

class Film {
    private String title;

    public Film(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return Objects.equals(title, film.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Screening screening = (Screening) o;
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
2025-07-02 15:38:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
