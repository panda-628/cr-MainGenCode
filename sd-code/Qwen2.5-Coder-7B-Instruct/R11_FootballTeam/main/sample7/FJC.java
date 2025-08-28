import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a football player.
 */
 class FootballPlayer {
    private FootballTeam team;
    private String name;
    private int age;
    private int number;
    private String position;

    /**
     * Constructor to initialize a FootballPlayer.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The number of the player.
     * @param position The position of the player (e.g., "FORWARD", "MIDFIELD", "DEFENSE").
     */
public FootballPlayer() {
    }
    public FootballPlayer(String name, int age, int number, String position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    // Getters and Setters
    public FootballTeam getTeam() {
        return team;
    }

    public void setTeam(FootballTeam team) {
        this.team = team;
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    /**
     * Announces the player's actions based on their position.
     * @return A message indicating the player's action.
     */
    public String dutyAnnouncement() {
        if ("FORWARD".equals(position)) {
            return "Goal scored by player " + number + ": " + name;
        } else if ("GOALKEEPER".equals(position)) {
            return "Goal saved by player " + number + ": " + name;
        }
        return "Player " + number + ": " + name + " is playing as a " + position;
    }
}

/**
 * Represents a football team.
 */
 class FootballTeam {
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    /**
     * Constructor to initialize a FootballTeam.
     */
    public FootballTeam() {
        startingEleven = new ArrayList<>();
        spareTeam = new ArrayList<>();
    }

    /**
     * Adds a player to the team.
     * @param player The player to add.
     */
    public void addPlayer(FootballPlayer player) {
        if (startingEleven.size() < 11) {
            startingEleven.add(player);
            player.setTeam(this);
        } else {
            spareTeam.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Removes a player from the team.
     * @param player The player to remove.
     */
    public void removePlayer(FootballPlayer player) {
        startingEleven.remove(player);
        spareTeam.remove(player);
        player.setTeam(null);
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The number of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        return (int) startingEleven.stream()
                .filter(player -> "FORWARD".equals(player.getPosition()))
                .count();
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The midfielder with the highest number or null if no midfielders found.
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        return spareTeam.stream()
                .filter(player -> "MIDFIELD".equals(player.getPosition()))
                .max(Comparator.comparingInt(FootballPlayer::getNumber))
                .orElse(null);
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        return spareTeam.stream()
                .mapToInt(FootballPlayer::getAge)
                .average()
                .orElse(0.0);
    }

    /**
     * Counts the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        return (int) spareTeam.stream()
                .filter(player -> "GOALKEEPER".equals(player.getPosition()))
                .count();
    }

    /**
     * Calculates the total number of announcements made by all forwards on the team.
     * @return The total number of announcements.
     */
    public int calculateTotalAnnouncementsByForwards() {
        return (int) startingEleven.stream()
                .filter(player -> "FORWARD".equals(player.getPosition()))
                .mapToInt(player -> player.dutyAnnouncement().split(" ").length)
                .sum();
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:27:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
