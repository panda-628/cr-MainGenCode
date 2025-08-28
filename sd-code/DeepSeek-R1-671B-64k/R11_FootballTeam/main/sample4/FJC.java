import java.util.ArrayList;
import java.util.List;

 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE
}

 class FootballPlayer {
    private FootballTeam team;
    private String name;
    private int age;
    private int number;
    private Position position;
    private boolean goalkeeper;
    private int goalsScored;
    private int saves;

public FootballPlayer() {
    }
    public FootballTeam getTeam() {
        return team;
    }

    public void setTeam(FootballTeam team) {
        if (this.team == team) {
            return;
        }
        FootballTeam previousTeam = this.team;
        this.team = team;
        if (previousTeam != null) {
            previousTeam.removePlayer(this);
        }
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
        if (position != Position.DEFENSE) {
            this.goalkeeper = false;
        }
    }

    public boolean isGoalkeeper() {
        return goalkeeper;
    }

    public void setGoalkeeper(boolean goalkeeper) {
        if (this.position == Position.DEFENSE) {
            this.goalkeeper = goalkeeper;
        } else {
            this.goalkeeper = false;
        }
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
        if (this.goalkeeper) {
            saves++;
        }
    }
}

 class FootballTeam {
    private List<FootballPlayer> startingEleven = new ArrayList<>();
    private List<FootballPlayer> spareTeam = new ArrayList<>();

public FootballTeam() {
    }
    public List<FootballPlayer> getStartingEleven() {
        return startingEleven;
    }

    public void setStartingEleven(List<FootballPlayer> startingEleven) {
        this.startingEleven = startingEleven;
    }

    public List<FootballPlayer> getSpareTeam() {
        return spareTeam;
    }

    public void setSpareTeam(List<FootballPlayer> spareTeam) {
        this.spareTeam = spareTeam;
    }

    public void addPlayerToStartingEleven(FootballPlayer player) {
        if (player.getTeam() != this) {
            player.setTeam(this);
        }
        if (spareTeam.contains(player)) {
            spareTeam.remove(player);
        }
        if (!startingEleven.contains(player)) {
            startingEleven.add(player);
        }
    }

    public void addPlayerToSpareTeam(FootballPlayer player) {
        if (player.getTeam() != this) {
            player.setTeam(this);
        }
        if (startingEleven.contains(player)) {
            startingEleven.remove(player);
        }
        if (!spareTeam.contains(player)) {
            spareTeam.add(player);
        }
    }

    public void removePlayer(FootballPlayer player) {
        startingEleven.remove(player);
        spareTeam.remove(player);
    }

    private List<FootballPlayer> getAllPlayers() {
        List<FootballPlayer> allPlayers = new ArrayList<>();
        allPlayers.addAll(startingEleven);
        allPlayers.addAll(spareTeam);
        return allPlayers;
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * Only forwards (strikers) in the starting eleven are considered.
     * @return Total goals scored by forwards in the starting eleven.
     */
    public int calculateTotalGoalsByStartingForwards() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }

    /**
     * Find the midfielder player with the highest number within all players of the football team.
     * @return Midfielder with highest number; null if no midfielders exist.
     */
    public FootballPlayer findMidfielderWithHighestNumber() {
        FootballPlayer highestMidfielder = null;
        int maxNumber = -1;
        for (FootballPlayer player : getAllPlayers()) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > maxNumber) {
                    maxNumber = player.getNumber();
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Compute the average age of players in the spare team.
     * @return Average age as a float; 0.0 if spare team is empty.
     */
    public float calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0f;
        }
        int totalAge = 0;
        for (FootballPlayer player : spareTeam) {
            totalAge += player.getAge();
        }
        return (float) totalAge / spareTeam.size();
    }

    /**
     * Count the total saves made by all goalkeepers in the team.
     * @return Total saves by goalkeepers; 0 if none.
     */
    public int countTotalSavesByGoalkeepers() {
        int total = 0;
        for (FootballPlayer player : getAllPlayers()) {
            if (player.isGoalkeeper()) {
                total += player.getSaves();
            }
        }
        return total;
    }

    /**
     * Calculate total goal-scoring announcements by all forwards in the team.
     * @return Total goals scored by forwards; 0 if none.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int total = 0;
        for (FootballPlayer player : getAllPlayers()) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsScored();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-30 22:04:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
