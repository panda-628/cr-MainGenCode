import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

class Room {
    private String id;

    public Room(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Room room = (Room) obj;
        return Objects.equals(id, room.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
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

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Film film = (Film) obj;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Screening screening = (Screening) obj;
        return Objects.equals(time, screening.time) &&
               Objects.equals(film, screening.film) &&
               Objects.equals(room, screening.room);
    }

    @Override
    public int hashCode() {
        return Objects.hash(time, film, room);
    }
}

 class Cinema {
    private List<Room> rooms;
    private List<Film> films;
    private List<Screening> screenings;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * @param room The room to add.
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
     * Adds a film to the cinema if it doesn't already exist.
     * @param film The film to add.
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
     * Removes a film from the cinema and cancels all its future screenings.
     * @param film The film to remove.
     * @param currentTime The current time to determine future screenings.
     * @return true if the film was removed successfully, false otherwise.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        List<Screening> toRemove = new ArrayList<>();
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film) && screening.getTime().after(currentTime)) {
                toRemove.add(screening);
            }
        }
        screenings.removeAll(toRemove);
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time if conditions are met.
     * @param film The film to assign.
     * @param room The room to assign.
     * @param screening The screening to schedule.
     * @param currentTime The current time to validate against.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!currentTime.before(screening.getTime())) {
            return false;
        }
        if (!films.contains(film)) {
            return false;
        }
        if (!rooms.contains(room)) {
            return false;
        }
        if (!isRoomAvailable(room, screening.getTime())) {
            return false;
        }
        screenings.add(screening);
        return true;
    }

    /**
     * Cancels a future screening if it exists and the screening time is after the current time.
     * @param screening The screening to cancel.
     * @param currentTime The current time to validate against.
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) {
            return false;
        }
        if (!screening.getTime().after(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        return true;
    }

    private boolean isRoomAvailable(Room room, Date time) {
        for (Screening screening : screenings) {
            if (screening.getRoom().equals(room) && screening.getTime().getTime() == time.getTime()) {
                return false;
            }
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-28 20:25:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
