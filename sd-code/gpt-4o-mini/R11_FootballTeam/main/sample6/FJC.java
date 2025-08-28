import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player with a name, age, number, and position.
 */
class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalsScored;
    private int goalsSaved;

public FootballPlayer() {
        this.goalsScored = 0;
        this.goalsSaved = 0;
    }
    public FootballPlayer(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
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
}

/**
 * Represents a football team consisting of players.
 */
class FootballTeam {
    private List<FootballPlayer> players;

    public FootballTeam() {
        this.players = new ArrayList<>();
    }

    /**
     * Adds a player to the team.
     * @param player The football player to be added.
     */
    public void addPlayer(FootballPlayer player) {
        players.add(player);
    }

    /**
     * Gets the starting eleven players.
     * @return A list of the first eleven players.
     */
    public List<FootballPlayer> getStartingEleven() {
        return players.subList(0, Math.min(11, players.size()));
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : getStartingEleven()) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements += player.getGoalsScored();
            }
        }
        return totalAnnouncements;
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The midfielder with the highest number or null if no midfielders found.
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        FootballPlayer highestMidfielder = null;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.MIDFIELDER) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSparePlayers() {
        List<FootballPlayer> sparePlayers = players.subList(11, players.size());
        if (sparePlayers.isEmpty()) {
            return 0.0;
        }
        double totalAge = 0;
        for (FootballPlayer player : sparePlayers) {
            totalAge += player.getAge();
        }
        return totalAge / sparePlayers.size();
    }

    /**
     * Counts the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.GOALKEEPER) {
                totalAnnouncements += player.getGoalsSaved();
            }
        }
        return totalAnnouncements;
    }

    /**
     * Calculates the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements += player.getGoalsScored();
            }
        }
        return totalAnnouncements;
    }
}

/**
 * Enum representing the position of a football player.
 */
enum Position {
    FORWARD,
    MIDFIELDER,
    DEFENSE,
    GOALKEEPER
}
/*=== COMPILE LOG ===
2025-06-30 09:10:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
