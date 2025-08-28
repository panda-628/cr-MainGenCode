package cinema management;

import java.util.ArrayList;
import java.util.List;

 class Cinema {
    private final Room[] rooms;
    private final Film[] films;
    private String currentDateTime;
    
    public Cinema() {
        this.rooms = new Room[0];
        this_films = new Film[0];
        this.currentDateTime = System.currentTimeMillis();
    }

    public void addRoom(Room room) {
        if (isRoomAvailable(room)) {
            addAvailableRoom(room);
            return true;
        } else {
            return false;
        }
    }

    public boolean checkRoomAvailability(Room room, String dateAndTime) {
        return isRoomAvailableAtGivenTime(room, dateAndTime);
    }

    public void addFilm(Film film) {
        if (isFilmAvailable(film)) {
            addAvailableFilm(film);
            return true;
        } else {
            return false;
        }
    }

    public boolean removeFilm(Film film, String currentDateAndTime) {
        return removeFilmAndItsFutureScreenings(film, currentDateAndTime);
    }

    public boolean assignScreening(Film film, Room room, String currentScreeningTime, String screeningTime) {
        return assignAndSaveScreening(film, room, currentScreeningTime, screeningTime);
    }

    public boolean cancelScreening(ScreenScreening screening) {
        return isScreeningValid(screening) && removeInvalidScreening(screening);
    }

    // Getters and Setters
    public Room[] getRooms() { return rooms; }
    public void setRooms(Room[] rooms) { this.rooms = rooms; }
    public Film[] get Films() { return films; }
    public void set Films(Film[] films) { this_films = films; }
    public String getCurrentDateTime() { return currentDateTime; }
    public void setCurrentDateTime(String datetime) { this.currentDateTime = datetime; }

    // Private helper methods
    private boolean isRoomAvailable(Room room) {
        for (Room r : rooms) {
            if (r.isAvailable()) {
                return true;
            }
        }
        return false;
    }

    private boolean isRoomAvailableAtGivenTime(Room room, String dateAndTime) {
        try {
            Date parsedTime = parseDateTime(dateAndTime);
            return isRoomAvailableAtTime(room, parsedTime);
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isScreeningValid(ScreenScreening screening) {
        try {
            Date parsedCurrentScreeningTime = parseDateTime(screening.getCurrentScreeningTime());
            Date parsedScreeningTime = parseDateTime(screening.getScreeningTime());
            return parsedScreeningTime > parsedCurrentScreeningTime;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isFilmAvailable(Film film) {
        for (Film f : films) {
            if (f.getName().equalsIgnoreCase(film.getName())) {
                return false;
            }
        }
        return true;
    }

    private boolean removeFilmAndItsFutureScreenings(Film film, String currentDateAndTime) {
        removeFilm(film, currentDateAndTime);
        for (Room room : film.getShowrooms()) {
            for (Screening screening : room.getScreenings()) {
                if (screening.getScreeningTime().equalsIgnoreCase(film.getFilmName())) {
                    if (isScreeningValid(screening)) {
                        removeScreening(screening);
                    }
                }
            }
        }
        return true;
    }

    private boolean assignAndSaveScreening(Film film, Room room, String currentScreeningTime, String screeningTime) {
        try {
            Date parsedCurrentScreeningTime = parseDateTime(currentScreeningTime);
            Date parsedScreeningTime = parseDateTime(screeningTime);
            if (parsedScreeningTime < parsedCurrentScreeningTime) {
                throw new Exception("Invalid screening time");
            }
            addScreening(film, room, parsedScreeningTime);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isScreeningValid(ScreenScreening screening) {
        try {
            Date parsedScreeningTime = parseDateTime(screening.getScreeningTime());
            Date parsedCurrentTime = parseDateTime(screening.getCurrentScreeningTime());
            return parsedScreeningTime > parsedCurrentTime;
        } catch (Exception e) {
            return false;
        }
    }

    private void addScreening(Film film, Room room, Date screeningTime) {
        if (room.isAvailableAtTime(screeningTime)) {
            room.addScreening(film, screeningTime);
            addFilmShowings(film, screeningTime);
            return true;
        } else {
            throw new Exception("Room not available at the given time");
        }
    }

    private void removeInvalidScreening(ScreenScreening screening) {
        if (screening.isAssigned()) {
            Room room = screening.getRoom();
            if (room != null) {
                room.removeScreening(screening);
            }
            Film film = screening.getFilm();
            if (film != null) {
                film.removeScreening(screening);
            }
            removeScreeningFromLists(screening);
        } else {
            removeScreeningFromLists(screening);
        }
    }

    private void removeScreeningFromLists(ScreenScreening screening) {
        if (screenings == null || index >= screenings.length) {
            return;
        }
        if (screenings[index].isAssigned() && screenings[index].getRoom() != null) {
            removeFromRooms(screenings[index].getRoom());
        }
        if (screenings == null || index >= screenings.length) {
            return;
        }
        if (screenings[index].isAssigned() && screenings[index].getFilm() != null) {
            removeFrom Films(screenings[index].getFilm());
        }
        index++;
    }

    private void addAvailableRoom(Room room) {
        if (!isRoomAvailable(room)) {
            rooms = addRoomToList(room);
            return true;
        } else {
            return false;
        }
    }

    private boolean addRoomToList(Room room) {
        rooms = new ArrayList<>();
        rooms.add(room);
        return true;
    }

    private void addAvailableFilm(Film film) {
        if (!isFilmAvailable(film)) {
            films = addFilmToList(film);
            return true;
        } else {
            return false;
        }
    }

    private boolean addFilmToList(Film film) {
        films = new ArrayList<>();
        films.add(film);
        return true;
    }

    private void removeFilmFromList(Film film) {
        if (films == null || index >= films.length) {
            return;
        }
        if (films[index].getName().equalsIgnoreCase(film.getName())) {
            films = removeFrom Films(films[index]);
        }
        index++;
    }

    private void removeFrom Films(Film film) {
        if (films == null || index >= films.length) {
            return;
        }
        if (films[index].getName().equalsIgnoreCase(film.getName())) {
            films = new ArrayList<>(films);
            films.remove(index);
        }
        return true;
    }

    private void addScreeningToList(ScreenScreening screening) {
        if (screenings == null || index >= screenings.length) {
            return;
        }
        if (screenings[index].getRoom() != null) {
            addScreeningToRooms(screenings[index].getRoom(), screening);
        }
        if (screenings == null || index >= screenings.length) {
            return;
        }
        if (screenings[index].getFilm() != null) {
            addScreeningTo Films(screenings[index].getFilm(), screening);
        }
        index++;
    }

    private void addScreeningToRooms(Room room, ScreenScreening screening) {
        room.setScreenings(screenings == null ? new ArrayList<ScreenScreening>() : Arrays.asList(screenings));
        screenings = addScreeningToList(room, screening);
    }

    private boolean addScreeningToList(Room room, ScreenScreening screening) {
        room.setScreenings(screenings == null ? new ArrayList<ScreenScreening>() : Arrays.asList(screenings));
        screenings = new ArrayList<>();
        screenings.add(screening);
        return true;
    }

    private void addScreeningTo Films(Film film, ScreenScreening screening) {
        film.setScreenings(screenings == null ? new ArrayList<ScreenScreening>() : Arrays.asList(screenings));
        screenings = addScreeningToList(film, screening);
    }

    private boolean addScreeningToList(Film film, ScreenScreening screening) {
        film.setScreenings(screenings == null ? new ArrayList<ScreenScreening>() : Arrays.asList(screenings));
        screenings = new ArrayList<>();
        screenings.add(screening);
        return true;
    }

    private void removeScreeningFromList(ScreenScreening screening) {
        if (screenings == null || index >= screenings.length) {
            return;
        }
        if (screenings[index].isAssigned() && screenings[index].getRoom() != null) {
            removeFromRooms(screenings[index].getRoom());
        }
        if (screenings == null || index >= screenings.length) {
            return;
        }
        if (screenings[index].isAssigned() && screenings[index].getFilm() != null) {
            removeFrom Films(screenings[index].getFilm());
        }
        index++;
    }

    private void removeFromRooms(Room room) {
        room.setScreenings(screenings == null ? new ArrayList<ScreenScreening>() : Arrays.asList(screenings));
        screenings = removeScreeningsFromList(room);
    }

    private boolean removeScreeningsFromList(Room room) {
        if (screenings == null || index >= screenings.length) {
            return;
        }
        if (screenings[index].getRoom() != null && screenings[index].getRoom().getName().equalsIgnoreCase(room.getName())) {
            room.setScreenings(screenings == null ? new ArrayList<ScreenScreening>() : Arrays.asList(screenings));
            screenings = new ArrayList<>();
            screenings.add(screenings[index]);
            index++;
        }
        return true;
    }

    private void removeScreeningsFromList(Film film) {
        if (screenings == null || index >= screenings.length) {
            return;
        }
        if (screenings[index].getFilm() != null && screenings[index].getFilm().getName().equalsIgnoreCase(film.getName())) {
            film.setScreenings(screenings == null ? new ArrayList<ScreenScreening>() : Arrays.asList(screenings));
            screenings = new ArrayList<>();
            screenings.add(screenings[index]);
            index++;
        }
        return true;
    }

    private void removeScreeningFromLists(ScreenScreening screening) {
        if (screenings == null || index >= screenings.length) {
            return;
        }
        if (screenings[index].isAssigned() && screenings[index].getRoom() != null) {
            removeFromRooms(screenings[index].getRoom());
        }
        if (screenings == null || index >= screenings.length) {
            return;
        }
        if (screenings[index].isAssigned() && screenings[index].getFilm() != null) {
            removeFrom Films(screenings[index].getFilm());
        }
        index++;
    }

    private void parseDateTime(String dateAndTime) {
        try {
            String[] parts = dateAndTime.split(" ");
            String datePart = parts[0];
            String timePart = parts[1];
            String[] timeComponents = timePart.split(":");
            int hours = Integer.parseInt(timeComponents[0]);
            int minutes = Integer.parseInt(timeComponents[1]);
            int seconds = Integer.parseInt(timeComponents[2]);
            return java.util.Date.newInstance(datePart, hours, minutes, seconds);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid time format: " + dateAndTime, e);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:46:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:1: 错误: 需要';'
package cinema management;
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:54: 错误: 需要';'
    public Film[] get Films() { return films; }
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:54: 错误: 方法声明无效; 需要返回类型
    public Film[] get Films() { return films; }
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:55: 错误: 需要'('
    public void set Films(Film[] films) { this_films = films; }
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:172: 错误: 需要';'
            removeFrom Films(screenings[index].getFilm());
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:172: 错误: 需要';'
            removeFrom Films(screenings[index].getFilm());
                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:212: 错误: 需要';'
            films = removeFrom Films(films[index]);
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:217: 错误: 需要'('
    private void removeFrom Films(Film film) {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:239: 错误: 需要';'
            addScreeningTo Films(screenings[index].getFilm(), screening);
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:239: 错误: 需要';'
            addScreeningTo Films(screenings[index].getFilm(), screening);
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:239: 错误: 不是语句
            addScreeningTo Films(screenings[index].getFilm(), screening);
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:239: 错误: 需要';'
            addScreeningTo Films(screenings[index].getFilm(), screening);
                                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:256: 错误: 需要'('
    private void addScreeningTo Films(Film film, ScreenScreening screening) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:279: 错误: 需要';'
            removeFrom Films(screenings[index].getFilm());
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:279: 错误: 需要';'
            removeFrom Films(screenings[index].getFilm());
                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:326: 错误: 需要';'
            removeFrom Films(screenings[index].getFilm());
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample9\src\FJC.java:326: 错误: 需要';'
            removeFrom Films(screenings[index].getFilm());
                                                        ^
17 个错误
=== END COMPILE LOG ===*/
