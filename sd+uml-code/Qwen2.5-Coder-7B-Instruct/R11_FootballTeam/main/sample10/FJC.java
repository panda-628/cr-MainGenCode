import java.util.*;
import java.util.stream.Collectors;

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    public FootballTeam() {
        this.firstEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
        this.players = new ArrayList<>();
        this.announcements = new ArrayList<>();
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return Total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        return (int) firstEleven.stream()
                               .flatMap(p -> p.getAnnouncements().stream())
                               .filter(a -> a.getType() == AnnouncementType.SCORE)
                               .count();
    }

    /**
     * Find the midfielder with the highest number.
     * @return The midfielder with the highest number or null if no midfielders found.
     */
    public Player findMidfielderWithHighestNumber() {
        return spareTeam.stream()
                        .filter(p -> p.getPosition() == Position.MIDFIELD)
                        .max(Comparator.comparingInt(Player::getNumber))
                        .orElse(null);
    }

    /**
     * Calculate the average age of spare team players.
     * @return Average age of spare team players as a double.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        return spareTeam.stream()
                        .mapToInt(Player::getAge)
                        .average()
                        .orElse(0.0);
    }

    /**
     * Calculate the number of goal-saving announcements made by all goalkeepers.
     * @return Total number of goal-saving announcements.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) spareTeam.stream()
                               .flatMap(p -> p.getAnnouncements().stream())
                               .filter(a -> a.getType() == AnnouncementType.SAVE)
                               .count();
    }

    /**
     * Calculate the total number of announcements made by all forwards.
     * @return Total number of announcements made by forwards.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) spareTeam.stream()
                               .flatMap(p -> p.getAnnouncements().stream())
                               .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
                               .count();
    }

    // Getters and Setters
    public List<Player> getFirstEleven() {
        return firstEleven;
    }

    public void setFirstEleven(List<Player> firstEleven) {
        this.firstEleven = firstEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    public void setSpareTeam(List<Player> spareTeam) {
        this.spareTeam = spareTeam;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public List<Announcement> getAnnouncements() {
        return announcements;
    }

    public void setAnnouncements(List<Announcement> announcements) {
        this.announcements = announcements;
    }
}

enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private List<Announcement> announcements;

    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.announcements = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public List<Announcement> getAnnouncements() {
        return announcements;
    }

    public void setAnnouncements(List<Announcement> announcements) {
        this.announcements = announcements;
    }
}

enum AnnouncementType {
    SCORE,
    SAVE
}

class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    public Announcement(Date time, AnnouncementType type, Player player) {
        this.time = time;
        this.type = type;
        this.player = player;
    }

    // Getters and Setters
    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public AnnouncementType getType() {
        return type;
    }

    public void setType(AnnouncementType type) {
        this.type = type;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:35:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
