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
    private int goalScoringAnnouncements;
    private int goalSavingAnnouncements;

public Player() {
        this.goalScoringAnnouncements = 0;
        this.goalSavingAnnouncements = 0;
    }
    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.goalScoringAnnouncements = 0;
        this.goalSavingAnnouncements = 0;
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

    public int getGoalScoringAnnouncements() {
        return goalScoringAnnouncements;
    }

    public void setGoalScoringAnnouncements(int goalScoringAnnouncements) {
        this.goalScoringAnnouncements = goalScoringAnnouncements;
    }

    public int getGoalSavingAnnouncements() {
        return goalSavingAnnouncements;
    }

    public void setGoalSavingAnnouncements(int goalSavingAnnouncements) {
        this.goalSavingAnnouncements = goalSavingAnnouncements;
    }
}

import java.util.ArrayList;
import java.util.List;

 class FootballTeam {
    private List<Player> allPlayers;
    private List<Player> startingEleven;
    private List<Player> spareTeam;

    public FootballTeam() {
        this.allPlayers = new ArrayList<>();
        this.startingEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    public List<Player> getAllPlayers() {
        return allPlayers;
    }

    public void setAllPlayers(List<Player> allPlayers) {
        this.allPlayers = allPlayers;
    }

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

    public void addPlayer(Player p) {
        this.allPlayers.add(p);
    }

    public void addToStartingEleven(Player p) {
        this.startingEleven.add(p);
    }

    public void addToSpareTeam(Player p) {
        this.spareTeam.add(p);
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * Only forwards are considered.
     * @return The total number of announcements.
     */
    public int calculateStartingElevenGoalAnnouncements() {
        int total = 0;
        for (Player p : startingEleven) {
            if (p.getPosition() == Position.FORWARD) {
                total += p.getGoalScoringAnnouncements();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder with the highest number in the team.
     * @return The midfielder with the highest number, or null if none.
     */
    public Player findHighestNumberedMidfielder() {
        Player highest = null;
        int highestNumber = -1;
        for (Player p : allPlayers) {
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
     * @return The average age, or 0.0 if the spare team is empty.
     */
    public double calculateSpareTeamAverageAge() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Player p : spareTeam) {
            sum += p.getAge();
        }
        return sum / spareTeam.size();
    }

    /**
     * Count the total number of goal-saving announcements by all goalkeepers.
     * @return The total number of saves announced.
     */
    public int countGoalkeeperSaves() {
        int total = 0;
        for (Player p : allPlayers) {
            if (p.getPosition() == Position.GOALKEEPER) {
                total += p.getGoalSavingAnnouncements();
            }
        }
        return total;
    }

    /**
     * Calculate the total number of goal-scoring announcements by all forwards in the team.
     * @return The total number of announcements.
     */
    public int calculateTotalForwardAnnouncements() {
        int total = 0;
        for (Player p : allPlayers) {
            if (p.getPosition() == Position.FORWARD) {
                total += p.getGoalScoringAnnouncements();
            }
        }
        return total;
    }

    public void playerScoresGoal(Player p) {
        if (p.getPosition() == Position.FORWARD) {
            p.setGoalScoringAnnouncements(p.getGoalScoringAnnouncements() + 1);
        }
    }

    public void playerSavesGoal(Player p) {
        if (p.getPosition() == Position.GOALKEEPER) {
            p.setGoalSavingAnnouncements(p.getGoalSavingAnnouncements() + 1);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:38:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample4\src\FJC.java:74: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample4\src\FJC.java:75: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
2 个错误
=== END COMPILE LOG ===*/
