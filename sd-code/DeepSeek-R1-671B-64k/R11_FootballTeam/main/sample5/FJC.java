import java.util.ArrayList;
import java.util.List;

enum Position {
    STRIKER, MIDFIELDER, GOALKEEPER
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalsScored;
    private int goalsSaved;
    private FootballTeam team;

public Player() {
        this.goalsScored = 0;
        this.goalsSaved = 0;
    }
    public Player(String name, int age, int number, Position position) {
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

    public FootballTeam getTeam() {
        return team;
    }

    void setTeam(FootballTeam team) {
        this.team = team;
    }

    /**
     * Record a goal scored by this player (only if position is STRIKER).
     */
    public void scoreGoal() {
        if (this.position == Position.STRIKER) {
            goalsScored++;
        }
    }

    /**
     * Record a goal saved by this player (only if position is GOALKEEPER).
     */
    public void saveGoal() {
        if (this.position == Position.GOALKEEPER) {
            goalsSaved++;
        }
    }
}

class FootballTeam {
    private List<Player> startingEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();

    // Team Management Methods
public FootballTeam() {
    }
    public void addToStartingEleven(Player player) {
        FootballTeam currentTeam = player.getTeam();
        if (currentTeam != null && currentTeam != this) {
            currentTeam.removePlayer(player);
        }

        spareTeam.remove(player);
        if (!startingEleven.contains(player)) {
            startingEleven.add(player);
            player.setTeam(this);
        }
    }

    public void addToSpareTeam(Player player) {
        FootballTeam currentTeam = player.getTeam();
        if (currentTeam != null && currentTeam != this) {
            currentTeam.removePlayer(player);
        }

        startingEleven.remove(player);
        if (!spareTeam.contains(player)) {
            spareTeam.add(player);
            player.setTeam(this);
        }
    }

    public void removePlayer(Player player) {
        startingEleven.remove(player);
        spareTeam.remove(player);
        if (player.getTeam() == this) {
            player.setTeam(null);
        }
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

    // Computational Methods
    /**
     * Calculate the total number of goal-scoring announcements for starting eleven strikers.
     * @return Total goals scored by starting eleven strikers.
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
     * Find the midfielder with the highest jersey number in the entire team.
     * @return Midfielder with highest number; null if none exists.
     */
    public Player findMidfielderWithHighestNumber() {
        List<Player> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(spareTeam);

        Player highestMidfielder = null;
        for (Player player : allPlayers) {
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
     * @return Average age as float; 0.0 if spare team is empty.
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
     * Count goal-saving announcements made by all goalkeepers.
     * @return Total saves by goalkeepers.
     */
    public int countGoalSavingAnnouncements() {
        List<Player> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(spareTeam);

        int totalSaves = 0;
        for (Player player : allPlayers) {
            if (player.getPosition() == Position.GOALKEEPER) {
                totalSaves += player.getGoalsSaved();
            }
        }
        return totalSaves;
    }

    /**
     * Calculate total goal announcements by all forwards.
     * @return Total goals scored by all strikers.
     */
    public int calculateTotalGoalsByForwards() {
        List<Player> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(spareTeam);

        int totalGoals = 0;
        for (Player player : allPlayers) {
            if (player.getPosition() == Position.STRIKER) {
                totalGoals += player.getGoalsScored();
            }
        }
        return totalGoals;
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:59:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
