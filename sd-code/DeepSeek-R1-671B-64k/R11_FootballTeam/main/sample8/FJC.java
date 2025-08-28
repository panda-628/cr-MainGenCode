import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 enum Position {
    FORWARD, MIDFIELD, DEFENDER, GOALKEEPER
}

 class Player {
    private Team team;
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalsScored;
    private int saves;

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

    public Team getTeam() {
        return team;
    }

    void setTeam(Team team) {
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

    public int getSaves() {
        return saves;
    }

    public void setSaves(int saves) {
        this.saves = saves;
    }

    public void scoreGoal() {
        if (this.position == Position.FORWARD) {
            goalsScored++;
        }
    }

    public void saveGoal() {
        if (this.position == Position.GOALKEEPER) {
            saves++;
        }
    }
}

 class Team {
    private String name;
    private List<Player> startingEleven;
    private List<Player> sparePlayers;

public Team() {
        this.startingEleven = new ArrayList<>();
        this.sparePlayers = new ArrayList<>();
    }
    public Team(String name) {
        this.name = name;
        this.startingEleven = new ArrayList<>();
        this.sparePlayers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Player> getStartingEleven() {
        return Collections.unmodifiableList(startingEleven);
    }

    public List<Player> getSparePlayers() {
        return Collections.unmodifiableList(sparePlayers);
    }

    public void addPlayerToStarting(Player player) {
        if (player.getTeam() != null && player.getTeam() != this) {
            player.getTeam().removePlayer(player);
        }

        if (sparePlayers.contains(player)) {
            sparePlayers.remove(player);
        }

        if (!startingEleven.contains(player)) {
            startingEleven.add(player);
            player.setTeam(this);
        }
    }

    public void addPlayerToSpare(Player player) {
        if (player.getTeam() != null && player.getTeam() != this) {
            player.getTeam().removePlayer(player);
        }

        if (startingEleven.contains(player)) {
            startingEleven.remove(player);
        }

        if (!sparePlayers.contains(player)) {
            sparePlayers.add(player);
            player.setTeam(this);
        }
    }

    public void removePlayer(Player player) {
        if (startingEleven.remove(player) || sparePlayers.remove(player)) {
            player.setTeam(null);
        }
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * Only goals scored by forwards in the starting eleven are counted.
     * @return Total goal-scoring announcements by starting eleven forwards.
     */
    public int calculateStartingElevenGoalAnnouncements() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }

    /**
     * Find the midfielder player with the highest jersey number among all players.
     * @return Midfielder with highest number, or null if none exist.
     */
    public Player findMidfielderWithHighestNumber() {
        List<Player> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(sparePlayers);

        Player highestMidfielder = null;
        for (Player player : allPlayers) {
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
     * @return Average age as a float. Returns 0.0 if spare team is empty.
     */
    public float calculateSpareTeamAverageAge() {
        if (sparePlayers.isEmpty()) {
            return 0.0f;
        }
        int totalAge = 0;
        for (Player player : sparePlayers) {
            totalAge += player.getAge();
        }
        return (float) totalAge / sparePlayers.size();
    }

    /**
     * Count the number of goal-saving announcements by all goalkeepers.
     * @return Total saves by all goalkeepers.
     */
    public int countGoalkeeperSaves() {
        List<Player> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(sparePlayers);

        int total = 0;
        for (Player player : allPlayers) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getSaves();
            }
        }
        return total;
    }

    /**
     * Calculate the total number of goal announcements by all forwards.
     * @return Total goals scored by all forwards.
     */
    public int calculateTotalForwardAnnouncements() {
        List<Player> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(sparePlayers);

        int total = 0;
        for (Player player : allPlayers) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:58:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
