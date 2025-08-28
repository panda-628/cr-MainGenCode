import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a cinema with rooms, films, and screenings.
 */
 class Cinema {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it is not already registered.
     * @param room The room to be added.
     * @return true if the room is added successfully, false if it already exists.
     */
public Cinema() {
    }
    public boolean addRoom(Room room) {
        if (rooms.stream().anyMatch(r -> r.getId().equals(room.getId()))) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks if a room is available at a given time.
     * @param roomId The ID of the room to check.
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(String roomId, LocalDateTime time) {
        Room room = rooms.stream().filter(r -> r.getId().equals(roomId)).findFirst().orElse(null);
        if (room == null || time == null) {
            return false;
        }
        return room.isAvailable(time);
    }

    /**
     * Adds a film to the cinema if it does not already exist.
     * @param film The film to be added.
     * @return true if the film is added successfully, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (films.stream().anyMatch(f -> f.getId().equals(film.getId()))) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and cancels all its future screenings.
     * @param filmId The ID of the film to be removed.
     * @param currentTime The current time.
     * @return true if the film is removed successfully, false if it does not exist.
     */
    public boolean removeFilm(String filmId, LocalDateTime currentTime) {
        Film film = films.stream().filter(f -> f.getId().equals(filmId)).findFirst().orElse(null);
        if (film == null) {
            return false;
        }
        screenings.removeIf(s -> s.getFilm().getId().equals(filmId) && s.getScreeningTime().isAfter(currentTime));
        films.remove(film);
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param filmId The ID of the film.
     * @param roomId The ID of the room.
     * @param screeningTime The time of the screening.
     * @param currentTime The current time.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(String filmId, String roomId, LocalDateTime screeningTime, LocalDateTime currentTime) {
        if (screeningTime.isBefore(currentTime)) {
            return false;
        }
        Film film = films.stream().filter(f -> f.getId().equals(filmId)).findFirst().orElse(null);
        Room room = rooms.stream().filter(r -> r.getId().equals(roomId)).findFirst().orElse(null);
        if (film == null || room == null || !room.isAvailable(screeningTime)) {
            return false;
        }
        Screening screening = new Screening(film, room, screeningTime);
        screenings.add(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening.
     * @param screeningId The ID of the screening to cancel.
     * @param currentTime The current time.
     * @return true if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(String screeningId, LocalDateTime currentTime) {
        Optional<Screening> screeningOpt = screenings.stream()
                .filter(s -> s.getId().equals(screeningId) && s.getScreeningTime().isAfter(currentTime))
                .findFirst();
        if (screeningOpt.isEmpty()) {
            return false;
        }
        Screening screening = screeningOpt.get();
        screenings.remove(screening);
        screening.getRoom().removeScreening(screening);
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

/**
 * Represents a room in the cinema.
 */
class Room {
    private String id;
    private List<Screening> screenings = new ArrayList<>();

public Room() {
    }
    public Room(String id) {
        this.id = id;
    }

    /**
     * Checks if the room is available at a given time.
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean isAvailable(LocalDateTime time) {
        return screenings.stream().noneMatch(s -> s.getScreeningTime().isEqual(time));
    }

    /**
     * Adds a screening to the room.
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from the room.
     * @param screening The screening to remove.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    // Getters and Setters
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
}

/**
 * Represents a film shown in the cinema.
 */
class Film {
    private String id;
    private String title;

public Film() {
    }
    public Film(String id, String title) {
        this.id = id;
        this.title = title;
    }

    // Getters and Setters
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
}

/**
 * Represents a screening of a film in a room at a specific time.
 */
class Screening {
    private String id;
    private Film film;
    private Room room;
    private LocalDateTime screeningTime;

public Screening() {
        this.id = java.util.UUID.randomUUID().toString();
    }
    public Screening(Film film, Room room, LocalDateTime screeningTime) {
        this.id = java.util.UUID.randomUUID().toString();
        this.film = film;
        this.room = room;
        this.screeningTime = screeningTime;
    }

    // Getters and Setters
    public String getId() {
        return id;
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
}
/*=== COMPILE LOG ===
2025-06-29 10:06:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
