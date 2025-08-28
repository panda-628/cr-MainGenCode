import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a cinema with rooms, films, and screenings.
 */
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
     * Adds a room to the cinema if it does not already exist.
     *
     * @param room The room to add.
     * @return true if the room was added, false otherwise.
     */
    public boolean addRoom(Room room) {
        for (Room r : rooms) {
            if (r.getName().equals(room.getName())) {
                return false;
            }
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks if a room is available at a specific time.
     *
     * @param room      The room to check.
     * @param timeStr   The time to check in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(Room room, String timeStr) {
        if (!rooms.contains(room)) {
            return false;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime time = LocalDateTime.parse(timeStr, formatter);
            for (Screening screening : room.getScreenings()) {
                if (screening.getScreeningTime().equals(time)) {
                    return false;
                }
            }
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Adds a film to the cinema if it does not already exist.
     *
     * @param film The film to add.
     * @return true if the film was added, false otherwise.
     */
    public boolean addFilm(Film film) {
        for (Film f : films) {
            if (f.getTitle().equals(film.getTitle())) {
                return false;
            }
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and all its future screenings from the cinema.
     *
     * @param film          The film to remove.
     * @param currentTimeStr The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the film was removed successfully, false otherwise.
     */
    public boolean removeFilm(Film film, String currentTimeStr) {
        if (!films.contains(film)) {
            return false;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime currentTime;
        try {
            currentTime = LocalDateTime.parse(currentTimeStr, formatter);
        } catch (DateTimeParseException e) {
            return false;
        }
        List<Screening> toRemove = new ArrayList<>();
        for (Screening screening : film.getScreenings()) {
            if (screening.getScreeningTime().isAfter(currentTime) || screening.getScreeningTime().equals(currentTime)) {
                toRemove.add(screening);
            }
        }
        for (Screening screening : toRemove) {
            screenings.remove(screening);
            Room room = screening.getRoom();
            room.getScreenings().remove(screening);
            film.getScreenings().remove(screening);
        }
        films.remove(film);
        return true;
    }

    /**
     * Assigns a screening to a film and room if the conditions are met.
     *
     * @param film           The film to assign the screening to.
     * @param room          The room where the screening will take place.
     * @param screeningTime The time of the screening in "yyyy-MM-dd HH:mm:ss" format.
     * @param currentTimeStr The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, String screeningTime, String currentTimeStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime screeningTimeObj;
        LocalDateTime currentTimeObj;
        try {
            screeningTimeObj = LocalDateTime.parse(screeningTime, formatter);
            currentTimeObj = LocalDateTime.parse(currentTimeStr, formatter);
        } catch (DateTimeParseException e) {
            return false;
        }
        if (!currentTimeObj.isBefore(screeningTimeObj)) {
            return false;
        }
        if (!films.contains(film) || !rooms.contains(room)) {
            return false;
        }
        if (!checkRoomAvailability(room, screeningTime)) {
            return false;
        }
        Screening screening = new Screening(film, room, screeningTimeObj);
        screenings.add(screening);
        film.getScreenings().add(screening);
        room.getScreenings().add(screening);
        return true;
    }

    /**
     * Cancels a future screening if it exists and is scheduled after the current time.
     *
     * @param screeningTime The time of the screening to cancel in "yyyy-MM-dd HH:mm:ss" format.
     * @param currentTimeStr The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(String screeningTime, String currentTimeStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime screeningTimeObj;
        LocalDateTime currentTimeObj;
        try {
            screeningTimeObj = LocalDateTime.parse(screeningTime, formatter);
            currentTimeObj = LocalDateTime.parse(currentTimeStr, formatter);
        } catch (DateTimeParseException e) {
            return false;
        }
        Screening toCancel = null;
        for (Screening screening : screenings) {
            if (screening.getScreeningTime().equals(screeningTimeObj) && screening.getScreeningTime().isAfter(currentTimeObj)) {
                toCancel = screening;
                break;
            }
        }
        if (toCancel == null) {
            return false;
        }
        screenings.remove(toCancel);
        toCancel.getFilm().getScreenings().remove(toCancel);
        toCancel.getRoom().getScreenings().remove(toCancel);
        return true;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Room room = (Room) obj;
        return Objects.equals(name, room.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a film shown in the cinema.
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

/**
 * Represents a scheduled screening of a film in a room.
 */
class Screening {
    private Film film;
    private Room room;
    private LocalDateTime screeningTime;

public Screening() {
    }
    public Screening(Film film, Room room, LocalDateTime screeningTime) {
        this.film = film;
        this.room = room;
        this.screeningTime = screeningTime;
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

    public LocalDateTime getScreeningTime() {
        return screeningTime;
    }

    public void setScreeningTime(LocalDateTime screeningTime) {
        this.screeningTime = screeningTime;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Screening screening = (Screening) obj;
        return Objects.equals(film, screening.film) &&
               Objects.equals(room, screening.room) &&
               Objects.equals(screeningTime, screening.screeningTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(film, room, screeningTime);
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:04:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
