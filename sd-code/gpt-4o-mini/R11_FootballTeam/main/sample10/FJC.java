import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player in the team.
 */
class Player {
    private String name;
    private int age;
    private int number;
    private String position; // "forward", "midfield", "defense"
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

    public int getGoalsScored() {
        return goalsScored;
    }

    public void scoreGoal() {
        goalsScored++;
    }

    public int getSavesMade() {
        return savesMade;
    }

    public void saveGoal() {
        savesMade++;
    }

    /**
     * Announce the scoring of a goal by this player.
     * @return A message announcing the player's goal.
     */
    public String announceGoal() {
        return "Goal scored by " + name + " (Number: " + number + ")";
    }

    /**
     * Announce a save made by this player.
     * @return A message announcing the player's save.
     */
    public String announceSave() {
        return "Save made by " + name + " (Number: " + number + ")";
    }
}

/**
 * Represents a football team containing players.
 */
class Team {
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    public Team() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    // Getters and Setters
    public List<Player> getStartingEleven() {
        return startingEleven;
    }

    public void setStartingEleven(List<Player> startingEleven) {
        this.startingEleven = startingEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    public void setSpareTeam(List<Player> spareTeam) {
        this.spareTeam = spareTeam;
    }

    /**
     * Calculate total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal announcements from forwards.
     */
    public int calculateGoalAnnouncements() {
        int totalAnnouncements = 0;
        for (Player player : startingEleven) {
            if (player.getPosition().equalsIgnoreCase("forward")) {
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
            if (player.getPosition().equalsIgnoreCase("midfield")) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age of spare team players as a float, or 0.0 if empty.
     */
    public float calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0f;
        }
        int totalAge = 0;
        for (Player player : spareTeam) {
            totalAge += player.getAge();
        }
        return (float) totalAge / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers.
     * @return The total number of saves made by goalkeepers.
     */
    public int countGoalSavingAnnouncements() {
        int totalSaves = 0;
        for (Player player : startingEleven) {
            if (player.getPosition().equalsIgnoreCase("defense") && player.getSavesMade() > 0) {
                totalSaves += player.getSavesMade();
            }
        }
        return totalSaves;
    }

    /**
     * Calculate the total number of announcements made by all forwards.
     * @return The total number of announcements made by forwards or 0 if none.
     */
    public int calculateTotalForwardAnnouncements() {
        int totalAnnouncements = 0;
        for (Player player : startingEleven) {
            if (player.getPosition().equalsIgnoreCase("forward")) {
                totalAnnouncements += player.getGoalsScored();
            }
        }
        return totalAnnouncements;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:07:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
