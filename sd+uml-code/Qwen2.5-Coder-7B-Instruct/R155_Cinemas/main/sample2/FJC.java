import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a cinema with multiple rooms and screenings.
 */
 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Adds a room to the cinema if it is not already present.
     * @param room The room to add.
     * @return true if the room is added successfully, false if the room already exists.
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Checks if a room is available at a given time.
     * @param room The room to check.
     * @param time The time to check.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(Room room, Date time) {
        return room.checkAvailability(time);
    }

    /**
     * Adds a film to the cinema if it is not already present.
     * @param film The film to add.
     * @return true if the film is added successfully, false if the film already exists.
     */
    public boolean addFilm(Film film) {
        if (!screenings.stream().anyMatch(s -> s.getFilm().equals(film))) {
            screenings.add(new Screening(film));
            return true;
        }
        return false;
    }

    /**
     * Removes a film from the cinema and all its future screenings.
     * @param film The film to remove.
     * @param currentTime The current time.
     * @return true if the film is removed successfully, false otherwise.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        List<Screening> filmScreenings = screenings.stream()
                .filter(s -> s.getFilm().equals(film))
                .filter(s -> s.getTime().compareTo(currentTime) >= 0)
                .toList();

        if (!filmScreenings.isEmpty()) {
            filmScreenings.forEach(screening -> screenings.remove(screening));
            return true;
        }
        return false;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to be screened.
     * @param room The room where the screening will take place.
     * @param time The time of the screening.
     * @param currentTime The current time.
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Date time, Date currentTime) {
        if (currentTime.before(time) && !rooms.contains(room) && !screenings.stream().anyMatch(s -> s.getFilm().equals(film) && s.getTime().equals(time))) {
            Screening screening = new Screening(film, room, time);
            screenings.add(screening);
            room.addScreening(screening);
            return true;
        }
        return false;
    }

    /**
     * Cancels a future screening.
     * @param screening The screening to cancel.
     * @param currentTime The current time.
     * @return true if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (screening.getTime().compareTo(currentTime) > 0) {
            screenings.remove(screening);
            screening.getRoom().removeScreening(screening);
            return true;
        }
        return false;
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Checks if the room is available at a given time.
     * @param time The time to check.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        return screenings.stream().noneMatch(s -> s.getTime().equals(time));
    }

    /**
     * Adds a screening to this room.
     * @param screening The screening to add.
     */
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    /**
     * Removes a screening from this room.
     * @param screening The screening to remove.
     */
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }
}

/**
 * Represents a film in the cinema.
 */
class Film {
    private static int nextId = 0;
    private final int id;

    public Film() {
        this.id = nextId++;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return id == film.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
 */
class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Film film, Room room, Date time) {
        this.film = film;
        this.room = room;
        this.time = time;
    }

    public Date getTime() {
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
2025-06-29 13:36:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_133556_Qwen\Qwen2.5-Coder-7B-Instruct\R155_Cinemas_sample2\src\FJC.java:42: 错误: 无法将类 Screening中的构造器 Screening应用到给定类型;
            screenings.add(new Screening(film));
                           ^
  需要: Film,Room,Date
  找到:    Film
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
