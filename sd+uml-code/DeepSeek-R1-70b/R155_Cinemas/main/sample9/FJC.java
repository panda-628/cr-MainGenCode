import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

class Room {
    private String name;

    public Room(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

class Film {
    private String title;

    public Film(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Date time, Film film, Room room) {
        this.time = time;
        this.film = film;
        this.room = room;
    }

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Screening screening = (Screening) obj;
        return Objects.equals(time, screening.time) &&
               Objects.equals(film, screening.film) &&
               Objects.equals(room, screening.room);
    }

    @Override
    public int hashCode() {
        return Objects.hash(time, film, room);
    }
}

class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * @param room The room to be added.
     * @return true if the room was added successfully, false otherwise.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * @param film The film to be added.
     * @return true if the film was added successfully, false otherwise.
     */
    public boolean addFilm(Film film) {
        if (films.contains(film)) {
            return false;
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and all its future screenings from the cinema.
     * @param film The film to be removed.
     * @param currentTime The current time to determine future screenings.
     * @return true if the film was removed successfully, false otherwise.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        Iterator<Screening> iterator = screenings.iterator();
        while (iterator.hasNext()) {
            Screening screening = iterator.next();
            if (screening.getFilm().equals(film) && screening.getTime().after(currentTime)) {
                iterator.remove();
            }
        }
        return true;
    }

    /**
     * Assigns a screening to a film and room if the conditions are met.
     * @param film The film to be assigned.
     * @param room The room where the screening will take place.
     * @param screening The screening to be assigned.
     * @param currentTime The current time to validate the assignment.
     * @return true if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (currentTime.after(screening.getTime())) {
            return false;
        }
        if (!films.contains(film)) {
            return false;
        }
        if (!rooms.contains(room)) {
            return false;
        }
        if (!isRoomAvailable(room, screening.getTime())) {
            return false;
        }
        screenings.add(screening);
        return true;
    }

    /**
     * Cancels a future screening if it exists and the screening time is after the current time.
     * @param screening The screening to be canceled.
     * @param currentTime The current time to determine if the screening is in the future.
     * @return true if the screening was canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) {
            return false;
        }
        if (screening.getTime().before(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        return true;
    }

    /**
     * Checks if a room is available at a specific time.
     * @param room The room to check.
     * @param time The time to check for availability.
     * @return true if the room is available, false otherwise.
     */
    private boolean isRoomAvailable(Room room, Date time) {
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
}
/*=== COMPILE LOG ===
2025-06-28 20:10:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample9\src\FJC.java:157: 错误: 找不到符号
        Iterator<Screening> iterator = screenings.iterator();
        ^
  符号:   类 Iterator
  位置: 类 Cinemas
1 个错误
=== END COMPILE LOG ===*/
