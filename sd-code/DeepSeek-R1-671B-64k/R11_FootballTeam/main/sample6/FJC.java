import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents the position of a football player.
 */
enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE
}

/**
 * Represents a football player with attributes like name, age, number, position, 
 * and whether they are a goalkeeper. Tracks goals scored and saves made.
 */
 class FootballPlayer {
    private FootballTeam team;
    private String name;
    private int age;
    private int number;
    private Position position;
    private boolean isGoalkeeper;
    private int goalsScored = 0;
    private int saves = 0;

    /**
     * Increments the player's goal count if they are a forward.
     */
public FootballPlayer() {
    }
    public void incrementGoals() {
        if (this.position == Position.FORWARD) {
            this.goalsScored++;
        }
    }

    /**
     * Increments the player's save count if they are a goalkeeper.
     */
    public void incrementSaves() {
        if (this.isGoalkeeper) {
            this.saves++;
        }
    }

    // Getters and setters for private properties
    public FootballTeam getTeam() {
        return team;
    }

    /**
     * Sets the team for this player, updating bidirectional relationships.
     * @param team The new team for the player.
     */
    public void setTeam(FootballTeam team) {
        if (this.team != null) {
            this.team.removePlayer(this);
        }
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

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public boolean isGoalkeeper() {
        return isGoalkeeper;
    }

    public void setGoalkeeper(boolean goalkeeper) {
        isGoalkeeper = goalkeeper;
    }

    public int getGoalsScored() {
        return goalsScored;
    }

    public void setGoalsScored(int goalsScored) {
        this.goalsScored = goalsScored;
    }

    public int getSaves() {
        return saves;
    }

    public void setSaves(int saves) {
        this.saves = saves;
    }
}

/**
 * Represents a football team with players divided into starting eleven and spare team.
 * Manages bidirectional relationships and implements computational operations.
 */
 class FootballTeam {
    private List<FootballPlayer> startingEleven = new ArrayList<>();
    private List<FootballPlayer> spareTeam = new ArrayList<>();

    /**
     * Adds a player to the starting eleven if there is space and updates relationships.
     * @param player The player to add.
     */
public FootballTeam() {
    }
    public void addToStartingEleven(FootballPlayer player) {
        if (startingEleven.size() < 11 && !startingEleven.contains(player)) {
            spareTeam.remove(player);
            if (player.getTeam() != null && player.getTeam() != this) {
                player.getTeam().removePlayer(player);
            }
            startingEleven.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Adds a player to the spare team and updates relationships.
     * @param player The player to add.
     */
    public void addToSpareTeam(FootballPlayer player) {
        if (!spareTeam.contains(player)) {
            startingEleven.remove(player);
            if (player.getTeam() != null && player.getTeam() != this) {
                player.getTeam().removePlayer(player);
            }
            spareTeam.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Removes a player from the team and clears their team reference.
     * @param player The player to remove.
     */
    public void removePlayer(FootballPlayer player) {
        startingEleven.remove(player);
        spareTeam.remove(player);
        if (player.getTeam() == this) {
            player.setTeam(null);
        }
    }

    /**
     * Get an unmodifiable view of the starting eleven list.
     * @return Unmodifiable list of starting eleven players.
     */
    public List<FootballPlayer> getStartingEleven() {
        return Collections.unmodifiableList(startingEleven);
    }

    /**
     * Get an unmodifiable view of the spare team list.
     * @return Unmodifiable list of spare team players.
     */
    public List<FootballPlayer> getSpareTeam() {
        return Collections.unmodifiableList(spareTeam);
    }

    /**
     * Calculate the total number of goal-scoring announcements for starting eleven forwards.
     * Only counts goals scored by forwards in the starting eleven.
     * @return Total goal announcements from starting eleven forwards.
     */
    public int calculateStartingElevenGoalAnnouncements() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder with the highest shirt number across all team players.
     * @return Midfielder with highest number, or null if none found.
     */
    public FootballPlayer findMidfielderWithHighestNumber() {
        FootballPlayer highestMidfielder = null;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return Average age as double, or 0.0 if spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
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
     * Count total goal-saving announcements by all goalkeepers in the team.
     * @return Total saves by goalkeepers in both starting and spare teams.
     */
    public int countGoalSavingAnnouncements() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.isGoalkeeper()) {
                total += player.getSaves();
            }
        }
        for (FootballPlayer player : spareTeam) {
            if (player.isGoalkeeper()) {
                total += player.getSaves();
            }
        }
        return total;
    }

    /**
     * Calculate total announcements by forwards (goal-scoring events) across the entire team.
     * @return Total goals scored by all forwards in both starting and spare teams.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-30 22:00:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
