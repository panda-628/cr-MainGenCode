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

    public void addScreening(Screening screening) {
        this.screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        this.screenings.remove(screening);
    }

    public boolean checkAvailability(Date time) {
        for (Screening s : screenings) {
            if (s.getTime().equals(time)) {
                return false;
            }
        }
        return true;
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
    private String name;

    public Film(String name) {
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
        Film film = (Film) obj;
        return Objects.equals(name, film.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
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
        return Objects.equals(time, screening.time) 
            && Objects.equals(film, screening.film) 
            && Objects.equals(room, screening.room);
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

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * @param room The room to add.
     * @return True if the room was added, false if it already exists.
     */
    public boolean addRoom(Room room) {
        for (Room r : rooms) {
            if (r.equals(room)) {
                return false;
            }
        }
        rooms.add(room);
        return true;
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * @param film The film to add.
     * @return True if the film was added, false if it already exists.
     */
    public boolean addFilm(Film film) {
        for (Film f : films) {
            if (f.equals(film)) {
                return false;
            }
        }
        films.add(film);
        return true;
    }

    /**
     * Removes a film and all its future screenings from the cinema.
     * @param film The film to remove.
     * @param currentTime The current time to determine which screenings to remove.
     * @return True if the film was removed successfully, false if it doesn't exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        if (!films.contains(film)) {
            return false;
        }
        films.remove(film);
        List<Screening> toRemove = new ArrayList<>();
        for (Screening s : screenings) {
            if (s.getFilm().equals(film) && s.getTime().after(currentTime)) {
                toRemove.add(s);
            }
        }
        for (Screening s : toRemove) {
            screenings.remove(s);
            s.getRoom().removeScreening(s);
        }
        return true;
    }

    /**
     * Assigns a screening to a film and room at a specific time.
     * @param film The film to assign.
     * @param room The room where the screening will take place.
     * @param screening The screening to assign.
     * @param currentTime The current time to check against.
     * @return True if the screening was assigned successfully, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!screening.getTime().after(currentTime)) {
            return false;
        }
        if (!screening.getFilm().equals(film)) {
            return false;
        }
        if (!screening.getRoom().equals(room)) {
            return false;
        }
        if (!films.contains(film)) {
            return false;
        }
        if (!rooms.contains(room)) {
            return false;
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false;
        }
        if (screenings.contains(screening)) {
            return false;
        }
        screenings.add(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancels a future screening.
     * @param screening The screening to cancel.
     * @param currentTime The current time to check against.
     * @return True if the screening was canceled, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening)) {
            return false;
        }
        if (!screening.getTime().after(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        screening.getRoom().removeScreening(screening);
        return true;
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
}
/*=== COMPILE LOG ===
2025-06-28 20:12:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:52: 错误: 找不到符号
        return Objects.equals(name, room.name);
               ^
  符号:   变量 Objects
  位置: 类 Room
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:57: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Room
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:130: 错误: 找不到符号
        return Objects.equals(time, screening.time) 
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:131: 错误: 找不到符号
            && Objects.equals(film, screening.film) 
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:132: 错误: 找不到符号
            && Objects.equals(room, screening.room);
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:137: 错误: 找不到符号
        return Objects.hash(time, film, room);
               ^
  符号:   变量 Objects
  位置: 类 Screening
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:81: 错误: 找不到符号
        return Objects.equals(name, film.name);
               ^
  符号:   变量 Objects
  位置: 类 Film
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_200502_DMXAPI-DeepSeek-R1-70b\R155_Cinemas_sample4\src\FJC.java:86: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Film
8 个错误
=== END COMPILE LOG ===*/
