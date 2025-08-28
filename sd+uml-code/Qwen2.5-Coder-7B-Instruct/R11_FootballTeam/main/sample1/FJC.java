import java.util.*;
import java.util.stream.Collectors;

enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

enum AnnouncementType {
    SCORE, SAVE
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

    /**
     * Constructor for Player.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The number of the player.
     * @param position The position of the player.
     */
    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    /**
     * Getter for name.
     * @return The name of the player.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for name.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for age.
     * @return The age of the player.
     */
    public int getAge() {
        return age;
    }

    /**
     * Setter for age.
     * @param age The age to set.
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Getter for number.
     * @return The number of the player.
     */
    public int getNumber() {
        return number;
    }

    /**
     * Setter for number.
     * @param number The number to set.
     */
    public void setNumber(int number) {
        this.number = number;
    }

    /**
     * Getter for position.
     * @return The position of the player.
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Setter for position.
     * @param position The position to set.
     */
    public void setPosition(Position position) {
        this.position = position;
    }
}

class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    /**
     * Constructor for Announcement.
     * @param time The time of the announcement.
     * @param type The type of the announcement (SCORE or SAVE).
     * @param player The player who made the announcement.
     */
    public Announcement(Date time, AnnouncementType type, Player player) {
        this.time = time;
        this.type = type;
        this.player = player;
    }

    /**
     * Getter for time.
     * @return The time of the announcement.
     */
    public Date getTime() {
        return time;
    }

    /**
     * Setter for time.
     * @param time The time to set.
     */
    public void setTime(Date time) {
        this.time = time;
    }

    /**
     * Getter for type.
     * @return The type of the announcement.
     */
    public AnnouncementType getType() {
        return type;
    }

    /**
     * Setter for type.
     * @param type The type to set.
     */
    public void setType(AnnouncementType type) {
        this.type = type;
    }

    /**
     * Getter for player.
     * @return The player who made the announcement.
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Setter for player.
     * @param player The player to set.
     */
    public void setPlayer(Player player) {
        this.player = player;
    }
}

class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    /**
     * Constructor for FootballTeam.
     */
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
                .filter(player -> player.getPosition() == Position.FORWARD)
                .flatMap(player -> announcements.stream()
                        .filter(announcement -> announcement.getType() == AnnouncementType.SCORE && announcement.getPlayer().equals(player)))
                .count();
    }

    /**
     * Finds the midfielder with the highest number.
     * @return The midfielder with the highest number or null if no midfielders found.
     */
    public Player findMidfielderWithHighestNumber() {
        return spareTeam.stream()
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
     * Calculates the total number of goal-saving announcements made by goalkeepers.
     * @return The total number of goal-saving announcements.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) spareTeam.stream()
                .filter(player -> player.getPosition() == Position.GOALKEEPER)
                .flatMap(player -> announcements.stream()
                        .filter(announcement -> announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().equals(player)))
                .count();
    }

    /**
     * Calculates the total number of announcements made by forward players.
     * @return The total number of announcements.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) firstEleven.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .flatMap(player -> announcements.stream()
                        .filter(announcement -> announcement.getPlayer().equals(player)))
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
/*=== COMPILE LOG ===
2025-06-28 21:33:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
