import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing the position of a football player.
 */
enum Position {
    FORWARD, MIDFIELDER, DEFENSE, GOALKEEPER
}

/**
 * Class representing a football player.
 */
class Player {
    private String name;
    private int age;
    private int number;
    private String team;
    private Position position;
    private int goalsScored;
    private int goalsSaved;

public Player() {
        this.goalsScored = 0;
        this.goalsSaved = 0;
    }
    public Player(String name, int age, int number, String team, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.team = team;
        this.position = position;
        this.goalsScored = 0;
        this.goalsSaved = 0;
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

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public void scoreGoal() {
        this.goalsScored++;
    }

    public void saveGoal() {
        this.goalsSaved++;
    }

    public int getGoalsScored() {
        return goalsScored;
    }

    public int getGoalsSaved() {
        return goalsSaved;
    }

    /**
     * Gets the announcement for a goal scored by this player.
     * @return A string announcing the goal scored by this player.
     */
    public String announceGoal() {
        return "Goal scored by " + name + " (Number: " + number + ")";
    }

    /**
     * Gets the announcement for a goal saved by this player.
     * @return A string announcing the goal saved by this player.
     */
    public String announceSave() {
        return "Goal saved by " + name + " (Number: " + number + ")";
    }
}

/**
 * Class representing a football team.
 */
class Team {
    private List<Player> startingEleven;
    private List<Player> sparePlayers;

    public Team() {
        this.startingEleven = new ArrayList<>();
        this.sparePlayers = new ArrayList<>();
    }

    public void addStartingPlayer(Player player) {
        startingEleven.add(player);
    }

    public void addSparePlayer(Player player) {
        sparePlayers.add(player);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int totalGoalScoringAnnouncements() {
        int totalAnnouncements = 0;
        for (Player player : startingEleven) {
            totalAnnouncements += player.getGoalsScored();
        }
        return totalAnnouncements;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders are found.
     */
    public Player identifyMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELDER) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age of spare players as a floating-point number, or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSparePlayers() {
        if (sparePlayers.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        for (Player player : sparePlayers) {
            totalAge += player.getAge();
        }
        return (double) totalAge / sparePlayers.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers.
     * @return The total number of goal-saving announcements, or 0 if no goalkeepers exist.
     */
    public int countGoalSavingAnnouncements() {
        int totalSaves = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.GOALKEEPER) {
                totalSaves += player.getGoalsSaved();
            }
        }
        return totalSaves;
    }

    /**
     * Calculate the total number of announcements made by all forwards.
     * @return The total number of announcements made by forwards, or 0 if there are no forwards.
     */
    public int totalAnnouncementsByForwards() {
        int totalAnnouncements = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements += player.getGoalsScored(); // Assuming goals scored is the metric for announcements
            }
        }
        return totalAnnouncements;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:10:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
