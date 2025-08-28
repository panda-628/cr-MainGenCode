import java.util.ArrayList;
import java.util.List;

/**
 * Represents the position of a football player.
 */
 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

/**
 * Represents a football player with name, age, number, position, and team.
 * Tracks goals scored and saves made for announcement counting.
 */
 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private FootballTeam team;
    private int goalsScored;
    private int goalsSaved;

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

    // Getter and Setter methods
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    
    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
    
    public FootballTeam getTeam() { return team; }
    public void setTeam(FootballTeam team) { this.team = team; }
    
    public int getGoalsScored() { return goalsScored; }
    public void setGoalsScored(int goalsScored) { this.goalsScored = goalsScored; }
    
    public int getGoalsSaved() { return goalsSaved; }
    public void setGoalsSaved(int goalsSaved) { this.goalsSaved = goalsSaved; }

    /**
     * Records a goal scored by this player.
     * Only forwards can score goals (increment count).
     */
    public void scoreGoal() {
        if (this.position == Position.FORWARD) {
            this.goalsScored++;
        }
    }

    /**
     * Records a goal saved by this player.
     * Only goalkeepers can save goals (increment count).
     */
    public void saveGoal() {
        if (this.position == Position.GOALKEEPER) {
            this.goalsSaved++;
        }
    }
}

/**
 * Represents a football team with players, starting eleven, and spare team.
 * Provides methods for team operations and computational requirements.
 */
 class FootballTeam {
    private String name;
    private List<Player> players;
    private List<Player> startingEleven;

public FootballTeam() {
        this.players = new ArrayList<>();
        this.startingEleven = new ArrayList<>();
    }
    public FootballTeam(String name) {
        this.name = name;
        this.players = new ArrayList<>();
        this.startingEleven = new ArrayList<>();
    }

    // Getter and Setter methods
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public List<Player> getPlayers() { return players; }
    public void setPlayers(List<Player> players) { this.players = players; }
    
    public List<Player> getStartingEleven() { return startingEleven; }
    public void setStartingEleven(List<Player> startingEleven) { this.startingEleven = startingEleven; }

    /**
     * Gets spare team players (players not in starting eleven).
     * @return List of spare team players.
     */
    public List<Player> getSpareTeam() {
        List<Player> spareTeam = new ArrayList<>(players);
        spareTeam.removeAll(startingEleven);
        return spareTeam;
    }

    /**
     * Adds a player to the team and sets team reference.
     * @param player Player to add.
     */
    public void addPlayer(Player player) {
        if (!players.contains(player)) {
            players.add(player);
            player.setTeam(this);
        }
    }

    /**
     * Removes a player from the team and starting eleven.
     * @param player Player to remove.
     */
    public void removePlayer(Player player) {
        players.remove(player);
        startingEleven.remove(player);
        player.setTeam(null);
    }

    /**
     * Calculates total goal-scoring announcements for starting eleven forwards.
     * Only counts goals scored by forwards in the starting eleven.
     * @return Total goal announcements by starting forwards.
     */
    public int calculateStartingElevenGoalScoringAnnouncements() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }

    /**
     * Finds the midfielder with the highest jersey number in the team.
     * @return Midfielder with highest number, or null if none exist.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestNumberMidfielder = null;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestNumberMidfielder == null || player.getNumber() > highestNumberMidfielder.getNumber()) {
                    highestNumberMidfielder = player;
                }
            }
        }
        return highestNumberMidfielder;
    }

    /**
     * Calculates average age of spare team players.
     * @return Average age as float (0.0 if spare team is empty).
     */
    public float calculateAverageAgeOfSpareTeam() {
        List<Player> spareTeam = getSpareTeam();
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
     * Counts total goal-saving announcements by all goalkeepers in the team.
     * @return Total saves by goalkeepers (0 if none).
     */
    public int countAllGoalkeeperSaves() {
        int total = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getGoalsSaved();
            }
        }
        return total;
    }

    /**
     * Calculates total announcements (goals scored) by all forwards in the team.
     * @return Total goals scored by forwards (0 if none).
     */
    public int countAllForwardAnnouncements() {
        int total = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:55:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
