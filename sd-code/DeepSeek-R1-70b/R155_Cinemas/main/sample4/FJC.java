import java.time.LocalDateTime;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a cinema with rooms and films. Manages screenings and their assignments.
 */
class Cinema {
    private Set<Room> rooms;
    private Set<Film> films;

    public Cinema() {
        this.rooms = new HashSet<>();
        this.films = new HashSet<>();
    }

    public Set<Room> getRooms() {
        return rooms;
    }

    public void setRooms(Set<Room> rooms) {
        this.rooms = rooms;
    }

    public Set<Film> getFilms() {
        return films;
    }

    public void setFilms(Set<Film> films) {
        this.films = films;
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * @param room The room to add.
     * @return True if the room was added, false otherwise.
     */
    public boolean addRoom(Room room) {
        return this.rooms.add(room);
    }

    /**
     * Checks if a room is available at a specific time.
     * @param room The room to check.
     * @param datetime The datetime to check in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(Room room, String datetime) {
        if (!this.rooms.contains(room)) {
            return false;
        }

        LocalDateTime parsedDateTime;
        try {
            parsedDateTime = LocalDateTime.parse(datetime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeException e) {
            return false;
        }

        for (Screening screening : room.getScreenings()) {
            if (screening.getDateTime().equals(parsedDateTime)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * @param film The film to add.
     * @return True if the film was added, false otherwise.
     */
    public boolean addFilm(Film film) {
        return this.films.add(film);
    }

    /**
     * Removes a film and all its future screenings from the cinema.
     * @param film The film to remove.
     * @param currentDateTime The current datetime in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the film was successfully removed, false otherwise.
     */
    public boolean removeFilm(Film film, String currentDateTime) {
        if (!this.films.contains(film)) {
            return false;
        }

        this.films.remove(film);

        LocalDateTime currentParsed;
        try {
            currentParsed = LocalDateTime.parse(currentDateTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeException e) {
            return false;
        }

        List<Screening> toRemove = new ArrayList<>();
        for (Screening screening : film.getScreenings()) {
            if (screening.getDateTime().isAfter(currentParsed) || screening.getDateTime().equals(currentParsed)) {
                toRemove.add(screening);
            }
        }

        for (Screening screening : toRemove) {
            screening.getRoom().getScreenings().remove(screening);
            film.getScreenings().remove(screening);
        }

        return true;
    }

    /**
     * Assigns a screening to a film and room if the conditions are met.
     * @param film The film to assign.
     * @param room The room to assign.
     * @param screeningTime The screening time in "yyyy-MM-dd HH:mm:ss" format.
     * @param currentDateTime The current datetime in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, String screeningTime, String currentDateTime) {
        LocalDateTime screenTime;
        LocalDateTime current;
        try {
            screenTime = LocalDateTime.parse(screeningTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            current = LocalDateTime.parse(currentDateTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeException e) {
            return false;
        }

        if (!current.isBefore(screenTime)) {
            return false;
        }

        if (!this.films.contains(film)) {
            return false;
        }

        if (!this.rooms.contains(room)) {
            return false;
        }

        if (!checkRoomAvailability(room, screeningTime)) {
            return false;
        }

        Screening screening = new Screening(film, room, screenTime);
        film.getScreenings().add(screening);
        room.getScreenings().add(screening);

        return true;
    }

    /**
     * Cancels a future screening if it exists and meets the conditions.
     * @param screening The screening to cancel.
     * @param currentDateTime The current datetime in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the screening was canceled, false otherwise.
     */
    public boolean cancelScreening(Screening screening, String currentDateTime) {
        LocalDateTime current;
        try {
            current = LocalDateTime.parse(currentDateTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeException e) {
            return false;
        }

        LocalDateTime screenTime = screening.getDateTime();
        if (!screenTime.isAfter(current)) {
            return false;
        }

        if (!this.films.contains(screening.getFilm())) {
            return false;
        }

        if (!this.rooms.contains(screening.getRoom())) {
            return false;
        }

        boolean removedFromFilm = screening.getFilm().getScreenings().remove(screening);
        boolean removedFromRoom = screening.getRoom().getScreenings().remove(screening);

        return removedFromFilm && removedFromRoom;
    }
}

/**
 * Represents a room in the cinema with a list of screenings.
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

    public boolean addScreening(Screening screening) {
        return this.screenings.add(screening);
    }

    public boolean removeScreening(Screening screening) {
        return this.screenings.remove(screening);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return Objects.equals(name, room.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a film with a list of screenings.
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

    public boolean addScreening(Screening screening) {
        return this.screenings.add(screening);
    }

    public boolean removeScreening(Screening screening) {
        return this.screenings.remove(screening);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return Objects.equals(title, film.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

/**
 * Represents a screening with a film, room, and datetime.
 */
class Screening {
    private Film film;
    private Room room;
    private LocalDateTime dateTime;

public Screening() {
    }
    public Screening(Film film, Room room, LocalDateTime dateTime) {
        this.film = film;
        this.room = room;
        this.dateTime = dateTime;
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

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Screening screening = (Screening) o;
        return Objects.equals(film, screening.film) &&
               Objects.equals(room, screening.room) &&
               Objects.equals(dateTime, screening.dateTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(film, room, dateTime);
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:48:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:232: 错误: 找不到符号
        return Objects.equals(name, room.name);
               ^
  符号:   变量 Objects
  位置: 类 Room
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:237: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Room
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:282: 错误: 找不到符号
        return Objects.equals(title, film.title);
               ^
  符号:   变量 Objects
  位置: 类 Film
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:287: 错误: 找不到符号
        return Objects.hash(title);
               ^
  符号:   变量 Objects
  位置: 类 Film
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:334: 错误: 找不到符号
        return Objects.equals(film, screening.film) &&
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:335: 错误: 找不到符号
               Objects.equals(room, screening.room) &&
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:336: 错误: 找不到符号
               Objects.equals(dateTime, screening.dateTime);
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:341: 错误: 找不到符号
        return Objects.hash(film, room, dateTime);
               ^
  符号:   变量 Objects
  位置: 类 Screening
8 个错误
=== END COMPILE LOG ===*/
