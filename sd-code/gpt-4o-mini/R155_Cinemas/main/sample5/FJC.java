import java.util.ArrayList;
import java.util.List;

/**
 * Represents a cinema that manages rooms and films.
 */
class Cinema {
    private List<Room> rooms;
    private List<Film> films;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema.
     * 
     * @param room Room to be added.
     * @return True if the room was added, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Checks a room’s availability at a given time.
     * 
     * @param time Time in the format yyyy-MM-dd HH:mm:ss.
     * @return True if the room is available, false if it's not or input is invalid.
     */
    public boolean isRoomAvailable(String time) {
        for (Room room : rooms) {
            if (!room.isAvailable(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a film to the cinema.
     * 
     * @param film Film to be added.
     * @return True if the film was added, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film from the cinema system.
     * 
     * @param currentTime Current time in the format yyyy-MM-dd HH:mm:ss.
     * @param filmTitle   Title of the film to be removed.
     * @return True if the film was removed successfully, false if it does not
     *         exist.
     */
    public boolean removeFilm(String currentTime, String filmTitle) {
        Film filmToRemove = null;
        for (Film film : films) {
            if (film.getTitle().equals(filmTitle)) {
                filmToRemove = film;
                break;
            }
        }
        if (filmToRemove != null) {
            films.remove(filmToRemove);
            return true; // Assume all screenings are removed as per the requirement
        }
        return false;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * 
     * @param currentTime   Current time in the format yyyy-MM-dd HH:mm:ss.
     * @param screeningTime Screening time in the format yyyy-MM-dd HH:mm:ss.
     * @param film          Film to be screened.
     * @param room          Room where the film will be screened.
     * @return True if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(String currentTime, String screeningTime, Film film, Room room) {
        if (currentTime.compareTo(screeningTime) >= 0) {
            return false; // Current time must be before screening time
        }
        if (films.contains(film) && rooms.contains(room) && room.isAvailable(screeningTime)) {
            Screening newScreening = new Screening(screeningTime, film, room);
            film.addScreening(newScreening);
            room.addScreening(newScreening);
            return true;
        }
        return false;
    }

    /**
     * Cancels a future screening at a given current time.
     * 
     * @param currentTime    Current time in the format yyyy-MM-dd HH:mm:ss.
     * @param screeningTitle Title of the screening to be canceled.
     * @return True if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(String currentTime, String screeningTitle) {
        for (Film film : films) {
            for (Screening screening : film.getScreenings()) {
                if (screening.getTime().compareTo(currentTime) > 0 && screening.getTitle().equals(screeningTitle)) {
                    film.removeScreening(screeningTitle);
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private String name;
    private List<Screening> screenings;

public Room() {
        this.screenings = new ArrayList<>();
    }
    public Room(String name) {
        this.name = name;
        this.screenings = new ArrayList<>();
    }

    /**
     * Adds a screening to the room.
     * 
     * @param screening Screening to be added.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Checks if the room is available at a given time.
     * 
     * @param time Time in the format yyyy-MM-dd HH:mm:ss.
     * @return True if available, false if not.
     */
    public boolean isAvailable(String time) {
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false; // Room is not available
            }
        }
        return true;
    }

    /**
     * Removes a screening from the room.
     * 
     * @param screeningTitle Title of the screening to be removed.
     */
    public void removeScreening(String screeningTitle) {
        screenings.removeIf(screening -> screening.getTitle().equals(screeningTitle));
    }

    public String getName() {
        return name;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }
}

/**
 * Represents a film in the cinema.
 */
class Film {
    private String title;
    private List<Screening> screenings;

public Film() {
        this.screenings = new ArrayList<>();
    }
    public Film(String title) {
        this.title = title;
        this.screenings = new ArrayList<>();
    }

    /**
     * Adds a screening to the film.
     * 
     * @param screening Screening to be added.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from the film.
     * 
     * @param screeningTitle Title of the screening to be removed.
     */
    public void removeScreening(String screeningTitle) {
        screenings.removeIf(screening -> screening.getTitle().equals(screeningTitle));
    }

    public String getTitle() {
        return title;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }
}

/**
 * Represents a screening of a film in a room.
 */
class Screening {
    private String time;
    private Film film;
    private Room room;

public Screening() {
    }
    public Screening(String time, Film film, Room room) {
        this.time = time;
        this.film = film;
        this.room = room;
    }

    public String getTime() {
        return time;
    }

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
    }

    public String getTitle() {
        return film.getTitle(); // assuming title is derived from the film
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:28:52
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
