 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENDER,
    GOALKEEPER
}

 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private Team team;
    private int goalsAnnounced;
    private int savesAnnounced;

public Player() {
        this.goalsAnnounced = 0;
        this.savesAnnounced = 0;
    }
    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.goalsAnnounced = 0;
        this.savesAnnounced = 0;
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

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public int getGoalsAnnounced() {
        return goalsAnnounced;
    }

    public void setGoalsAnnounced(int goalsAnnounced) {
        this.goalsAnnounced = goalsAnnounced;
    }

    public int getSavesAnnounced() {
        return savesAnnounced;
    }

    public void setSavesAnnounced(int savesAnnounced) {
        this.savesAnnounced = savesAnnounced;
    }
}

import java.util.ArrayList;
import java.util.List;

 class Team {
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    public Team() {
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    public void addToStartingEleven(Player player) {
        this.startingEleven.add(player);
        player.setTeam(this);
    }

    public void addToSpareTeam(Player player) {
        this.spareTeam.add(player);
        player.setTeam(this);
    }

    private List<Player> getAllPlayers() {
        List<Player> all = new ArrayList<>();
        all.addAll(startingEleven);
        all.addAll(spareTeam);
        return all;
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven forwards.
     * @return The total number of goal announcements by starting forwards.
     */
    public int countStartingForwardGoals() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsAnnounced();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder with the highest number in the team.
     * @return The midfielder with the highest number, or null if none exist.
     */
    public Player findHighestNumberedMidfielder() {
        Player highest = null;
        int highestNumber = -1;
        for (Player player : getAllPlayers()) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > highestNumber) {
                    highestNumber = player.getNumber();
                    highest = player;
                }
            }
        }
        return highest;
    }

    /**
     * Compute the average age of the spare team players.
     * @return The average age as a floating-point number. Returns 0.0 if the spare team is empty.
     */
    public double calculateSpareTeamAverageAge() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Player player : spareTeam) {
            sum += player.getAge();
        }
        return sum / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by goalkeepers.
     * @return The total number of saves announced by goalkeepers.
     */
    public int countGoalkeeperSaves() {
        int total = 0;
        for (Player player : getAllPlayers()) {
            if (player.getPosition() == Position.GOALKEEPER) {
                total += player.getSavesAnnounced();
            }
        }
        return total;
    }

    /**
     * Calculate the total number of announcements made by all forwards in the team.
     * @return The total number of goal announcements by all forwards.
     */
    public int countAllForwardAnnouncements() {
        int total = 0;
        for (Player player : getAllPlayers()) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalsAnnounced();
            }
        }
        return total;
    }

    public List<Player> getStartingEleven() {
        return startingEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:36:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample3\src\FJC.java:83: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample3\src\FJC.java:84: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
2 个错误
=== END COMPILE LOG ===*/
