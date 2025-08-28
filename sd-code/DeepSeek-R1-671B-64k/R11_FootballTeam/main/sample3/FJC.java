import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football player with team, name, age, number, and position information.
 * Tracks goals scored and saves made for announcement purposes.
 */
 class FootballPlayer {
    private FootballTeam team;
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalsScored;
    private int goalsSaved;

    /**
     * Constructs a FootballPlayer with specified attributes.
     *
     * @param name     Player's name
     * @param age      Player's age
     * @param number   Player's jersey number
     * @param position Player's position
     */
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

    /**
     * Records a goal scored by this player (only valid for STRIKER position).
     * Increments goal count and generates announcement.
     */
    public void scoreGoal() {
        if (this.position == Position.STRIKER) {
            goalsScored++;
        }
    }

    /**
     * Records a goal saved by this player (only valid for GOALKEEPER position).
     * Increments save count and generates announcement.
     */
    public void saveGoal() {
        if (this.position == Position.GOALKEEPER) {
            goalsSaved++;
        }
    }

    // Getters and setters
    public FootballTeam getTeam() {
        return team;
    }

    public void setTeam(FootballTeam team) {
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

    public int getGoalsScored() {
        return goalsScored;
    }

    public void setGoalsScored(int goalsScored) {
        this.goalsScored = goalsScored;
    }

    public int getGoalsSaved() {
        return goalsSaved;
    }

    public void setGoalsSaved(int goalsSaved) {
        this.goalsSaved = goalsSaved;
    }
}

/**
 * Represents a football team with starting eleven and spare team players.
 * Supports team operations and statistical calculations.
 */
 class FootballTeam {
    private String name;
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    /**
     * Constructs a FootballTeam with a specified name.
     *
     * @param name Team name
     */
public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }
    public FootballTeam(String name) {
        this.name = name;
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    /**
     * Adds a player to starting eleven, removing from spare team if needed.
     * Maintains bidirectional relationship.
     *
     * @param player Player to add
     */
    public void addPlayerToStarting(FootballPlayer player) {
        if (player == null) return;
        
        if (player.getTeam() != null && player.getTeam() != this) {
            player.getTeam().removePlayer(player);
        }
        
        if (spareTeam.contains(player)) {
            spareTeam.remove(player);
        }
        
        if (!startingEleven.contains(player)) {
            startingEleven.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Adds a player to spare team, removing from starting eleven if needed.
     * Maintains bidirectional relationship.
     *
     * @param player Player to add
     */
    public void addPlayerToSpare(FootballPlayer player) {
        if (player == null) return;
        
        if (player.getTeam() != null && player.getTeam() != this) {
            player.getTeam().removePlayer(player);
        }
        
        if (startingEleven.contains(player)) {
            startingEleven.remove(player);
        }
        
        if (!spareTeam.contains(player)) {
            spareTeam.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Removes a player from both starting eleven and spare team.
     * Maintains bidirectional relationship.
     *
     * @param player Player to remove
     */
    public void removePlayer(FootballPlayer player) {
        startingEleven.remove(player);
        spareTeam.remove(player);
        if (player.getTeam() == this) {
            player.setTeam(null);
        }
    }

    /**
     * Calculates total goal-scoring announcements for starting eleven.
     * Only counts goals scored by STRIKER players.
     *
     * @return Total goal announcements by starting strikers
     */
    public int getTotalGoalScoringAnnouncementsForStartingEleven() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.STRIKER) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }

    /**
     * Finds midfielder with highest jersey number in entire team.
     * Searches both starting eleven and spare team.
     *
     * @return Midfielder with highest number, or null if none exist
     */
    public FootballPlayer findMidfielderWithHighestNumber() {
        List<FootballPlayer> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(spareTeam);

        FootballPlayer highestMidfielder = null;
        int highestNumber = Integer.MIN_VALUE;
        for (FootballPlayer player : allPlayers) {
            if (player.getPosition() == Position.MIDFIELDER) {
                int currentNumber = player.getNumber();
                if (highestMidfielder == null || currentNumber > highestNumber) {
                    highestNumber = currentNumber;
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculates average age of spare team players.
     *
     * @return Average age as double, or 0.0 if spare team is empty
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
     * Counts goal-saving announcements by all goalkeepers in team.
     * Searches both starting eleven and spare team.
     *
     * @return Total saves by goalkeepers, 0 if none exist
     */
    public int countGoalSavingAnnouncements() {
        List<FootballPlayer> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(spareTeam);

        int total = 0;
        for (FootballPlayer player : allPlayers) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getGoalsSaved();
            }
        }
        return total;
    }

    /**
     * Calculates total announcements by all forwards (STRIKERs) in team.
     * Searches both starting eleven and spare team.
     *
     * @return Total goals scored by forwards, 0 if none exist
     */
    public int getTotalAnnouncementsByForwards() {
        List<FootballPlayer> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(spareTeam);

        int total = 0;
        for (FootballPlayer player : allPlayers) {
            if (player.getPosition() == Position.STRIKER) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<FootballPlayer> getStartingEleven() {
        return new ArrayList<>(startingEleven);
    }

    public List<FootballPlayer> getSpareTeam() {
        return new ArrayList<>(spareTeam);
    }
}

/**
 * Represents player positions in a football team.
 */
 enum Position {
    STRIKER,    // Forward position (scores goals)
    MIDFIELDER, // Midfield position (distributes ball)
    DEFENDER,   // Defense position (field player)
    GOALKEEPER  // Defense position (saves goals)
}
/*=== COMPILE LOG ===
2025-06-30 22:00:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
