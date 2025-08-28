import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player with attributes such as name, age, number, and position.
 */
class Player {
    private String name;
    private int age;
    private int number;
    private String position; // forward, midfield, defense
    private int goalsScored;
    private int savesMade;

public Player() {
        this.goalsScored = 0;
        this.savesMade = 0;
    }
    public Player(String name, int age, int number, String position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.goalsScored = 0;
        this.savesMade = 0;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getNumber() {
        return number;
    }

    public String getPosition() {
        return position;
    }

    public void scoreGoal() {
        goalsScored++;
    }

    public void makeSave() {
        savesMade++;
    }

    public int getGoalsScored() {
        return goalsScored;
    }

    public int getSavesMade() {
        return savesMade;
    }
}

/**
 * Represents a football team with a collection of players.
 */
class Team {
    private List<Player> players;
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    public Team() {
        this.players = new ArrayList<>();
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void setStartingEleven(List<Player> startingEleven) {
        this.startingEleven = startingEleven;
    }

    public void setSpareTeam(List<Player> spareTeam) {
        this.spareTeam = spareTeam;
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements issued by starting eleven forwards.
     */
    public int calculateGoalScoringAnnouncements() {
        int totalGoals = 0;
        for (Player player : startingEleven) {
            if (player.getPosition().equals("forward")) {
                totalGoals += player.getGoalsScored();
            }
        }
        return totalGoals;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number or null if no midfielders found.
     */
    public Player identifyMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        for (Player player : players) {
            if (player.getPosition().equals("midfield")) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age of spare team players as a floating-point number or 0.0 if empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double totalAge = 0;
        for (Player player : spareTeam) {
            totalAge += player.getAge();
        }
        return totalAge / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of saves made by goalkeepers or 0 if none exist.
     */
    public int countGoalSavingAnnouncements() {
        int totalSaves = 0;
        for (Player player : players) {
            if (player.getPosition().equals("defense")) {
                totalSaves += player.getSavesMade();
            }
        }
        return totalSaves;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards or 0 if none exist.
     */
    public int calculateTotalForwardAnnouncements() {
        int totalAnnouncements = 0;
        for (Player player : players) {
            if (player.getPosition().equals("forward")) {
                totalAnnouncements += player.getGoalsScored(); // Assuming scoring is the only announcement
            }
        }
        return totalAnnouncements;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:14:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
