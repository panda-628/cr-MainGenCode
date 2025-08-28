import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

/**
 * Represents a football player with their attributes and actions.
 */
class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalsScored;
    private int savesMade;

public FootballPlayer() {
        this.goalsScored = 0;
        this.savesMade = 0;
    }
    public FootballPlayer(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.goalsScored = 0;
        this.savesMade = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }

    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }

    public int getGoalsScored() { return goalsScored; }
    public void scoreGoal() {
        goalsScored++;
    }

    public int getSavesMade() { return savesMade; }
    public void saveGoal() {
        savesMade++;
    }
}

/**
 * Enumeration for player positions.
 */
enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

/**
 * Represents a football team with players and operations to manage them.
 */
class Team {
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> sparePlayers;

    public Team() {
        this.startingEleven = new ArrayList<>();
        this.sparePlayers = new ArrayList<>();
    }

    public void addStartingPlayer(FootballPlayer player) {
        startingEleven.add(player);
    }

    public void addSparePlayer(FootballPlayer player) {
        sparePlayers.add(player);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The number of goal-scoring announcements.
     */
    public int totalGoalAnnouncements() {
        return startingEleven.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .mapToInt(FootballPlayer::getGoalsScored)
                .sum();
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if none found.
     */
    public FootballPlayer highestNumberMidfielder() {
        return startingEleven.stream()
                .filter(player -> player.getPosition() == Position.MIDFIELD)
                .max((p1, p2) -> Integer.compare(p1.getNumber(), p2.getNumber()))
                .orElse(null);
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age of spare players as a float, or 0.0 if none.
     */
    public double averageAgeOfSparePlayers() {
        return sparePlayers.isEmpty() ? 0.0 :
                sparePlayers.stream()
                        .mapToInt(FootballPlayer::getAge)
                        .average()
                        .orElse(0.0);
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of saves made by goalkeepers.
     */
    public int totalGoalSavingAnnouncements() {
        return startingEleven.stream()
                .filter(player -> player.getPosition() == Position.GOALKEEPER)
                .mapToInt(FootballPlayer::getSavesMade)
                .sum();
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards.
     */
    public int totalForwardAnnouncements() {
        return startingEleven.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .mapToInt(FootballPlayer::getGoalsScored)
                .sum();
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:08:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
