import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a football team with players and announcements.
 */
 class FootballTeam {
    private List<Player> firstEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();
    private List<Player> players = new ArrayList<>();
    private List<Announcement> announcements = new ArrayList<>();

    /**
     * Adds a player to the team and updates the appropriate lists.
     * @param player The player to add.
     * @param isFirstEleven Indicates if the player is in the first eleven.
     */
    public void addPlayer(Player player, boolean isFirstEleven) {
        players.add(player);
        if (isFirstEleven) {
            firstEleven.add(player);
        } else {
            spareTeam.add(player);
        }
    }

    /**
     * Removes a player from the team and updates the appropriate lists.
     * @param player The player to remove.
     */
    public void removePlayer(Player player) {
        players.remove(player);
        firstEleven.remove(player);
        spareTeam.remove(player);
    }

    /**
     * Adds an announcement to the team.
     * @param announcement The announcement to add.
     */
    public void addAnnouncement(Announcement announcement) {
        announcements.add(announcement);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * Only forward players' score announcements are counted.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        return (int) announcements.stream()
                .filter(a -> a.getType() == AnnouncementType.SCORE)
                .filter(a -> firstEleven.contains(a.getPlayer()))
                .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
                .count();
    }

    /**
     * Identify the midfielder with the highest number within all players of the team.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public Player findMidfielderWithHighestNumber() {
        return players.stream()
                .filter(p -> p.getPosition() == Position.MIDFIELD)
                .max(Comparator.comparingInt(Player::getNumber))
                .orElse(null);
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age as a floating-point number, or 0.0 if the spare team is empty.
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
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of goal-saving announcements, or 0 if none exist.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) announcements.stream()
                .filter(a -> a.getType() == AnnouncementType.SAVE)
                .filter(a -> a.getPlayer().getPosition() == Position.GOALKEEPER)
                .count();
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements, or 0 if no forwards exist.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) announcements.stream()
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

/**
 * Represents a football player with attributes like name, age, number, and position.
 */
class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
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
}

/**
 * Represents an announcement with a timestamp, type, and associated player.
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

/**
 * Enum representing player positions.
 */
enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

/**
 * Enum representing announcement types.
 */
enum AnnouncementType {
    SCORE, SAVE
}
/*=== COMPILE LOG ===
2025-07-02 15:30:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
