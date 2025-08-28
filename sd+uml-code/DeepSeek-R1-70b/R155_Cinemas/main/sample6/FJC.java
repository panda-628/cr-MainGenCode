import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Film {
    private String name;

    public Film(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Film film = (Film) obj;
        return java.util.Objects.equals(getName(), film.getName());
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(getName());
    }
}

class Room {
    private List<Screening> screenings;

    public Room() {
        this.screenings = new ArrayList<>();
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }

    /**
     * Checks if the room is available at the specified time.
     * @param time The time to check for availability.
     * @return True if the room is available at the given time, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        if (time == null) {
            return false;
        }
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Room room = (Room) obj;
        return java.util.Objects.equals(screenings, room.screenings);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(screenings);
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
        return java.util.Objects.equals(getTime(), screening.getTime()) &&
               java.util.Objects.equals(getFilm(), screening.getFilm()) &&
               java.util.Objects.equals(getRoom(), screening.getRoom());
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(getTime(), getFilm(), getRoom());
    }
}

class Cinemas {
    private List<Room> rooms;
    private List<Film> films;
    private List<Screening> screenings;

    public Cinemas() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema if it is not already registered.
     * @param room The room to add.
     * @return True if the room was added successfully, false if it already exists or is null.
     */
    public boolean addRoom(Room room) {
        if (room == null || rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Adds a film to the cinema if it does not already exist.
     * @param film The film to add.
     * @return True if the film was added successfully, false if it already exists or is null.
     */
    public boolean addFilm(Film film) {
        if (film == null || films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film from the cinema system and all its future screenings.
     * @param film The film to remove.
     * @param currentTime The current time to determine future screenings.
     * @return True if the film was removed successfully, false otherwise.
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
        for (Screening screening : toRemove) {
            screenings.remove(screening);
            screening.getRoom().getScreenings().remove(screening);
        }
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to assign the screening to.
     * @param room The room where the screening will take place.
     * @param screening The screening to assign.
     * @param currentTime The current time to validate against.
     * @return True if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (screening.getTime().before(currentTime)) {
            return false;
        }
        if (!films.contains(film)) {
            return false;
        }
        if (!rooms.contains(room)) {
            return false;
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false;
        }
        screenings.add(screening);
        room.getScreenings().add(screening);
        return true;
    }

    /**
     * Cancels a future screening if it exists and the screening time is after the current time.
     * @param screening The screening to cancel.
     * @param currentTime The current time to validate against.
     * @return True if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) {
            return false;
        }
        if (!screening.getTime().after(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        screening.getRoom().getScreenings().remove(screening);
        return true;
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

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}
/*=== COMPILE LOG ===
2025-06-28 20:28:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
