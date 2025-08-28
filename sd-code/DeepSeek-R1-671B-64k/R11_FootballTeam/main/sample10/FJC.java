import java.util.ArrayList;
import java.util.List;

/**
 * Represents the position of a football player.
 */
 enum Position {
    STRIKER,    // Forward position responsible for scoring goals
    GOALKEEPER, // Defense position responsible for saving goals
    MIDFIELDER  // Midfield position responsible for ball distribution
}

/**
 * Represents a football player with personal details, position, and performance statistics.
 */
 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalsScored;  // Tracks goals scored by strikers
    private int saves;        // Tracks saves made by goalkeepers

    /**
     * Constructs a new Player instance.
     *
     * @param name     The name of the player
     * @param age      The age of the player
     * @param number   The jersey number of the player
     * @param position The position of the player
     */
public Player() {
        this.goalsScored = 0;
        this.saves = 0;
    }
    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.goalsScored = 0;
        this.saves = 0;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
    public int getGoalsScored() { return goalsScored; }
    public void setGoalsScored(int goalsScored) { this.goalsScored = goalsScored; }
    public int getSaves() { return saves; }
    public void setSaves(int saves) { this.saves = saves; }

    /**
     * Records a goal scored by a striker and triggers announcement logic.
     */
    public void scoreGoal() {
        if (position == Position.STRIKER) {
            goalsScored++;
        }
    }

    /**
     * Records a save made by a goalkeeper and triggers announcement logic.
     */
    public void saveGoal() {
        if (position == Position.GOALKEEPER) {
            saves++;
        }
    }
}

/**
 * Represents a football team with players divided into starting eleven and spare team.
 */
 class FootballTeam {
    private List<Player> startingEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();

    // Getters and setters
public FootballTeam() {
    }
    public List<Player> getStartingEleven() { return startingEleven; }
    public void setStartingEleven(List<Player> startingEleven) { this.startingEleven = startingEleven; }
    public List<Player> getSpareTeam() { return spareTeam; }
    public void setSpareTeam(List<Player> spareTeam) { this.spareTeam = spareTeam; }

    /**
     * Adds a player to the starting eleven, removing them from spare team if needed.
     *
     * @param player Player to add to starting eleven
     */
    public void addToStartingEleven(Player player) {
        if (spareTeam.contains(player)) {
            spareTeam.remove(player);
        }
        if (!startingEleven.contains(player)) {
            startingEleven.add(player);
        }
    }

    /**
     * Adds a player to the spare team, removing them from starting eleven if needed.
     *
     * @param player Player to add to spare team
     */
    public void addToSpareTeam(Player player) {
        if (startingEleven.contains(player)) {
            startingEleven.remove(player);
        }
        if (!spareTeam.contains(player)) {
            spareTeam.add(player);
        }
    }

    /**
     * Gets all players in the team (starting eleven + spare team).
     *
     * @return Combined list of all players
     */
    public List<Player> getAllPlayers() {
        List<Player> allPlayers = new ArrayList<>(startingEleven);
        allPlayers.addAll(spareTeam);
        return allPlayers;
    }

    /**
     * Calculates total goal announcements from starting eleven strikers.
     * 
     * @logic Iterates through starting eleven, sums goals from strikers.
     * @return Total goals scored by starting eleven strikers
     */
    public int calculateTotalGoalsByStartingEleven() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.STRIKER) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }

    /**
     * Finds the midfielder with the highest jersey number.
     * 
     * @logic Iterates through all players, tracks highest-numbered midfielder.
     * @return Midfielder with highest number, or null if none exist
     */
    public Player findMidfielderWithHighestNumber() {
        Player highest = null;
        for (Player player : getAllPlayers()) {
            if (player.getPosition() == Position.MIDFIELDER) {
                if (highest == null || player.getNumber() > highest.getNumber()) {
                    highest = player;
                }
            }
        }
        return highest;
    }

    /**
     * Calculates average age of spare team players.
     * 
     * @logic Sums ages of spare team players and divides by count.
     * @return Average age as float (0.0 if spare team is empty)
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
     * Counts total save announcements by all goalkeepers.
     * 
     * @logic Sums saves from all goalkeepers in the team.
     * @return Total saves made by goalkeepers
     */
    public int countGoalSavesByGoalkeepers() {
        int total = 0;
        for (Player player : getAllPlayers()) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getSaves();
            }
        }
        return total;
    }

    /**
     * Calculates total goal announcements by all forwards (strikers).
     * 
     * @logic Sums goals from all strikers in the team.
     * @return Total goals scored by strikers
     */
    public int calculateTotalAnnouncementsByForwards() {
        int total = 0;
        for (Player player : getAllPlayers()) {
            if (player.getPosition() == Position.STRIKER) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:58:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
