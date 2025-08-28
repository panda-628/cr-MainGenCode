import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a cinema system with rooms, films, and screenings.
 */
 class Cinema {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();

    // Helper methods to find rooms/films
public Cinema() {
    }
    private Room findRoom(String roomId) {
        for (Room room : rooms) {
            if (room.getRoomId().equals(roomId)) {
                return room;
            }
        }
        return null;
    }

    private Film findFilm(String title) {
        for (Film film : films) {
            if (film.getTitle().equals(title)) {
                return film;
            }
        }
        return null;
    }

    /**
     * Add a room to the cinema.
     * @param room The room to be added.
     * @return true if the room is successfully added, false if the room already exists.
     */
    public boolean addRoom(Room room) {
        if (findRoom(room.getRoomId()) != null) {
            return false; // Room already exists
        }
        rooms.add(room);
        return true;
    }

    /**
     * Check a room's availability at a given time.
     * @param roomId The room identifier.
     * @param timeStr The time string in the format "yyyy-MM-dd HH:mm:ss".
     * @return true if the room exists and is available at the given time, 
     *         false if the room does not exist, the time is invalid, or the room is not available.
     */
    public boolean isRoomAvailable(String roomId, String timeStr) {
        Room room = findRoom(roomId);
        if (room == null) {
            return false; // Room not registered
        }
        
        LocalDateTime time;
        try {
            time = LocalDateTime.parse(timeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeParseException e) {
            return false; // Invalid time format
        }
        
        return room.isAvailable(time);
    }

    /**
     * Add a film to the cinema.
     * @param film The film to be added.
     * @return true if the film is successfully added, false if the film already exists.
     */
    public boolean addFilm(Film film) {
        if (findFilm(film.getTitle()) != null) {
            return false; // Film already exists
        }
        films.add(film);
        return true;
    }

    /**
     * Remove a film from the cinema system and remove all its future screenings.
     * @param filmTitle The title of the film to be removed.
     * @param currentTimeStr The current time string in the format "yyyy-MM-dd HH:mm:ss".
     * @return true if the film is successfully removed, false if the film does not exist 
     *         or the current time is invalid.
     */
    public boolean removeFilm(String filmTitle, String currentTimeStr) {
        Film film = findFilm(filmTitle);
        if (film == null) {
            return false; // Film doesn't exist
        }
        
        LocalDateTime currentTime;
        try {
            currentTime = LocalDateTime.parse(currentTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeParseException e) {
            return false; // Invalid time format
        }
        
        // Remove future screenings of this film
        List<Screening> screeningsCopy = new ArrayList<>(film.getScreenings());
        for (Screening screening : screeningsCopy) {
            if (!screening.getScreeningTime().isBefore(currentTime)) {
                // Remove from associated room
                Room room = screening.getRoom();
                if (room != null) {
                    room.removeScreening(screening);
                }
                // Remove from film
                film.removeScreening(screening);
            }
        }
        
        // Remove film from cinema
        films.remove(film);
        return true;
    }

    /**
     * Assign a screening to a film and room at a specific time.
     * @param filmTitle The title of the film.
     * @param roomId The room identifier.
     * @param screeningTimeStr The screening time string in the format "yyyy-MM-dd HH:mm:ss".
     * @param currentTimeStr The current time string in the format "yyyy-MM-dd HH:mm:ss".
     * @return true if the screening is assigned successfully, false if any condition fails 
     *         (current time not before screening time, film not found, room not found, 
     *          room not available, or time format invalid).
     */
    public boolean assignScreening(String filmTitle, String roomId, String screeningTimeStr, String currentTimeStr) {
        // Parse times
        LocalDateTime screeningTime;
        LocalDateTime currentTime;
        try {
            screeningTime = LocalDateTime.parse(screeningTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            currentTime = LocalDateTime.parse(currentTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeParseException e) {
            return false; // Invalid time format
        }
        
        // Validate time sequence
        if (!currentTime.isBefore(screeningTime)) {
            return false;
        }
        
        // Verify film exists
        Film film = findFilm(filmTitle);
        if (film == null) {
            return false;
        }
        
        // Verify room exists
        Room room = findRoom(roomId);
        if (room == null) {
            return false;
        }
        
        // Check room availability
        if (!room.isAvailable(screeningTime)) {
            return false;
        }
        
        // Create and assign screening
        Screening screening = new Screening();
        screening.setScreeningTime(screeningTime);
        screening.setFilm(film);
        screening.setRoom(room);
        
        // Add to film and room
        film.addScreening(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancel a future screening.
     * @param roomId The room identifier.
     * @param screeningTimeStr The screening time string in the format "yyyy-MM-dd HH:mm:ss".
     * @param currentTimeStr The current time string in the format "yyyy-MM-dd HH:mm:ss".
     * @return true if the screening is canceled successfully, false if the screening does not exist, 
     *         the screening time is not after the current time, or the time format is invalid.
     */
    public boolean cancelScreening(String roomId, String screeningTimeStr, String currentTimeStr) {
        // Parse times
        LocalDateTime screeningTime;
        LocalDateTime currentTime;
        try {
            screeningTime = LocalDateTime.parse(screeningTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            currentTime = LocalDateTime.parse(currentTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeParseException e) {
            return false; // Invalid time format
        }
        
        // Validate cancellation condition
        if (!screeningTime.isAfter(currentTime)) {
            return false;
        }
        
        // Find room
        Room room = findRoom(roomId);
        if (room == null) {
            return false;
        }
        
        // Find screening by time
        Screening screening = room.getScreeningAt(screeningTime);
        if (screening == null) {
            return false;
        }
        
        // Remove screening
        screening.getFilm().removeScreening(screening);
        room.removeScreening(screening);
        return true;
    }

    // Getters and setters
    public List<Room> getRooms() { return rooms; }
    public void setRooms(List<Room> rooms) { this.rooms = rooms; }
    public List<Film> getFilms() { return films; }
    public void setFilms(List<Film> films) { this.films = films; }
}

/**
 * Represents a cinema room.
 */
class Room {
    private String roomId;
    private List<Screening> screenings = new ArrayList<>();

public Room() {
    }
    public Room(String roomId) {
        this.roomId = roomId;
    }

    /**
     * Check if the room is available at a specific time.
     * @param time The time to check.
     * @return true if available, false if already booked or time is invalid.
     */
    public boolean isAvailable(LocalDateTime time) {
        for (Screening screening : screenings) {
            if (screening.getScreeningTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Add a screening to the room.
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Remove a screening from the room.
     * @param screening The screening to remove.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    /**
     * Get a screening at a specific time.
     * @param time The screening time.
     * @return Screening if found, null otherwise.
     */
    public Screening getScreeningAt(LocalDateTime time) {
        for (Screening screening : screenings) {
            if (screening.getScreeningTime().equals(time)) {
                return screening;
            }
        }
        return null;
    }

    // Getters and setters
    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }
    public List<Screening> getScreenings() { return screenings; }
    public void setScreenings(List<Screening> screenings) { this.screenings = screenings; }
}

/**
 * Represents a film.
 */
class Film {
    private String title;
    private List<Screening> screenings = new ArrayList<>();

public Film() {
    }
    public Film(String title) {
        this.title = title;
    }

    /**
     * Add a screening for this film.
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Remove a screening for this film.
     * @param screening The screening to remove.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<Screening> getScreenings() { return screenings; }
    public void setScreenings(List<Screening> screenings) { this.screenings = screenings; }
}

/**
 * Represents a film screening.
 */
class Screening {
    private Film film;
    private Room room;
    private LocalDateTime screeningTime;

    // Getters and setters
public Screening() {
    }
    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }
    public Room getRoom() { return room; }
    public void setRoom(Room room) { this.room = room; }
    public LocalDateTime getScreeningTime() { return screeningTime; }
    public void setScreeningTime(LocalDateTime screeningTime) { this.screeningTime = screeningTime; }
}
/*=== COMPILE LOG ===
2025-07-01 17:40:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
