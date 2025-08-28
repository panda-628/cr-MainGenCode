import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Screening {
    private Film film;
    private Room room;
    private LocalDateTime time;

public Screening() {
    }
    public Screening(Film film, Room room, LocalDateTime time) {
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

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Screening screening = (Screening) obj;
        return Objects.equals(film.getId(), screening.film.getId()) &&
               Objects.equals(room.getId(), screening.room.getId()) &&
               Objects.equals(time, screening.time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(film.getId(), room.getId(), time);
    }
}

class Room {
    private String id;
    private List<Screening> screenings;

public Room() {
        this.screenings = new ArrayList<>();
    }
    public Room(String id) {
        this.id = id;
        this.screenings = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
        return Objects.equals(id, room.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Film {
    private String id;
    private String title;
    private List<Screening> screenings;

public Film() {
        this.screenings = new ArrayList<>();
    }
    public Film(String id, String title) {
        this.id = id;
        this.title = title;
        this.screenings = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
        return Objects.equals(id, film.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

 class Cinema {
    private List<Room> rooms;
    private List<Film> films;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * @param room The room to add.
     * @return True if the room was added, false otherwise.
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Checks if a room is available at a specific time.
     * @param room The room to check.
     * @param timeStr The time to check in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(Room room, String timeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime time = LocalDateTime.parse(timeStr, formatter);
            if (!rooms.contains(room)) {
                return false;
            }
            for (Screening screening : room.getScreenings()) {
                if (screening.getTime().equals(time)) {
                    return false;
                }
            }
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * @param film The film to add.
     * @return True if the film was added, false otherwise.
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film and all its future screenings from the cinema.
     * @param film The film to remove.
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the film was removed, false otherwise.
     */
    public boolean removeFilm(Film film, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);
            if (!films.contains(film)) {
                return false;
            }
            List<Screening> toRemove = new ArrayList<>();
            for (Screening screening : film.getScreenings()) {
                if (screening.getTime().isAfter(currentTime) || screening.getTime().equals(currentTime)) {
                    toRemove.add(screening);
                }
            }
            for (Screening screening : toRemove) {
                film.getScreenings().remove(screening);
                Room room = screening.getRoom();
                room.getScreenings().remove(screening);
            }
            films.remove(film);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Assigns a screening to a film and room if conditions are met.
     * @param film The film to assign.
     * @param room The room to assign.
     * @param screeningTimeStr Screening time in "yyyy-MM-dd HH:mm:ss" format.
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the screening was assigned, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, String screeningTimeStr, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime screeningTime = LocalDateTime.parse(screeningTimeStr, formatter);
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);

            if (currentTime.isAfter(screeningTime) || currentTime.equals(screeningTime)) {
                return false;
            }

            if (!films.contains(film)) {
                return false;
            }

            if (!rooms.contains(room)) {
                return false;
            }

            if (!checkRoomAvailability(room, screeningTimeStr)) {
                return false;
            }

            Screening screening = new Screening(film, room, screeningTime);
            film.getScreenings().add(screening);
            room.getScreenings().add(screening);

            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Cancels a future screening if it exists and is scheduled after the current time.
     * @param screening The screening to cancel.
     * @param currentTimeStr Current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the screening was canceled, false otherwise.
     */
    public boolean cancelScreening(Screening screening, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);
            LocalDateTime screeningTime = screening.getTime();

            if (screeningTime.isBefore(currentTime) || screeningTime.equals(currentTime)) {
                return false;
            }

            Film film = screening.getFilm();
            Room room = screening.getRoom();

            if (!film.getScreenings().contains(screening)) {
                return false;
            }
            if (!room.getScreenings().contains(screening)) {
                return false;
            }

            film.getScreenings().remove(screening);
            room.getScreenings().remove(screening);

            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:06:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
