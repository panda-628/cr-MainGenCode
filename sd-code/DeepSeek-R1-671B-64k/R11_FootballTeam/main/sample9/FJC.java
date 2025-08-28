import java.util.ArrayList;
import java.util.List;

 enum Position {
    STRIKER, MIDFIELDER, GOALKEEPER, DEFENDER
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
    }
    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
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
        if (this.position == Position.STRIKER) {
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
    private List<Player> startingEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();

    public Team(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Player> getStartingEleven() {
        return new ArrayList<>(startingEleven);
    }

    public void setStartingEleven(List<Player> players) {
        List<Player> currentStartingEleven = new ArrayList<>(startingEleven);
        for (Player player : currentStartingEleven) {
            removeFromStartingEleven(player);
        }
        for (Player player : players) {
            addToStartingEleven(player);
        }
    }

    public List<Player> getSpareTeam() {
        return new ArrayList<>(spareTeam);
    }

    public void setSpareTeam(List<Player> players) {
        List<Player> currentSpareTeam = new ArrayList<>(spareTeam);
        for (Player player : currentSpareTeam) {
            removeFromSpareTeam(player);
        }
        for (Player player : players) {
            addToSpareTeam(player);
        }
    }

    public void addToStartingEleven(Player player) {
        if (player == null || startingEleven.contains(player)) {
            return;
        }
        if (spareTeam.contains(player)) {
            spareTeam.remove(player);
        }
        if (player.getTeam() != null && player.getTeam() != this) {
            player.getTeam().removePlayer(player);
        }
        startingEleven.add(player);
        player.setTeam(this);
    }

    public void addToSpareTeam(Player player) {
        if (player == null || spareTeam.contains(player)) {
            return;
        }
        if (startingEleven.contains(player)) {
            startingEleven.remove(player);
        }
        if (player.getTeam() != null && player.getTeam() != this) {
            player.getTeam().removePlayer(player);
        }
        spareTeam.add(player);
        player.setTeam(this);
    }

    public void removeFromStartingEleven(Player player) {
        if (startingEleven.remove(player)) {
            if (player.getTeam() == this) {
                player.setTeam(null);
            }
        }
    }

    public void removeFromSpareTeam(Player player) {
        if (spareTeam.remove(player)) {
            if (player.getTeam() == this) {
                player.setTeam(null);
            }
        }
    }

    public void removePlayer(Player player) {
        removeFromStartingEleven(player);
        removeFromSpareTeam(player);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of this team.
     * Only players in the starting eleven with position STRIKER are considered.
     * @return the total number of goals scored by all strikers in the starting eleven.
     */
    public int calculateTotalGoalScoringAnnouncementsForStartingEleven() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.STRIKER) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder player with the highest number within all players (both starting eleven and spare team) of this team.
     * @return the midfielder player with the highest number, or null if no midfielder exists.
     */
    public Player identifyMidfielderWithHighestNumber() {
        Player result = null;
        int maxNumber = -1;
        List<Player> allPlayers = new ArrayList<>(startingEleven);
        allPlayers.addAll(spareTeam);
        for (Player player : allPlayers) {
            if (player.getPosition() == Position.MIDFIELDER) {
                if (player.getNumber() > maxNumber) {
                    maxNumber = player.getNumber();
                    result = player;
                }
            }
        }
        return result;
    }

    /**
     * Calculate the average age of the spare team players.
     * @return the average age as a float. If the spare team is empty, returns 0.0f.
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
     * Count the number of goal-saving announcements made by all goalkeepers on the team (both starting and spare).
     * Only players with position GOALKEEPER are considered.
     * @return the total number of saves by all goalkeepers.
     */
    public int countGoalSavingAnnouncements() {
        int total = 0;
        List<Player> allPlayers = new ArrayList<>(startingEleven);
        allPlayers.addAll(spareTeam);
        for (Player player : allPlayers) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getSaves();
            }
        }
        return total;
    }

    /**
     * Calculate the total number of announcements (goal-scoring) made by all forwards (STRIKERs) on the team (both starting and spare).
     * @return the total number of goals scored by all strikers.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int total = 0;
        List<Player> allPlayers = new ArrayList<>(startingEleven);
        allPlayers.addAll(spareTeam);
        for (Player player : allPlayers) {
            if (player.getPosition() == Position.STRIKER) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:57:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
