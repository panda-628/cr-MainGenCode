import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player with attributes such as name, age, number, and position.
 */
 class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;

    /**
     * Constructs a new FootballPlayer with the specified attributes.
     * @param name The name of the player.
     * @param age The age of the player.
     * @param number The player's number.
     * @param position The position of the player.
     */
public FootballPlayer() {
    }
    public FootballPlayer(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    /**
     * Returns the position of the player.
     * @return The position of the player.
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Sets the position of the player.
     * @param position The new position of the player.
     */
    public void setPosition(Position position) {
        this.position = position;
    }

    /**
     * Checks if the player is a forward.
     * @return true if the player is a forward, false otherwise.
     */
    public boolean isForward() {
        return position == Position.FORWARD;
    }

    /**
     * Checks if the player is a goalkeeper.
     * @return true if the player is a goalkeeper, false otherwise.
     */
    public boolean isGoalkeeper() {
        return position == Position.GOALKEEPER;
    }

    /**
     * Checks if the player is a midfielder.
     * @return true if the player is a midfielder, false otherwise.
     */
    public boolean isMidfielder() {
        return position == Position.MIDFIELDER;
    }

    /**
     * Returns the name of the player.
     * @return The name of the player.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the age of the player.
     * @return The age of the player.
     */
    public int getAge() {
        return age;
    }

    /**
     * Returns the player's number.
     * @return The player's number.
     */
    public int getNumber() {
        return number;
    }
}

/**
 * Represents the position of a football player.
 */
enum Position {
    FORWARD, MIDFIELDER, GOALKEEPER
}

/**
 * Represents a football team with methods to manage players and perform team operations.
 */
 class Team {
    private List<FootballPlayer> startingEleven = new ArrayList<>();
    private List<FootballPlayer> spareTeam = new ArrayList<>();

    /**
     * Adds a player to the team.
     * @param player The player to add.
     */
    public void addPlayer(FootballPlayer player) {
        if (startingEleven.size() < 11) {
            startingEleven.add(player);
        } else {
            spareTeam.add(player);
        }
    }

    /**
     * Removes a player from the team.
     * @param player The player to remove.
     */
    public void removePlayer(FootballPlayer player) {
        startingEleven.remove(player);
        spareTeam.remove(player);
    }

    /**
     * Returns the starting eleven players.
     * @return The starting eleven players.
     */
    public List<FootballPlayer> getStartingEleven() {
        return startingEleven;
    }

    /**
     * Returns the spare team players.
     * @return The spare team players.
     */
    public List<FootballPlayer> getSpareTeam() {
        return spareTeam;
    }

    /**
     * Finds the midfielder with the highest number.
     * @return The midfielder with the highest number, or null if no midfielders are found.
     */
    public FootballPlayer getMidfielderWithHighestNumber() {
        FootballPlayer midfielderWithHighestNumber = null;
        for (FootballPlayer player : startingEleven) {
            if (player.isMidfielder() && (midfielderWithHighestNumber == null || player.getNumber() > midfielderWithHighestNumber.getNumber())) {
                midfielderWithHighestNumber = player;
            }
        }
        return midfielderWithHighestNumber;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players, or 0.0 if the spare team is empty.
     */
    public double getAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        for (FootballPlayer player : spareTeam) {
            totalAge += player.getAge();
        }
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Counts the total number of goal-scoring announcements for the starting eleven.
     * @return The total number of goal-scoring announcements.
     */
    public int countGoalScoringAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.isForward()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the total number of goal-saving announcements made by all goalkeepers.
     * @return The total number of goal-saving announcements.
     */
    public int countGoalSavingAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.isGoalkeeper()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the total number of announcements made by all forwards.
     * @return The total number of announcements made by all forwards.
     */
    public int countForwardAnnouncements() {
        int count = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.isForward()) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:20:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
