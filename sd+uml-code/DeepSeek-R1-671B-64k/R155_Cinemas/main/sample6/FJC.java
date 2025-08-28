import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();
    private List<Film> films = new ArrayList<>();

    /**
     * Adds a room to the cinema if it is not already registered.
     * @param room The room to add.
     * @return true if the room was added successfully, false if the room already exists.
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
     * @param film The film to add.
     * @return true if the film was added successfully, false if the film already exists.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film from the cinema and all its future screenings based on the current time.
     * @param film The film to remove.
     * @param currentTime The current time; only screenings at or after this time are removed.
     * @return true if the film was removed successfully, false if the film does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        List<Screening> toRemove = new ArrayList<>();
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film) && !screening.getTime().before(currentTime)) {
                toRemove.add(screening);
            }
        }
        for (Screening screening : toRemove) {
            screenings.remove(screening);
            screening.getRoom().removeScreening(screening);
            screening.getFilm().removeScreening(screening);
        }
        films.remove(film);
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time, verifying conditions.
     * @param film The film to assign the screening to.
     * @param room The room where the screening will take place.
     * @param screening The screening to assign.
     * @param currentTime The current time; must be before the screening's time.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        if (!rooms.contains(room)) {
            return false;
        }
        if (currentTime.compareTo(screening.getTime()) >= 0) {
            return false;
        }
        if (!isRoomAvailable(room, screening.getTime())) {
            return false;
        }
        if (screening.getFilm() != film || screening.getRoom() != room) {
            return false;
        }
        if (screenings.add(screening)) {
            film.addScreening(screening);
            room.addScreening(screening);
            return true;
        }
        return false;
    }

    /**
     * Cancels a future screening if the current time is before the screening time.
     * @param screening The screening to cancel.
     * @param currentTime The current time; cancellation is only allowed if before the screening time.
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) {
            return false;
        }
        if (currentTime.compareTo(screening.getTime()) >= 0) {
            return false;
        }
        screenings.remove(screening);
        screening.getFilm().removeScreening(screening);
        screening.getRoom().removeScreening(screening);
        return true;
    }

    private boolean isRoomAvailable(Room room, Date time) {
        if (!rooms.contains(room)) {
            return false;
        }
        for (Screening s : screenings) {
            if (s.getRoom().equals(room) && s.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }
}

class Film {
    private String name;
    private List<Screening> screenings = new ArrayList<>();

    public Film(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void addScreening(Screening screening) {
        if (screening.getFilm() != this) {
            throw new IllegalArgumentException("Screening does not belong to this film.");
        }
        if (!screenings.contains(screening)) {
            screenings.add(screening);
        }
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return Objects.equals(name, film.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

class Room {
    private String number;
    private List<Screening> screenings = new ArrayList<>();

    public Room(String number) {
        this.number = number;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void addScreening(Screening screening) {
        if (screening.getRoom() != this) {
            throw new IllegalArgumentException("Screening does not belong to this room.");
        }
        if (!screenings.contains(screening)) {
            screenings.add(screening);
        }
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return Objects.equals(number, room.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }
}

class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Date time, Film film, Room room) {
        this.time = time;
        setFilm(film);
        setRoom(room);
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
        if (this.film != null) {
            this.film.removeScreening(this);
        }
        this.film = film;
        if (film != null) {
            film.addScreening(this);
        }
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        if (this.room != null) {
            this.room.removeScreening(this);
        }
        this.room = room;
        if (room != null) {
            room.addScreening(this);
        }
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
2025-06-27 13:31:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
