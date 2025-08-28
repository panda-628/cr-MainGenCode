import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a football team with first eleven, spare team, and players.
 */
 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    /**
     * Constructor to initialize the football team.
     */
    public FootballTeam() {
        this.firstEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
        this.players = new ArrayList<>();
        this.announcements = new ArrayList<>();
    }

    /**
     * Adds a player to the first eleven.
     * @param player The player to add.
     */
    public void addToFirstEleven(Player player) {
        firstEleven.add(player);
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to add.
     */
    public void addToSpareTeam(Player player) {
        spareTeam.add(player);
    }

    /**
     * Adds an announcement to the team.
     * @param announcement The announcement to add.
     */
    public void addAnnouncement(Announcement announcement) {
        announcements.add(announcement);
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        return (int) firstEleven.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .flatMap(player -> announcements.stream()
                        .filter(announcement -> announcement.getType() == AnnouncementType.SCORE && announcement.getPlayer().equals(player)))
                .count();
    }

    /**
     * Finds the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if none.
     */
    public Player findMidfielderWithHighestNumber() {
        return players.stream()
                .filter(player -> player.getPosition() == Position.MIDFIELD)
                .max(Comparator.comparingInt(Player::getNumber))
                .orElse(null);
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players.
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
     * Calculates the number of goal-saving announcements made by goalkeepers.
     * @return The number of goal-saving announcements.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) announcements.stream()
                .filter(announcement -> announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER)
                .count();
    }

    /**
     * Calculates the total number of announcements made by forwards.
     * @return The total number of announcements.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) firstEleven.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .flatMap(player -> announcements.stream())
                .count();
    }

    // Getters and Setters for fields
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

/**
 * Represents a player with name, age, number, and position.
 */
class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

    /**
     * Constructor to initialize a player.
     * @param name The player's name.
     * @param age The player's age.
     * @param number The player's number.
     * @param position The player's position.
     */
    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    // Getters and Setters for fields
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
}

/**
 * Represents an announcement with time, type, and player.
 */
class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    /**
     * Constructor to initialize an announcement.
     * @param time The time of the announcement.
     * @param type The type of the announcement.
     * @param player The player associated with the announcement.
     */
    public Announcement(Date time, AnnouncementType type, Player player) {
        this.time = time;
        this.type = type;
        this.player = player;
    }

    // Getters and Setters for fields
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
 * Enum representing the different positions a player can have.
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
2025-06-28 21:35:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
