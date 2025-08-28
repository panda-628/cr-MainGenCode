import java.util.*;

/**
 * Represents a cinema with rooms, films, and screenings.
 */
class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it does not already exist.
     * 
     * @param room The room to be added.
     * @return true if the room was added successfully, false if it already exists.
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
     * 
     * @param film The film to be added.
     * @return true if the film was added successfully, false if it already exists.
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
     * 
     * @param film        The film to be removed.
     * @param currentTime The current time.
     * @return true if the film was removed successfully, false if it does not
     *         exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        screenings.removeIf(screening -> screening.getFilm().equals(film) && screening.getTime().after(currentTime));
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * 
     * @param film        The film to be screened.
     * @param room        The room where the screening will take place.
     * @param screening   The screening details.
     * @param currentTime The current time.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!films.contains(film) || !rooms.contains(room) || !screening.getTime().after(currentTime)) {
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
     * Cancels a future screening.
     * 
     * @param screening   The screening to be canceled.
     * @param currentTime The current time.
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening) || !screening.getTime().after(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        screening.getRoom().removeScreening(screening);
        return true;
    }

    // Helper methods
    private Room findRoom(String name) {
        return rooms.stream().filter(room -> room.getName().equals(name)).findFirst().orElse(null);
    }

    private Film findFilm(String title) {
        return films.stream().filter(film -> film.getTitle().equals(title)).findFirst().orElse(null);
    }

    private Screening findScreening(Room room, Date time) {
        return screenings.stream()
                .filter(screening -> screening.getRoom().equals(room) && screening.getTime().equals(time))
                .findFirst()
                .orElse(null);
    }

    public List<Film> getFilms() {
        return new ArrayList<>(films); // Return defensive copy
    }

    public List<Screening> getScreenings() {
        return new ArrayList<>(screenings); // Return defensive copy
    }
}

/**
 * Represents a cinema room.
 */
class Room {
    private String name;
    private List<Screening> screenings = new ArrayList<>();

    public Room(String name) {
        this.name = name;
    }

    /**
     * Checks if the room is available at a specific time.
     * 
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        return screenings.stream().noneMatch(screening -> screening.getTime().equals(time));
    }

    // Back-reference management
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Room room = (Room) o;
        return Objects.equals(name, room.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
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
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Film film = (Film) o;
        return Objects.equals(title, film.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

/**
 * Represents a screening event.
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
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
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
/*
 * === COMPILE LOG ===
 * 2025-06-28 03:21:54
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:37:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
