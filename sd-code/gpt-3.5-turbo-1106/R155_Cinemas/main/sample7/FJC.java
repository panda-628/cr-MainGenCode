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
     * @return true if the room is added successfully, false if the room already exists
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Add a film to the cinema.
     * @param film The film to be added
     * @return true if the film is added successfully, false if the film already exists
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Remove a film from the cinema system.
     * @param film The film to be removed
     * @param currentTime The current time
     * @return true if the film is removed successfully, false if the film does not exist
     */
    public boolean removeFilm(Film film, String currentTime) {
        if (films.contains(film)) {
            films.remove(film);
            for (Room room : rooms) {
                room.removeScreening(film, currentTime);
            }
            return true;
        }
        return false;
    }
}

 class Room {
    private String name;
    private List<Screening> screenings = new ArrayList<>();

public Room() {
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

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }

    /**
     * Check a room’s availability at a given time.
     * @param time The time to check room availability
     * @return true if the room is available, false if the room is already assigned or the inputs are invalid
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
     * Assign a screening to the room.
     * @param screening The screening to be assigned
     */
    public void assignScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Remove a screening from the room.
     * @param film The film of the screening to be removed
     * @param currentTime The current time
     */
    public void removeScreening(Film film, String currentTime) {
        screenings.removeIf(screening -> screening.getFilm().equals(film) && screening.getScreeningTime().compareTo(currentTime) >= 0);
    }
}

 class Film {
    private String title;
    private List<Screening> screenings = new ArrayList<>();

public Film() {
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }

    /**
     * Cancel a future screening at a given current time.
     * @param currentTime The current time
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancelFutureScreening(String currentTime) {
        return screenings.removeIf(screening -> screening.getScreeningTime().compareTo(currentTime) > 0);
    }
}

 class Screening {
    private Film film;
    private Room room;
    private String screeningTime;

public Screening() {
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

    public String getScreeningTime() {
        return screeningTime;
    }

    public void setScreeningTime(String screeningTime) {
        this.screeningTime = screeningTime;
    }

    /**
     * Assign a screening to a room at a specific screening time.
     * @param currentTime The current time
     * @return true if the screening is assigned successfully, false otherwise
     */
    public boolean assignScreening(String currentTime) {
        if (film != null && room != null && room.checkRoomAvailability(screeningTime) && currentTime.compareTo(screeningTime) < 0) {
            room.assignScreening(this);
            film.getScreenings().add(this);
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:35:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
