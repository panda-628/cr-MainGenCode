import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Room {
    private String name;
    private List<Screening> screenings;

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

    /**
     * Checks if the room is available at the given time.
     *
     * @param time The time to check availability
     * @return true if the room is available, false otherwise
     */
    public boolean checkAvailability(Date time) {
        String timeStr = formatDate(time);
        for (Screening screening : screenings) {
            String screeningTimeStr = formatDate(screening.getTime());
            if (screeningTimeStr.equals(timeStr)) {
                return false;
            }
        }
        return true;
    }

    private String formatDate(Date date) {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(date);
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

class Cinema {
    private List<Room> rooms;
    private List<Film> films;
    private List<Screening> screenings;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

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

    /**
     * Adds a room to the cinema if it doesn't already exist.
     *
     * @param room The room to add
     * @return true if the room was added, false otherwise
     */
    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     *
     * @param film The film to add
     * @return true if the film was added, false otherwise
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film and all its future screenings.
     *
     * @param film      The film to remove
     * @param currentTime The current time
     * @return true if the film was removed, false otherwise
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        List<Screening> toRemove = new ArrayList<>();
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film) && !screening.getTime().before(currentTime)) {
                toRemove.add(screening);
            }
        }
        for (Screening screening : toRemove) {
            screenings.remove(screening);
            screening.getRoom().getScreenings().remove(screening);
        }
        return true;
    }

    /**
     * Assigns a screening to a film and room if conditions are met.
     *
     * @param film      The film to assign
     * @param room      The room to assign
     * @param time      The screening time
     * @param currentTime The current time
     * @return true if the screening was assigned, false otherwise
     */
    public boolean assignScreening(Film film, Room room, Date time, Date currentTime) {
        if (time.before(currentTime)) {
            return false;
        }
        if (!films.contains(film)) {
            return false;
        }
        if (!rooms.contains(room)) {
            return false;
        }
        if (!room.checkAvailability(time)) {
            return false;
        }
        Screening screening = new Screening(time, film, room);
        screenings.add(screening);
        room.getScreenings().add(screening);
        return true;
    }

    /**
     * Cancels a future screening if it exists and is in the future.
     *
     * @param screening The screening to cancel
     * @param currentTime The current time
     * @return true if the screening was canceled, false otherwise
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) {
            return false;
        }
        if (screening.getTime().before(currentTime) || screening.getTime().equals(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        screening.getRoom().getScreenings().remove(screening);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-28 20:10:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample8\src\FJC.java:57: 错误: 找不到符号
        return Objects.equals(name, room.name);
               ^
  符号:   变量 Objects
  位置: 类 Room
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample8\src\FJC.java:62: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Room
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample8\src\FJC.java:135: 错误: 找不到符号
        return Objects.equals(time, screening.time) &&
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample8\src\FJC.java:136: 错误: 找不到符号
               Objects.equals(film, screening.film) &&
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample8\src\FJC.java:137: 错误: 找不到符号
               Objects.equals(room, screening.room);
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample8\src\FJC.java:142: 错误: 找不到符号
        return Objects.hash(time, film, room);
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample8\src\FJC.java:86: 错误: 找不到符号
        return Objects.equals(title, film.title);
               ^
  符号:   变量 Objects
  位置: 类 Film
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample8\src\FJC.java:91: 错误: 找不到符号
        return Objects.hash(title);
               ^
  符号:   变量 Objects
  位置: 类 Film
8 个错误
=== END COMPILE LOG ===*/
