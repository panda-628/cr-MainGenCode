import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a cinema with rooms, films, and screenings.
 */
 class Cinema {
    private Set<Room> rooms;
    private Set<Film> films;
    private List<Screening> screenings;
    private int nextScreeningId;

    public Cinema() {
        this.rooms = new HashSet<>();
        this.films = new HashSet<>();
        this.screenings = new ArrayList<>();
        this.nextScreeningId = 1;
    }

    /**
     * Adds a room to the cinema if it doesn't already exist.
     * @param room The room to add.
     * @return True if the room was added, false otherwise.
     */
    public boolean addRoom(Room room) {
        return rooms.add(room);
    }

    /**
     * Checks if a room is available at a specific time.
     * @param room The room to check.
     * @param timeStr The time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the room is available, false otherwise.
     */
    public boolean checkRoomAvailability(Room room, String timeStr) {
        if (!rooms.contains(room)) {
            return false;
        }
        try {
            Date time = parseDate(timeStr);
            for (Screening screening : room.getScreenings()) {
                if (screening.getTime().getTime() == time.getTime()) {
                    return false;
                }
            }
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    /**
     * Adds a film to the cinema if it doesn't already exist.
     * @param film The film to add.
     * @return True if the film was added, false otherwise.
     */
    public boolean addFilm(Film film) {
        return films.add(film);
    }

    /**
     * Removes a film and all its future screenings.
     * @param film The film to remove.
     * @param currentTimeStr The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the film was removed, false otherwise.
     */
    public boolean removeFilm(Film film, String currentTimeStr) {
        if (!films.contains(film)) {
            return false;
        }
        Date currentTime;
        try {
            currentTime = parseDate(currentTimeStr);
        } catch (ParseException e) {
            return false;
        }
        List<Screening> toRemove = new ArrayList<>();
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film) && screening.getTime().getTime() >= currentTime.getTime()) {
                toRemove.add(screening);
            }
        }
        for (Screening screening : toRemove) {
            screenings.remove(screening);
            screening.getFilm().getScreenings().remove(screening);
            screening.getRoom().getScreenings().remove(screening);
        }
        films.remove(film);
        return true;
    }

    /**
     * Assigns a screening to a film and room.
     * @param film The film to assign.
     * @param room The room to assign.
     * @param screeningTimeStr The screening time in "yyyy-MM-dd HH:mm:ss" format.
     * @param currentTimeStr The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the screening was assigned, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, String screeningTimeStr, String currentTimeStr) {
        Date currentTime;
        Date screeningTime;
        try {
            currentTime = parseDate(currentTimeStr);
            screeningTime = parseDate(screeningTimeStr);
        } catch (ParseException e) {
            return false;
        }
        if (currentTime.after(screeningTime)) {
            return false;
        }
        if (!films.contains(film)) {
            return false;
        }
        if (!rooms.contains(room)) {
            return false;
        }
        if (!checkRoomAvailability(room, screeningTimeStr)) {
            return false;
        }
        Screening screening = new Screening(nextScreeningId++, film, room, screeningTime);
        screenings.add(screening);
        film.getScreenings().add(screening);
        room.getScreenings().add(screening);
        return true;
    }

    /**
     * Cancels a future screening.
     * @param screeningTimeStr The screening time in "yyyy-MM-dd HH:mm:ss" format.
     * @param currentTimeStr The current time in "yyyy-MM-dd HH:mm:ss" format.
     * @return True if the screening was canceled, false otherwise.
     */
    public boolean cancelScreening(String screeningTimeStr, String currentTimeStr) {
        Date currentTime;
        Date screeningTime;
        try {
            currentTime = parseDate(currentTimeStr);
            screeningTime = parseDate(screeningTimeStr);
        } catch (ParseException e) {
            return false;
        }
        if (screeningTime.before(currentTime)) {
            return false;
        }
        boolean canceled = false;
        for (Screening screening : screenings) {
            if (screening.getTime().getTime() == screeningTime.getTime()) {
                screenings.remove(screening);
                screening.getFilm().getScreenings().remove(screening);
                screening.getRoom().getScreenings().remove(screening);
                canceled = true;
            }
        }
        return canceled;
    }

    private Date parseDate(String dateStr) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.parse(dateStr);
    }
}

/**
 * Represents a room in the cinema.
 */
class Room {
    private int id;
    private String name;
    private List<Screening> screenings;

public Room() {
        this.screenings = new ArrayList<>();
    }
    public Room(int id, String name) {
        this.id = id;
        this.name = name;
        this.screenings = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return id == room.id;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id);
    }
}

/**
 * Represents a film.
 */
class Film {
    private int id;
    private String title;
    private List<Screening> screenings;

public Film() {
        this.screenings = new ArrayList<>();
    }
    public Film(int id, String title) {
        this.id = id;
        this.title = title;
        this.screenings = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return id == film.id;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id);
    }
}

/**
 * Represents a screening.
 */
class Screening {
    private int id;
    private Film film;
    private Room room;
    private Date time;

public Screening() {
    }
    public Screening(int id, Film film, Room room, Date time) {
        this.id = id;
        this.film = film;
        this.room = room;
        this.time = time;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Screening screening = (Screening) o;
        return id == screening.id;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id);
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:59:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
