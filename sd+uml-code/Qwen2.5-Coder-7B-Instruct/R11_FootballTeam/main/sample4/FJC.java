import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a football team with players and announcements.
 */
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
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        return (int) firstEleven.stream()
                .flatMap(player -> player.getAnnouncements().stream())
                .filter(announcement -> announcement.getType() == AnnouncementType.SCORE)
                .count();
    }

    /**
     * Finds the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders are found.
     */
    public Player findMidfielderWithHighestNumber() {
        return players.stream()
                .filter(player -> player.getPosition() == Position.MIDFIELD)
                .max(Comparator.comparingInt(Player::getNumber))
                .orElse(null);
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players, or 0.0 if the spare team is empty.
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
     * Calculates the total number of goal-saving announcements by goalkeepers.
     * @return The total number of goal-saving announcements.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) players.stream()
                .filter(player -> player.getPosition() == Position.GOALKEEPER)
                .flatMap(player -> player.getAnnouncements().stream())
                .filter(announcement -> announcement.getType() == AnnouncementType.SAVE)
                .count();
    }

    /**
     * Calculates the total number of announcements made by forward players.
     * @return The total number of announcements made by forward players.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) players.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .flatMap(player -> player.getAnnouncements().stream())
                .count();
    }
}

/**
 * Represents a player with name, age, number, and position.
 */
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
}

/**
 * Represents an announcement with a time, type, and player.
 */
 class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    public Announcement(Date time, AnnouncementType type, Player player) {
        this.time = time;
        this.type = type;
        this.player = player;
    }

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

/**
 * Enum representing the position of a player.
 */
enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

/**
 * Enum representing the type of announcement.
 */
enum AnnouncementType {
    SCORE,
    SAVE
}
/*=== COMPILE LOG ===
2025-06-28 21:43:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
