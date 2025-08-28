import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

 class Cinema {
    private List<Room> rooms = new ArrayList<>();
    private List<Film> films = new ArrayList<>();
    private static final String TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

public Cinema() {
    }
    public Room[] getRooms() {
        return this.rooms.toArray(new Room[0]);
    }

    public Film[] get Films() {
        return this_films.toArray(new Film[0]);
    }

    /**
     * Adds a room to the cinema.
     * @param roomId The identifier of the room.
     * @return true if the room was added, false otherwise.
     */
    public boolean addRoom(String roomId) {
        Room room = new Room();
        room.setId(roomId);
        this.rooms.add(room);
        return true;
    }

    /**
     * Checks if a room is available at a specific time.
     * @param roomId The room identifier.
     * @param time The time to check.
     * @return true if available, false otherwise.
     */
    public boolean checkRoomAvailability(String roomId, Date time) {
        Room room = findRoomById(roomId);
        if (room == null) {
            return false;
        }
        return room.isAvailableAtTime(time);
    }

    /**
     * Adds a film to the cinema.
     * @param filmId The identifier of the film.
     * @return true if the film was added, false otherwise.
     */
    public boolean addFilm(String filmId) {
        Film film = new Film();
        film.setId(filmId);
        this_films.add(film);
        return true;
    }

    /**
     * Removes a film from the cinema.
     * @param filmId The identifier of the film.
     * @return true if the film was removed, false otherwise.
     */
    public boolean removeFilm(String filmId) {
        Film film = findFilmById(filmId);
        if (film == null) {
            return false;
        }
        List<Screening> screenings = film.getScreenings();
        for (Screening screening : screenings) {
            screenings.remove(screening);
        }
        this_films.remove(film);
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param filmId The identifier of the film.
     * @param roomId The identifier of the room.
     * @param screeningTime The time of the screening.
     * @return true if assigned successfully, false otherwise.
     */
    public boolean assignScreening(String filmId, String roomId, Date screeningTime) {
        Film film = findFilmById(filmId);
        if (film == null) {
            return false;
        }
        Room room = findRoomById(roomId);
        if (room == null) {
            return false;
        }
        if (!room.isAvailableAtTime(screeningTime)) {
            return false;
        }
        if (screeningTime >= film.getLatestScreening().getTime()) {
            return false;
        }
        Film screening = new Screening(film, room, screeningTime);
        film.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening.
     * @param filmId The identifier of the film.
     * @param roomId The identifier of the room.
     * @param currentTime The current time.
     * @return true if canceled successfully, false otherwise.
     */
    public boolean cancelScreening(String filmId, String roomId, Date currentTime) {
        Film film = findFilmById(filmId);
        if (film == null) {
            return false;
        }
        Room room = findRoomById(roomId);
        if (room == null) {
            return false;
        }
        Screening screening = film.getScreenings().stream()
                .filter(s -> s.getRoom().getId() == room.getId() && s.getTime() > currentTime)
                .findFirst();
        if (screening == null) {
            return false;
        }
        screening.remove();
        return true;
    }

    private Room findRoomById(String roomId) {
        for (Room room : this.rooms) {
            if (room.getId().equals(roomId)) {
                return room;
            }
        }
        return null;
    }

    private Film findFilmById(String filmId) {
        for (Film film : this_films) {
            if (film.getId().equals(filmId)) {
                return film;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Cinema with " + rooms.size() + " rooms and " + films.size() + " films";
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:46:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample2\src\FJC.java:16: 错误: 需要';'
    public Film[] get Films() {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample2\src\FJC.java:16: 错误: 方法声明无效; 需要返回类型
    public Film[] get Films() {
                      ^
2 个错误
=== END COMPILE LOG ===*/
