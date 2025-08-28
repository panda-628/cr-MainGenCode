import java.util.*;

/**
 * Represents a cinema with rooms, films, and screenings.
 */
class Cinema {
    private Set<Room> rooms = new HashSet<>();
    private Set<Film> films = new HashSet<>();

public Cinema() {
    }
    public Set<Room> getRooms() {
        return rooms;
    }

    public void setRooms(Set<Room> rooms) {
        this.rooms = rooms;
    }

    public Set<Film> getFilms() {
        return films;
    }

    public void setFilms(Set<Film> films) {
        this.films = films;
    }

    /**
     * Adds a room to the cinema.
     * 
     * @param room Room to add
     * @return true if added successfully, false if room already exists
     */
    public boolean addRoom(Room room) {
        return rooms.add(room);
    }

    /**
     * Checks room availability at given time.
     * 
     * @param room Room to check
     * @param time Time to check (format: "yyyy-MM-dd HH:mm:ss")
     * @return true if room exists and available, false otherwise
     */
    public boolean isRoomAvailable(Room room, String time) {
        if (!rooms.contains(room))
            return false;
        for (Screening s : room.getScreenings()) {
            if (s.getTime().equals(time))
                return false;
        }
        return true;
    }

    /**
     * Adds a film to the cinema.
     * 
     * @param film Film to add
     * @return true if added successfully, false if film exists
     */
    public boolean addFilm(Film film) {
        return films.add(film);
    }

    /**
     * Removes film and its future screenings.
     * 
     * @param film        Film to remove
     * @param currentTime Current time (format: "yyyy-MM-dd HH:mm:ss")
     * @return true if removed, false if film doesn't exist
     */
    public boolean removeFilm(Film film, String currentTime) {
        if (!films.remove(film))
            return false;
        Iterator<Screening> it = film.getScreenings().iterator();
        while (it.hasNext()) {
            Screening s = it.next();
            if (s.getTime().compareTo(currentTime) >= 0) {
                s.getRoom().getScreenings().remove(s);
                it.remove();
            }
        }
        return true;
    }

    /**
     * Assigns screening to film and room at specific time.
     * 
     * @param film          Film to screen
     * @param room          Room for screening
     * @param screeningTime Scheduled time (format: "yyyy-MM-dd HH:mm:ss")
     * @param currentTime   Current time (format: "yyyy-MM-dd HH:mm:ss")
     * @return true if assigned, false if conditions fail
     */
    public boolean assignScreening(Film film, Room room, String screeningTime, String currentTime) {
        if (screeningTime.compareTo(currentTime) <= 0)
            return false;
        if (!films.contains(film) || !rooms.contains(room))
            return false;
        if (!isRoomAvailable(room, screeningTime))
            return false;

        Screening screening = new Screening(film, room, screeningTime);
        room.getScreenings().add(screening);
        film.getScreenings().add(screening);
        return true;
    }

    /**
     * Cancels a future screening.
     * 
     * @param screening   Screening to cancel
     * @param currentTime Current time (format: "yyyy-MM-dd HH:mm:ss")
     * @return true if canceled, false if invalid
     */
    public boolean cancelScreening(Screening screening, String currentTime) {
        if (screening.getTime().compareTo(currentTime) <= 0)
            return false;
        Room room = screening.getRoom();
        Film film = screening.getFilm();
        if (!room.getScreenings().contains(screening) || !film.getScreenings().contains(screening))
            return false;

        room.getScreenings().remove(screening);
        film.getScreenings().remove(screening);
        return true;
    }
}

/**
 * Represents a cinema room.
 */
class Room {
    private String id;
    private Set<Screening> screenings = new HashSet<>();

public Room() {
    }
    public Room(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(Set<Screening> screenings) {
        this.screenings = screenings;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Room room))
            return false;
        return Objects.equals(id, room.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a film.
 */
class Film {
    private String title;
    private Set<Screening> screenings = new HashSet<>();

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

    public Set<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(Set<Screening> screenings) {
        this.screenings = screenings;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Film film))
            return false;
        return Objects.equals(title, film.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

/**
 * Represents a film screening in a room at specific time.
 */
class Screening {
    private Film film;
    private Room room;
    private String time;

public Screening() {
    }
    public Screening(Film film, Room room, String time) {
        this.film = film;
        this.room = room;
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

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Screening that))
            return false;
        return Objects.equals(film, that.film) &&
                Objects.equals(room, that.room) &&
                Objects.equals(time, that.time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(film, room, time);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 17:36:46
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
