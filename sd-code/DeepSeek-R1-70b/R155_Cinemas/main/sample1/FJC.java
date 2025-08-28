import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a cinema with rooms and films.
 */
class Cinema {
    private List<Room> rooms;
    private List<Film> films;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * 
     * @param room The room to add.
     * @return True if the room was added, false otherwise.
     */
    public boolean addRoom(Room room) {
        if (!rooms.stream().anyMatch(r -> r.getId().equals(room.getId()))) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Checks if a room is available at a specific time.
     * 
     * @param roomId  The ID of the room to check.
     * @param timeStr The time to check in yyyy-MM-dd HH:mm:ss format.
     * @return True if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(String roomId, String timeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime time = LocalDateTime.parse(timeStr, formatter);

            Room room = rooms.stream()
                    .filter(r -> r.getId().equals(roomId))
                    .findFirst()
                    .orElse(null);

            if (room == null) {
                return false;
            }

            return room.getScreenings().stream()
                    .noneMatch(s -> s.getTime().equals(time));
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * 
     * @param film The film to add.
     * @return True if the film was added, false otherwise.
     */
    public boolean addFilm(Film film) {
        if (!films.stream().anyMatch(f -> f.getId().equals(film.getId()))) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film and all its future screenings.
     * 
     * @param filmId         The ID of the film to remove.
     * @param currentTimeStr The current time in yyyy-MM-dd HH:mm:ss format.
     * @return True if the film was removed, false otherwise.
     */
    public boolean removeFilm(String filmId, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);

            Film filmToRemove = films.stream()
                    .filter(f -> f.getId().equals(filmId))
                    .findFirst()
                    .orElse(null);

            if (filmToRemove == null) {
                return false;
            }

            films.remove(filmToRemove);

            for (Screening screening : new ArrayList<>(filmToRemove.getScreenings())) {
                if (screening.getTime().isAfter(currentTime)) {
                    filmToRemove.removeScreening(screening);
                    Room room = screening.getRoom();
                    if (room != null) {
                        room.removeScreening(screening);
                    }
                }
            }

            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Assigns a screening to a film and room.
     * 
     * @param filmId           The ID of the film.
     * @param roomId           The ID of the room.
     * @param screeningTimeStr The screening time in yyyy-MM-dd HH:mm:ss format.
     * @param currentTimeStr   The current time in yyyy-MM-dd HH:mm:ss format.
     * @return True if the screening was assigned, false otherwise.
     */
    public boolean assignScreening(String filmId, String roomId, String screeningTimeStr, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime screeningTime = LocalDateTime.parse(screeningTimeStr, formatter);
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);

            if (!screeningTime.isAfter(currentTime)) {
                return false;
            }

            Film film = films.stream()
                    .filter(f -> f.getId().equals(filmId))
                    .findFirst()
                    .orElse(null);

            if (film == null) {
                return false;
            }

            Room room = rooms.stream()
                    .filter(r -> r.getId().equals(roomId))
                    .findFirst()
                    .orElse(null);

            if (room == null) {
                return false;
            }

            if (!checkRoomAvailability(roomId, screeningTimeStr)) {
                return false;
            }

            Screening screening = new Screening(film, room, screeningTime);
            room.addScreening(screening);
            film.addScreening(screening);

            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Cancels a future screening.
     * 
     * @param roomId           The ID of the room.
     * @param screeningTimeStr The time of the screening to cancel.
     * @param currentTimeStr   The current time.
     * @return True if the screening was canceled, false otherwise.
     */
    public boolean cancelScreening(String roomId, String screeningTimeStr, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime screeningTime = LocalDateTime.parse(screeningTimeStr, formatter);
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);

            if (!screeningTime.isAfter(currentTime)) {
                return false;
            }

            Room room = rooms.stream()
                    .filter(r -> r.getId().equals(roomId))
                    .findFirst()
                    .orElse(null);

            if (room == null) {
                return false;
            }

            Screening screeningToRemove = room.getScreenings().stream()
                    .filter(s -> s.getTime().equals(screeningTime))
                    .findFirst()
                    .orElse(null);

            if (screeningToRemove == null) {
                return false;
            }

            room.removeScreening(screeningToRemove);
            Film film = screeningToRemove.getFilm();
            if (film != null) {
                film.removeScreening(screeningToRemove);
            }

            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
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
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private String id;
    private String name;
    private List<Screening> screenings;

public Room() {
        this.screenings = new ArrayList<>();
    }
    public Room(String id, String name) {
        this.id = id;
        this.name = name;
        this.screenings = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void addScreening(Screening screening) {
        this.screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        this.screenings.remove(screening);
    }
}

/**
 * Represents a film.
 */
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

    public void addScreening(Screening screening) {
        this.screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        this.screenings.remove(screening);
    }
}

/**
 * Represents a screening.
 */
class Screening {
    private LocalDateTime time;
    private Film film;
    private Room room;

public Screening() {
    }
    public Screening(Film film, Room room, LocalDateTime time) {
        this.film = film;
        this.room = room;
        this.time = time;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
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
/*
 * === COMPILE LOG ===
 * 2025-06-29 20:59:20
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
