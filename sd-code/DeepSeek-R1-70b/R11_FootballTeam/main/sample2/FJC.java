import java.util.ArrayList;
import java.util.List;

 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private boolean isGoalkeeper;
    private int goalAnnouncements;
    private int saveAnnouncements;

public Player() {
        this.isGoalkeeper = false;
        this.goalAnnouncements = 0;
        this.saveAnnouncements = 0;
    }
    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.isGoalkeeper = false;
        this.goalAnnouncements = 0;
        this.saveAnnouncements = 0;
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

    public int getGoalAnnouncements() {
        return goalAnnouncements;
    }

    public void setGoalAnnouncements(int goalAnnouncements) {
        this.goalAnnouncements = goalAnnouncements;
    }

    public int getSaveAnnouncements() {
        return saveAnnouncements;
    }

    public void setSaveAnnouncements(int saveAnnouncements) {
        this.saveAnnouncements = saveAnnouncements;
    }
}

 class Team {
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    public Team() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    public void addStartingPlayer(Player p) {
        startingEleven.add(p);
    }

    public void addSparePlayer(Player p) {
        spareTeam.add(p);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * Only forward players are considered.
     * @return The total number of goal announcements by the starting eleven forwards.
     */
    public int countStartingElevenGoalAnnouncements() {
        int total = 0;
        for (Player p : startingEleven) {
            if (p.getPosition() == Position.FORWARD) {
                total += p.getGoalAnnouncements();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder with the highest number within all players of the team.
     * @return The midfielder player with the highest number, or null if no midfielders are found.
     */
    public Player findHighestNumberMidfielder() {
        Player highest = null;
        int highestNumber = -1;
        for (Player p : startingEleven) {
            if (p.getPosition() == Position.MIDFIELD) {
                if (p.getNumber() > highestNumber) {
                    highestNumber = p.getNumber();
                    highest = p;
                }
            }
        }
        for (Player p : spareTeam) {
            if (p.getPosition() == Position.MIDFIELD) {
                if (p.getNumber() > highestNumber) {
                    highestNumber = p.getNumber();
                    highest = p;
                }
            }
        }
        return highest;
    }

    /**
     * Calculate the average age of the spare team players.
     * @return The average age as a floating-point number. Returns 0.0 if the spare team is empty.
     */
    public double calculateSpareTeamAverageAge() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double totalAge = 0;
        for (Player p : spareTeam) {
            totalAge += p.getAge();
        }
        return totalAge / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of save announcements. Returns 0 if no goalkeepers or no announcements.
     */
    public int countGoalkeeperSaveAnnouncements() {
        int total = 0;
        for (Player p : startingEleven) {
            if (p.getPosition() == Position.DEFENSE && p.isGoalkeeper()) {
                total += p.getSaveAnnouncements();
            }
        }
        for (Player p : spareTeam) {
            if (p.getPosition() == Position.DEFENSE && p.isGoalkeeper()) {
                total += p.getSaveAnnouncements();
            }
        }
        return total;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements. Returns 0 if no forwards or no announcements.
     */
    public int countAllForwardAnnouncements() {
        int total = 0;
        for (Player p : startingEleven) {
            if (p.getPosition() == Position.FORWARD) {
                total += p.getGoalAnnouncements();
            }
        }
        for (Player p : spareTeam) {
            if (p.getPosition() == Position.FORWARD) {
                total += p.getGoalAnnouncements();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:52:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
