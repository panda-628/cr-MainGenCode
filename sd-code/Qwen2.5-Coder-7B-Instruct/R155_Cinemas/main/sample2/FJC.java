import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
     * @param room The room to add.
     * @return true if the room was added, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Checks if a room is available at the given time.
     * @param room The room to check.
     * @param time The time to check.
     * @return true if the room is available, false otherwise.
     */
    public boolean isRoomAvailable(Room room, LocalDateTime time) {
        return room.isAvailable(time);
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * @param film The film to add.
     * @return true if the film was added, false if it already exists.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film from the cinema and its future screenings.
     * @param film The film to remove.
     * @param currentTime The current time to check future screenings.
     * @return true if the film was removed, false otherwise.
     */
    public boolean removeFilm(Film film, LocalDateTime currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        film.getScreenings().removeIf(screening -> screening.getTime().isAfter(currentTime));
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param screening The screening details.
     * @param currentTime The current time.
     * @return true if the screening was assigned, false otherwise.
     */
    public boolean assignScreening(Screening screening, LocalDateTime currentTime) {
        if (currentTime.isAfter(screening.getTime())) {
            return false;
        }
        Room room = screening.getRoom();
        Film film = screening.getFilm();

        if (!rooms.contains(room) || !films.contains(film) || !room.isAvailable(screening.getTime())) {
            return false;
        }

        room.addScreening(screening);
        film.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening at a given time.
     * @param screeningTime The time of the screening to cancel.
     * @return true if the screening was canceled, false otherwise.
     */
    public boolean cancelScreening(LocalDateTime screeningTime) {
        Optional<Screening> screening = rooms.stream()
                .flatMap(room -> room.getScreenings().stream())
                .filter(s -> s.getTime().equals(screeningTime))
                .findFirst();

        if (screening.isPresent() && screening.get().getTime().isAfter(LocalDateTime.now())) {
            Screening s = screening.get();
            s.getRoom().getScreenings().remove(s);
            s.getFilm().getScreenings().remove(s);
            return true;
        }
        return false;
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
    private List<Screening> screenings;

    public Room() {
        this.screenings = new ArrayList<>();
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

    /**
     * Checks if the room is available at the given time.
     * @param time The time to check.
     * @return true if the room is available, false otherwise.
     */
    public boolean isAvailable(LocalDateTime time) {
        return screenings.stream().noneMatch(screening -> screening.getTime().equals(time));
    }

    // Getters and Setters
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
    private List<Screening> screenings;

    public Film() {
        this.screenings = new ArrayList<>();
    }

    /**
     * Adds a screening to the film.
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from the film.
     * @param screening The screening to remove.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    // Getters and Setters
    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
 */
 class Screening {
    privateFilm film;
    private Room room;
    private LocalDateTime time;

public Screening() {
    }
    public Screening(Film film, Room room, LocalDateTime time) {
        this.film = film;
        this.room = room;
        this.time = time;
    }

    // Getters and Setters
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
}
/*=== COMPILE LOG ===
2025-06-30 00:16:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R155_Cinemas_sample2\src\FJC.java:214: 错误: 找不到符号
    privateFilm film;
    ^
  符号:   类 privateFilm
  位置: 类 Screening
1 个错误
=== END COMPILE LOG ===*/
