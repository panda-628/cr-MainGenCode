import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player in the team.
 */
class Player {
    private String name;
    private int age;
    private int number;
    private String team;
    private String position; // Positions can be "FORWARD", "MIDFIELD", "DEFENSE"
    private int goalsScored;
    private int goalsSaved;

public Player() {
        this.goalsScored = 0;
        this.goalsSaved = 0;
    }
    public Player(String name, int age, int number, String team, String position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.team = team;
        this.position = position;
        this.goalsScored = 0;
        this.goalsSaved = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }

    public String getTeam() { return team; }
    public void setTeam(String team) { this.team = team; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public int getGoalsScored() { return goalsScored; }
    public void scoreGoal() {
        this.goalsScored++;
    }

    public int getGoalsSaved() { return goalsSaved; }
    public void saveGoal() {
        this.goalsSaved++;
    }
}

/**
 * Represents a football team that manages players.
 */
class FootballTeam {
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    // Getters and Setters
    public List<Player> getStartingEleven() { return startingEleven; }
    public List<Player> getSpareTeam() { return spareTeam; }

    /**
     * Adds a player to the starting eleven.
     * @param player Player to be added to the starting eleven.
     */
    public void addToStartingEleven(Player player) {
        startingEleven.add(player);
    }

    /**
     * Adds a player to the spare team.
     * @param player Player to be added to the spare team.
     */
    public void addToSpareTeam(Player player) {
        spareTeam.add(player);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goals scored by forwards in the starting eleven.
     */
    public int calculateGoalAnnouncements() {
        int totalAnnouncements = 0;
        for (Player player : startingEleven) {
            if (player.getPosition().equalsIgnoreCase("FORWARD")) {
                totalAnnouncements += player.getGoalsScored();
            }
        }
        return totalAnnouncements;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder with the highest number or null if no midfielders are found.
     */
    public Player identifyMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        for (Player player : startingEleven) {
            if (player.getPosition().equalsIgnoreCase("MIDFIELD")) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age of spare team players or 0.0 if the spare team is empty.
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
     * @return The total number of saves made by goalkeepers or 0 if no goalkeepers exist.
     */
    public int countGoalSavingAnnouncements() {
        int totalSaves = 0;
        for (Player player : startingEleven) {
            if (player.getPosition().equalsIgnoreCase("DEFENSE") && player.getGoalsSaved() > 0) {
                totalSaves += player.getGoalsSaved();
            }
        }
        return totalSaves;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards or 0 if there are no forwards or no announcements.
     */
    public int calculateTotalForwardAnnouncements() {
        int totalAnnouncements = 0;
        for (Player player : startingEleven) {
            if (player.getPosition().equalsIgnoreCase("FORWARD")) {
                totalAnnouncements += player.getGoalsScored();
            }
        }
        return totalAnnouncements;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:12:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
