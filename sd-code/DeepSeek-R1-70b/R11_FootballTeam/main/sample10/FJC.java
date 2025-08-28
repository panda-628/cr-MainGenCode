import java.util.ArrayList;
import java.util.List;

 class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;
    private boolean isGoalkeeper;
    private int goalAnnouncements;
    private int saveAnnouncements;

 enum Position {
        FORWARD, MIDFIELD, DEFENSE
    }

    // Constructor
public FootballPlayer() {
        this.goalAnnouncements = 0;
        this.saveAnnouncements = 0;
    }
    public FootballPlayer(String name, int age, int number, Position position, boolean isGoalkeeper) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.isGoalkeeper = isGoalkeeper;
        this.goalAnnouncements = 0;
        this.saveAnnouncements = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }

    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }

    public boolean isGoalkeeper() { return isGoalkeeper; }
    public void setGoalkeeper(boolean goalkeeper) { isGoalkeeper = goalkeeper; }

    public int getGoalAnnouncements() { return goalAnnouncements; }
    public void setGoalAnnouncements(int goalAnnouncements) { this.goalAnnouncements = goalAnnouncements; }

    public int getSaveAnnouncements() { return saveAnnouncements; }
    public void setSaveAnnouncements(int saveAnnouncements) { this.saveAnnouncements = saveAnnouncements; }

    public void announceGoal() {
        if (this.position == Position.FORWARD) {
            this.goalAnnouncements++;
        }
    }

    public void announceSave() {
        if (this.position == Position.DEFENSE && this.isGoalkeeper) {
            this.saveAnnouncements++;
        }
    }
}

 class FootballTeam {
    private List<FootballPlayer> startingEleven;
    private List<FootballPlayer> spareTeam;

    public FootballTeam() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    // Getters and Setters
    public List<FootballPlayer> getStartingEleven() { return startingEleven; }
    public void setStartingEleven(List<FootballPlayer> startingEleven) { this.startingEleven = startingEleven; }

    public List<FootballPlayer> getSpareTeam() { return spareTeam; }
    public void setSpareTeam(List<FootballPlayer> spareTeam) { this.spareTeam = spareTeam; }

    // Computational Methods

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven forwards.
     * @return The total number of announcements.
     */
    public int countStartingElevenForwardGoalAnnouncements() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == FootballPlayer.Position.FORWARD) {
                total += player.getGoalAnnouncements();
            }
        }
        return total;
    }

    /**
     * Find the midfielder with the highest number within the team.
     * @return The midfielder with the highest number, or null if none found.
     */
    public FootballPlayer findHighestNumberMidfielder() {
        FootballPlayer highest = null;
        int highestNumber = -1;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == FootballPlayer.Position.MIDFIELD) {
                if (player.getNumber() > highestNumber) {
                    highestNumber = player.getNumber();
                    highest = player;
                }
            }
        }
        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == FootballPlayer.Position.MIDFIELD) {
                if (player.getNumber() > highestNumber) {
                    highestNumber = player.getNumber();
                    highest = player;
                }
            }
        }
        return highest;
    }

    /**
     * Calculate the average age of the spare team players.
     * @return The average age, or 0.0 if the spare team is empty.
     */
    public double calculateSpareTeamAverageAge() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (FootballPlayer player : spareTeam) {
            sum += player.getAge();
        }
        return sum / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers in the team.
     * @return The total number of announcements.
     */
    public int countGoalkeeperSaveAnnouncements() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == FootballPlayer.Position.DEFENSE && player.isGoalkeeper()) {
                total += player.getSaveAnnouncements();
            }
        }
        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == FootballPlayer.Position.DEFENSE && player.isGoalkeeper()) {
                total += player.getSaveAnnouncements();
            }
        }
        return total;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements.
     */
    public int countAllForwardsGoalAnnouncements() {
        int total = 0;
        for (FootballPlayer player : startingEleven) {
            if (player.getPosition() == FootballPlayer.Position.FORWARD) {
                total += player.getGoalAnnouncements();
            }
        }
        for (FootballPlayer player : spareTeam) {
            if (player.getPosition() == FootballPlayer.Position.FORWARD) {
                total += player.getGoalAnnouncements();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:53:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
