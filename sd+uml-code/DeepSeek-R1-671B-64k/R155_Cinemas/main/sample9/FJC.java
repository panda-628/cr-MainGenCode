import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it is not already registered.
     * @param room The room to add
     * @return true if the room was added, false if it already exists
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks if a room is available at a specified time. The room must be registered in the cinema and not have any screenings at the given time.
     * @param room The room to check availability for
     * @param timeStr The time to check in "yyyy-MM-dd HH:mm:ss" format
     * @return true if the room is available and inputs are valid, false otherwise
     */
    public boolean checkRoomAvailability(Room room, String timeStr) {
        try {
            LocalDateTime time = parseTime(timeStr);
            return isRoomAvailable(room, time);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private boolean isRoomAvailable(Room room, LocalDateTime time) {
        if (!rooms.contains(room)) {
            return false;
        }
        for (Screening screening : screenings) {
            if (screening.getRoom().equals(room) && screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a film to the cinema if it does not already exist.
     * @param film The film to add
     * @return true if the film was added, false if it already exists
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film from the cinema and all future screenings scheduled after the current time.
     * @param film The film to remove
     * @param currentTimeStr The current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if the film was removed and future screenings canceled, false if the film was not found or the time is invalid
     */
    public boolean removeFilm(Film film, String currentTimeStr) {
        LocalDateTime currentTime;
        try {
            currentTime = parseTime(currentTimeStr);
        } catch (DateTimeParseException e) {
            return false;
        }

        if (!films.contains(film)) {
            return false;
        }

        films.remove(film);
        List<Screening> toRemove = new ArrayList<>();
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film) && !screening.getTime().isBefore(currentTime)) {
                toRemove.add(screening);
            }
        }

        for (Screening screening : toRemove) {
            screenings.remove(screening);
            screening.getFilm().removeScreening(screening);
            screening.getRoom().removeScreening(screening);
        }

        return true;
    }

    /**
     * Assigns a screening to a film and room, ensuring the current time is before the screening time, the film and room are registered, and the room is available.
     * @param film The film to assign
     * @param room The room to assign
     * @param screening The screening to be assigned
     * @param currentTimeStr The current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if the screening was successfully assigned, false otherwise
     */
    public boolean assignScreening(Film film, Room room, Screening screening, String currentTimeStr) {
        LocalDateTime currentTime;
        LocalDateTime screeningTime = screening.getTime();

        try {
            currentTime = parseTime(currentTimeStr);
        } catch (DateTimeParseException e) {
            return false;
        }

        if (currentTime.isAfter(screeningTime) || currentTime.equals(screeningTime)) {
            return false;
        }

        if (!films.contains(film) || !rooms.contains(room)) {
            return false;
        }

        if (!isRoomAvailable(room, screeningTime)) {
            return false;
        }

        screenings.add(screening);
        film.addScreening(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening if it exists and the screening time is after the current time.
     * @param screening The screening to cancel
     * @param currentTimeStr The current time in "yyyy-MM-dd HH:mm:ss" format
     * @return true if the screening was canceled, false otherwise
     */
    public boolean cancelScreening(Screening screening, String currentTimeStr) {
        LocalDateTime currentTime;
        try {
            currentTime = parseTime(currentTimeStr);
        } catch (DateTimeParseException e) {
            return false;
        }

        if (!screenings.contains(screening)) {
            return false;
        }

        LocalDateTime screeningTime = screening.getTime();
        if (screeningTime.isAfter(currentTime)) {
            screenings.remove(screening);
            screening.getFilm().removeScreening(screening);
            screening.getRoom().removeScreening(screening);
            return true;
        }
        return false;
    }

    private LocalDateTime parseTime(String timeStr) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.parse(timeStr, formatter);
    }
}

class Room {
    private List<Screening> screenings = new ArrayList<>();

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public boolean removeScreening(Screening screening) {
        return screenings.remove(screening);
    }

    public List<Screening> getScreenings() {
        return new ArrayList<>(screenings);
    }
}

class Film {
    private List<Screening> screenings = new ArrayList<>();

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public boolean removeScreening(Screening screening) {
        return screenings.remove(screening);
    }

    public List<Screening> getScreenings() {
        return new ArrayList<>(screenings);
    }
}

class Screening {
    private LocalDateTime time;
    private Film film;
    private Room room;

    public Screening(LocalDateTime time, Film film, Room room) {
        this.time = time;
        this.film = film;
        this.room = room;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public Film getFilm() {
        return film;
    }

    public Room getRoom() {
        return room;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:34:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
