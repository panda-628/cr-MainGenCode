import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

 class Cinema {
    private List<Room> rooms;
    private List<Film> films;
    private List<Screening> screenings;

    public Cinema() {
        this.rooms = new ArrayList<>();
        this.films = new ArrayList<>();
        this.screenings = new ArrayList<>();
    }

    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    public boolean checkRoomAvailability(String roomName, String timeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime time = LocalDateTime.parse(timeStr, formatter);
            Room room = findRoomByName(roomName);
            if (room == null) {
                return false;
            }
            return room.getScreenings().stream()
                    .noneMatch(s -> s.getTime().equals(time));
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    public boolean removeFilm(String filmTitle, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);
            Film film = findFilmByTitle(filmTitle);
            if (film == null) {
                return false;
            }
            List<Screening> toRemove = new ArrayList<>();
            for (Screening screening : screenings) {
                if (screening.getFilm().equals(film) && (screening.getTime().isAfter(currentTime) || screening.getTime().equals(currentTime))) {
                    toRemove.add(screening);
                }
            }
            toRemove.forEach(screening -> {
                film.getScreenings().remove(screening);
                screening.getRoom().getScreenings().remove(screening);
                screenings.remove(screening);
            });
            films.remove(film);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public boolean assignScreening(String filmTitle, String roomName, String screeningTimeStr, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime screeningTime = LocalDateTime.parse(screeningTimeStr, formatter);
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);
            if (!currentTime.isBefore(screeningTime)) {
                return false;
            }
            Film film = findFilmByTitle(filmTitle);
            Room room = findRoomByName(roomName);
            if (film == null || room == null) {
                return false;
            }
            if (!checkRoomAvailability(roomName, screeningTimeStr)) {
                return false;
            }
            Screening screening = new Screening(film, room, screeningTime);
            film.getScreenings().add(screening);
            room.getScreenings().add(screening);
            screenings.add(screening);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public boolean cancelScreening(String filmTitle, String roomName, String screeningTimeStr, String currentTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime screeningTime = LocalDateTime.parse(screeningTimeStr, formatter);
            LocalDateTime currentTime = LocalDateTime.parse(currentTimeStr, formatter);
            Screening target = screenings.stream()
                    .filter(s -> s.getFilm().getTitle().equals(filmTitle)
                            && s.getRoom().getName().equals(roomName)
                            && s.getTime().equals(screeningTime))
                    .findFirst()
                    .orElse(null);
            if (target == null || !target.getTime().isAfter(currentTime)) {
                return false;
            }
            target.getFilm().getScreenings().remove(target);
            target.getRoom().getScreenings().remove(target);
            screenings.remove(target);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private Room findRoomByName(String name) {
        return rooms.stream()
                .filter(room -> room.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    private Film findFilmByTitle(String title) {
        return films.stream()
                .filter(film -> film.getTitle().equals(title))
                .findFirst()
                .orElse(null);
    }
}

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
    private Film film;
    private Room room;
    private LocalDateTime time;

public Screening() {
    }
    public Screening(Film film, Room room, LocalDateTime time) {
        this.film = film;
        this.room = room;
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

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:59:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
