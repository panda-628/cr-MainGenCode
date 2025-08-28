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
}

class Room {
    private List<Screening> screenings;

    public Room() {
        this.screenings = new ArrayList<>();
    }

    /**
     * Checks if the room is available at the specified time.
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

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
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
     * Adds a room to the cinema if it's not already registered.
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
     * Adds a film to the cinema if it's not already registered.
     * @param film The film to be added.
     * @return true if the film was added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film from the cinema system and all its future screenings.
     * @param film The film to be removed.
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
        for (Screening s : toRemove) {
            screenings.remove(s);
            Room room = s.getRoom();
            if (room.getScreenings().contains(s)) {
                room.getScreenings().remove(s);
            }
        }
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to be assigned.
     * @param room The room where the screening will take place.
     * @param screening The screening to be assigned.
     * @param currentTime The current time to validate the assignment.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        if (!rooms.contains(room)) {
            return false;
        }
        if (currentTime.after(screening.getTime())) {
            return false;
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false;
        }

        screening.setFilm(film);
        screening.setRoom(room);

        this.screenings.add(screening);
        room.getScreenings().add(screening);

        return true;
    }

    /**
     * Cancels a future screening.
     * @param screening The screening to be canceled.
     * @param currentTime The current time to validate the cancellation.
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!this.screenings.contains(screening)) {
            return false;
        }
        if (screening.getTime().before(currentTime) || screening.getTime().equals(currentTime)) {
            return false;
        }

        this.screenings.remove(screening);

        Room room = screening.getRoom();
        if (room.getScreenings().contains(screening)) {
            room.getScreenings().remove(screening);
        }

        return true;
    }

    // Getters and Setters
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
2025-06-28 20:32:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
