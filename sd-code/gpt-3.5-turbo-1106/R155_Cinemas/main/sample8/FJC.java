import java.util.ArrayList;
import java.util.List;

 class Cinema {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();

public Cinema() {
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

    /**
     * Add a room to the cinema.
     * @param room The room to be added
     * @return true if the room is added, false if it already exists
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Add a film to the cinema.
     * @param film The film to be added
     * @return true if the film is added, false if it already exists
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Remove a film from the cinema system at the specified current time.
     * @param film The film to be removed
     * @param currentTime The current time
     * @return true if the film is removed successfully, false if it does not exist
     */
    public boolean removeFilm(Film film, String currentTime) {
        if (films.contains(film)) {
            for (Room room : rooms) {
                room.cancelScreening(film, currentTime);
            }
            films.remove(film);
            return true;
        }
        return false;
    }
}

 class Room {
    private String roomName;
    private List<Screening> screenings = new ArrayList<>();

public Room() {
    }
    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }

    /**
     * Check a room’s availability at a given time.
     * @param time The time to check availability
     * @return true if the room is available, false if it is already assigned or the inputs are invalid
     */
    public boolean checkRoomAvailability(String time) {
        for (Screening screening : screenings) {
            if (screening.getScreeningTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Assign a screening to the room at a specific screening time and current time.
     * @param film The film for the screening
     * @param screeningTime The screening time
     * @param currentTime The current time
     * @return true if the screening is assigned successfully, false otherwise
     */
    public boolean assignScreening(Film film, String screeningTime, String currentTime) {
        if (checkRoomAvailability(screeningTime) && screeningTime.compareTo(currentTime) > 0) {
            Screening screening = new Screening(film, screeningTime);
            screenings.add(screening);
            return true;
        }
        return false;
    }

    /**
     * Cancel a future screening at a given current time.
     * @param film The film of the screening to be canceled
     * @param currentTime The current time
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancelScreening(Film film, String currentTime) {
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film) && screening.getScreeningTime().compareTo(currentTime) > 0) {
                screenings.remove(screening);
                return true;
            }
        }
        return false;
    }
}

 class Film {
    private String filmName;

public Film() {
    }
    public String getFilmName() {
        return filmName;
    }

    public void setFilmName(String filmName) {
        this.filmName = filmName;
    }
}

 class Screening {
    private Film film;
    private String screeningTime;

public Screening() {
    }
    public Screening(Film film, String screeningTime) {
        this.film = film;
        this.screeningTime = screeningTime;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public String getScreeningTime() {
        return screeningTime;
    }

    public void setScreeningTime(String screeningTime) {
        this.screeningTime = screeningTime;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:42:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
