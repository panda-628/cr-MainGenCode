import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player with a name, age, number, and position.
 */
class Player {
    private String name;
    private int age;
    private int number;
    private String position; // Could be "FORWARD", "MIDFIELDER", "DEFENDER", "GOALKEEPER"

public Player() {
    }
    public Player(String name, int age, int number, String position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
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
     * Generates a scoring announcement for forwards.
     * @return A string announcing the goal scored by the player.
     */
    public String scoreGoal() {
        if ("FORWARD".equals(position)) {
            return "Goal scored by: " + number + " - " + name;
        }
        return null;
    }

    /**
     * Generates a saving announcement for goalkeepers.
     * @return A string announcing the goal saved by the goalkeeper.
     */
    public String saveGoal() {
        if ("GOALKEEPER".equals(position)) {
            return "Goal saved by: " + number + " - " + name;
        }
        return null;
    }
}

/**
 * Represents a football team with players and provides methods to manage them.
 */
class Team {
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    public Team() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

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
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total count of goals scored by forwards in the starting eleven.
     */
    public int calculateTotalGoalAnnouncements() {
        int count = 0;
        for (Player player : startingEleven) {
            if ("FORWARD".equals(player.getPosition())) {
                count++;
            }
        }
        return count; // Count of forwards in the starting eleven
    }

    /**
     * Identifies the midfielder with the highest number.
     * @return The Player object of the midfielder with the highest number, or null if no midfielders are found.
     */
    public Player identifyMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        for (Player player : startingEleven) {
            if ("MIDFIELDER".equals(player.getPosition())) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age as a float, or 0.0 if the spare team is empty.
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
     * Counts the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total count of saves made by goalkeepers, or 0 if no such announcements exist.
     */
    public int countGoalSavingAnnouncements() {
        int count = 0;
        for (Player player : startingEleven) {
            if ("GOALKEEPER".equals(player.getPosition())) {
                count++;
            }
        }
        return count; // Count of goalkeepers
    }

    /**
     * Calculates the total number of announcements made by all forwards on the team.
     * @return The total count of announcements made by forwards, or 0 if there are no forwards or no announcements.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int count = 0;
        for (Player player : startingEleven) {
            if ("FORWARD".equals(player.getPosition())) {
                count++;
            }
        }
        return count; // Count of forwards
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:14:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
