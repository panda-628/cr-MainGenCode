import java.util.*;

 class Cinema {
public Cinema() {
    }
    private static final Comparator<Date> dateComparator = new Comparator<Date>() {
        @Override
        public int compare(Date a, Date b) {
            return a.compareTo(b);
        }
    };

    private static final Date today = new Date(System.currentTimeMillis());

    private Set<Room> rooms = new HashSet<>();
    private Set<Film> films = new HashSet<>();
    private Map<Room, SortedList(Screening)> roomScreenings = new HashMap<>();

    public boolean addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
            return true;
        }
        return false;
    }

    public boolean addFilm(Film film) {
        if (!films.contains(film)) {
            films.add(film);
            return true;
        }
        return false;
    }

    public boolean checkRoomAvailability(Room room, Date currentTime) {
        if (!roomScreenings.containsKey(room)) {
            return false;
        }
        SortedList(Screening> screenings = roomScreenings.get(room);
        int index = ceilingIndex(screenings, currentTime);
        return index == screenings.size();
    }

    public boolean addScreening(Room room, Film film, Date screeningTime) {
        if (roomScreenings.containsKey(room)) {
            return false;
        }
        if (!films.contains(film)) {
            return false;
        }
        Screening newScreening = new Screening(room, film, screeningTime);
        SortedList(Screening> existing = roomScreenings.get(room);
        if (existing == null) {
            existing = new SortedList<>();
            roomScreenings.put(room, existing);
        }
        existing.add(newScreening);
        return true;
    }

    public boolean checkRoomAvailability(Room room, Date currentTime) {
        if (!roomScreenings.containsKey(room)) {
            return false;
        }
        SortedList(Screening> screenings = roomScreenings.get(room);
        int index = ceilingIndex(screenings, currentTime);
        return index == screenings.size();
    }

    public boolean removeRoom(Room room) {
        rooms.remove(room);
        return true;
    }

    public boolean removeFilm(Film film) {
        films.remove(film);
        return true;
    }

    public boolean checkFilmAvailability(Film film) {
        return films.contains(film);
    }

    public boolean removeScreening(Screening screening) {
        if (!roomScreenings.containsKey(screening.room)) {
            return false;
        }
        SortedList(Screening> existing = roomScreenings.get(screening.room);
        if (existing.contains(screening)) {
            existing.remove(screening);
            if (existing.isEmpty()) {
                roomScreenings.remove(screening.room);
            }
            return true;
        }
        return false;
    }

    public boolean assignScreening(Date currentTime, Date screeningTime, Room room, Film film) {
        if (!roomScreenings.containsKey(room)) {
            return false;
        }
        if (!checkRoomAvailability(room, currentTime)) {
            return false;
        }
        if (!currentTime.compareTo(screeningTime) < 0) {
            return false;
        }
        return true;
    }

    public boolean cancelScreening(Screening screening) {
        if (!roomScreenings.containsKey(screening.room)) {
            return false;
        }
        if (roomScreenings.get(screening.room).contains(screening)) {
            roomScreenings.get(screening.room).remove(screening);
            if (roomScreenings.get(screening.room).isEmpty()) {
                roomScreenings.remove(screening.room);
            }
            return true;
        }
        return false;
    }

    private static int ceilingIndex(SortedList(Screening> list, Date target) {
        int low = 0;
        int high = list.size();
        while (low < high) {
            int mid = (low + high) / 2;
            if (list.get(mid).getTime().compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:48:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample6\src\FJC.java:15: 错误: 需要>或','
    private Map<Room, SortedList(Screening)> roomScreenings = new HashMap<>();
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample6\src\FJC.java:15: 错误: 需要<标识符>
    private Map<Room, SortedList(Screening)> roomScreenings = new HashMap<>();
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample6\src\FJC.java:15: 错误: 需要';'
    private Map<Room, SortedList(Screening)> roomScreenings = new HashMap<>();
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample6\src\FJC.java:15: 错误: 需要<标识符>
    private Map<Room, SortedList(Screening)> roomScreenings = new HashMap<>();
                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample6\src\FJC.java:15: 错误: 非法的类型开始
    private Map<Room, SortedList(Screening)> roomScreenings = new HashMap<>();
                                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample6\src\FJC.java:37: 错误: 需要')'或','
        SortedList(Screening> screenings = roomScreenings.get(room);
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample6\src\FJC.java:50: 错误: 需要')'或','
        SortedList(Screening> existing = roomScreenings.get(room);
                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample6\src\FJC.java:63: 错误: 需要')'或','
        SortedList(Screening> screenings = roomScreenings.get(room);
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample6\src\FJC.java:86: 错误: 需要')'或','
        SortedList(Screening> existing = roomScreenings.get(screening.room);
                                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R155_Cinemas_sample6\src\FJC.java:124: 错误: 需要<标识符>
    private static int ceilingIndex(SortedList(Screening> list, Date target) {
                                              ^
10 个错误
=== END COMPILE LOG ===*/
