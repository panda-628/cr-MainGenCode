/**
 * Represents a cinema with multiple rooms and films.
 */
class Cinema {
    private List<Room> rooms;
    private List<Film> films;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
    }

    /**
     * Adds a new room to the cinema. If the room already exists, does nothing.
     * 
     * @param room The room to add.
     * @return true if the room is added successfully, false otherwise.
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
     * 
     * @param roomName The name of the room to check.
     * @param time     The time to check availability (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(String roomName, String time) {
        Room room = rooms.stream().filter(r -> r.getName().equals(roomName)).findFirst().orElse(null);
        return room != null && room.isAvailable(time);
    }

    /**
     * Adds a new film to the cinema. If the film already exists, does nothing.
     * 
     * @param film The film to add.
     * @return true if the film is added successfully, false otherwise.
     */
    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    /**
     * Removes a film from the cinema and all its scheduled screenings after a given
     * time.
     * 
     * @param filmName    The name of the film to remove.
     * @param currentTime The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the film is removed successfully, false otherwise.
     */
    public boolean removeFilm(String filmName, String currentTime) {
        Film film = films.stream().filter(f -> f.getName().equals(filmName)).findFirst().orElse(null);
        if (film != null) {
            film.getScreenings().removeIf(screening -> screening.getTime().compareTo(currentTime) >= 0);
            films.remove(film);
            return true;
        }
        return false;
    }

    /**
     * Assigns a new screening to a film in a room at a given time.
     * 
     * @param filmName      The name of the film.
     * @param roomName      The name of the room.
     * @param screeningTime The time of the screening (format: yyyy-MM-dd HH:mm:ss).
     * @param currentTime   The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the screening is assigned successfully, false otherwise.
     */
    public boolean assignScreening(String filmName, String roomName, String screeningTime, String currentTime) {
        Film film = films.stream().filter(f -> f.getName().equals(filmName)).findFirst().orElse(null);
        Room room = rooms.stream().filter(r -> r.getName().equals(roomName)).findFirst().orElse(null);
        if (film != null && room != null && screeningTime.compareTo(currentTime) > 0
                && room.isAvailable(screeningTime)) {
            Screening screening = new Screening(filmName, roomName, screeningTime);
            film.addScreening(screening);
            room.addScreening(screening);
            return true;
        }
        return false;
    }

    /**
     * Cancels a future screening.
     * 
     * @param screeningTime The time of the screening to cancel (format: yyyy-MM-dd
     *                      HH:mm:ss).
     * @param currentTime   The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the screening is canceled successfully, false otherwise.
     */
    public boolean cancelScreening(String screeningTime, String currentTime) {
        Screening screening = getScreeningByTime(screeningTime);
        if (screening != null && screening.getTime().compareTo(currentTime) > 0) {
            screening.getRoom().getScreenings().remove(screening);
            screening.getFilm().getScreenings().remove(screening);
            return true;
        }
        return false;
    }

    private Screening getScreeningByTime(String screeningTime) {
        for (Film film : films) {
            for (Screening screening : film.getScreenings()) {
                if (screening.getTime().equals(screeningTime)) {
                    return screening;
                }
            }
        }
        return null;
    }
}

/**
 * Represents a room in the cinema.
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

    /**
     * Checks if the room is available at a given time.
     * 
     * @param time The time to check availability (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the room is available, false otherwise.
     */
    public boolean isAvailable(String time) {
        return screenings.stream().noneMatch(screening -> screening.getTime().equals(time));
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }
}

/**
 * Represents a film shown in the cinema.
 */
class Film {
    private String name;
    private List<Screening> screenings;

public Film() {
        this.screenings = new ArrayList<>();
    }
    public Film(String name) {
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
     * Checks if the film has any upcoming screenings.
     * 
     * @param currentTime The current time (format: yyyy-MM-dd HH:mm:ss).
     * @return true if the film has upcoming screenings, false otherwise.
     */
    public boolean hasUpcomingScreenings(String currentTime) {
        return screenings.stream().anyMatch(screening -> screening.getTime().compareTo(currentTime) > 0);
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }
}

/**
 * Represents a screening of a film in a room at a specific time.
 */
class Screening {
    private String filmName;
    private String roomName;
    private String time;

public Screening() {
    }
    public Screening(String filmName, String roomName, String time) {
        this.filmName = filmName;
        this.roomName = roomName;
        this.time = time;
    }

    public String getFilmName() {
        return filmName;
    }

    public void setFilmName(String filmName) {
        this.filmName = filmName;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Room getRoom() {
        return Cinema.getRoomByName(roomName);
    }

    public Film getFilm() {
        return Cinema.getFilmByName(filmName);
    }

    public static Room getRoomByName(String roomName) {
        for (Room room : Cinema.getInstance().getRooms()) {
            if (room.getName().equals(roomName)) {
                return room;
            }
        }
        return null;
    }

    public static Film getFilmByName(String filmName) {
        for (Film film : Cinema.getInstance().getFilms()) {
            if (film.getName().equals(filmName)) {
                return film;
            }
        }
        return null;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:16:45
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:5: 错误: 找不到符号
 * private List<Room> rooms;
 * ^
 * 符号: 类 List
 * 位置: 类 Cinema
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:6: 错误: 找不到符号
 * private List<Film> films;
 * ^
 * 符号: 类 List
 * 位置: 类 Cinema
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:165: 错误: 找不到符号
 * private List<Screening> screenings;
 * ^
 * 符号: 类 List
 * 位置: 类 Film
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:180: 错误: 找不到符号
 * public List<Screening> getScreenings() {
 * ^
 * 符号: 类 List
 * 位置: 类 Film
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:184: 错误: 找不到符号
 * public void setScreenings(List<Screening> screenings) {
 * ^
 * 符号: 类 List
 * 位置: 类 Film
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:119: 错误: 找不到符号
 * private List<Screening> screenings;
 * ^
 * 符号: 类 List
 * 位置: 类 Room
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:134: 错误: 找不到符号
 * public List<Screening> getScreenings() {
 * ^
 * 符号: 类 List
 * 位置: 类 Room
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:138: 错误: 找不到符号
 * public void setScreenings(List<Screening> screenings) {
 * ^
 * 符号: 类 List
 * 位置: 类 Room
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:9: 错误: 找不到符号
 * this.rooms = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 Cinema
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:10: 错误: 找不到符号
 * this.films = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 Cinema
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:123: 错误: 找不到符号
 * this.screenings = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 Room
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:169: 错误: 找不到符号
 * this.screenings = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 Film
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:245: 错误: 找不到符号
 * return Cinema.getRoomByName(roomName);
 * ^
 * 符号: 方法 getRoomByName(String)
 * 位置: 类 Cinema
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:249: 错误: 找不到符号
 * return Cinema.getFilmByName(filmName);
 * ^
 * 符号: 方法 getFilmByName(String)
 * 位置: 类 Cinema
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:253: 错误: 找不到符号
 * for (Room room : Cinema.getInstance().getRooms()) {
 * ^
 * 符号: 方法 getInstance()
 * 位置: 类 Cinema
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R155_Cinemas_sample6\src\FJC.java:262: 错误: 找不到符号
 * for (Film film : Cinema.getInstance().getFilms()) {
 * ^
 * 符号: 方法 getInstance()
 * 位置: 类 Cinema
 * 16 个错误
 * === END COMPILE LOG ===
 */
