import java.util.*;

 class Cinemas {
    private List<Room> rooms = new ArrayList<>();
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Add a room to the cinema.
     * @param room The room to be added.
     * @return true if the room is successfully added, false if it already exists.
     */
    public boolean addRoom(Room room) {
        if (rooms.contains(room)) {
            return false;
        }
        rooms.add(room);
        return true;
    }

    /**
     * Add a film to the cinema.
     * @param film The film to be added.
     * @return true if the film is successfully added, false if it already exists.
     */
    public boolean addFilm(Film film) {
        for (Screening screening : screenings) {
            if (screening.getFilm().equals(film)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Remove a film from the cinema and cancel all future screenings.
     * @param film The film to be removed.
     * @param currentTime The current time.
     * @return true if the film is successfully removed, false if it does not exist.
     */
    public boolean removeFilm(Film film, Date currentTime) {
        boolean filmExists = false;
        Iterator<Screening> iterator = screenings.iterator();
        while (iterator.hasNext()) {
            Screening screening = iterator.next();
            if (screening.getFilm().equals(film)) {
                filmExists = true;
                if (screening.getTime().after(currentTime)) {
                    iterator.remove(); // Remove future screenings
                }
            }
        }
        return filmExists;
    }

    /**
     * Assign a screening to a film and room.
     * @param film The film to be screened.
     * @param room The room where the screening will take place.
     * @param screening The screening details.
     * @param currentTime The current time.
     * @return true if the screening is successfully assigned, false otherwise.
     */
    public boolean assignScreening(Film film, Room room, Screening screening, Date currentTime) {
        if (!rooms.contains(room) || !screening.getTime().after(currentTime)) {
            return false;
        }
        if (!room.checkAvailability(screening.getTime())) {
            return false;
        }
        screening.setFilm(film);
        screening.setRoom(room);
        screenings.add(screening);
        room.addScreening(screening);
        return true;
    }

    /**
     * Cancel a future screening.
     * @param screening The screening to be canceled.
     * @param currentTime The current time.
     * @return true if the screening is successfully canceled, false otherwise.
     */
    public boolean cancelScreening(Screening screening, Date currentTime) {
        if (!screenings.contains(screening) || !screening.getTime().after(currentTime)) {
            return false;
        }
        screenings.remove(screening);
        screening.getRoom().removeScreening(screening);
        return true;
    }

    // Getters and setters
    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}

class Room {
    private List<Screening> screenings = new ArrayList<>();

    /**
     * Check if the room is available at a specific time.
     * @param time The time to check availability.
     * @return true if the room is available, false otherwise.
     */
    public boolean checkAvailability(Date time) {
        for (Screening screening : screenings) {
            if (screening.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    // Helper method to add a screening to the room
    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    // Helper method to remove a screening from the room
    public void removeScreening(Screening screening) {
        screenings.remove(screening);
    }

    // Getters and setters
    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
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

class Screening {
    private Date time;
    private Film film;
    private Room room;

    public Screening(Date time) {
        this.time = time;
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Screening screening = (Screening) o;
        return Objects.equals(time, screening.time) &&
               Objects.equals(film, screening.film) &&
               Objects.equals(room, screening.room);
    }

    @Override
    public int hashCode() {
        return Objects.hash(time, film, room);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:38:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
