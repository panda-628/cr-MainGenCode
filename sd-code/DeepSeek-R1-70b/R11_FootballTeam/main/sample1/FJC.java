 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

 class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalsScored;
    private int savesMade;

public FootballPlayer() {
        this.goalsScored = 0;
        this.savesMade = 0;
    }
    public FootballPlayer(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.goalsScored = 0;
        this.savesMade = 0;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public int getNumber() { return number; }
    public Position getPosition() { return position; }
    public int getGoalsScored() { return goalsScored; }
    public int getSavesMade() { return savesMade; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setNumber(int number) { this.number = number; }
    public void setPosition(Position position) { this.position = position; }
    public void setGoalsScored(int goalsScored) { this.goalsScored = goalsScored; }
    public void setSavesMade(int savesMade) { this.savesMade = savesMade; }

    public void scoreGoal() {
        this.goalsScored++;
    }

    public void makeSave() {
        this.savesMade++;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FootballPlayer that = (FootballPlayer) o;
        return this.number == that.number;
    }

    @Override
    public int hashCode() {
        return this.number;
    }
}

import java.util.ArrayList;
import java.util.List;

 class FootballTeam {
    private List<FootballPlayer> firstEleven;
    private List<FootballPlayer> spareTeam;

    public FootballTeam() {
        this.firstEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
    }

    public List<FootballPlayer> getFirstEleven() { return firstEleven; }
    public List<FootballPlayer> getSpareTeam() { return spareTeam; }

    public void addToFirstEleven(FootballPlayer p) {
        if (!firstEleven.contains(p)) {
            firstEleven.add(p);
        }
        if (spareTeam.contains(p)) {
            spareTeam.remove(p);
        }
    }

    public void addToSpareTeam(FootballPlayer p) {
        if (!spareTeam.contains(p)) {
            spareTeam.add(p);
        }
        if (firstEleven.contains(p)) {
            firstEleven.remove(p);
        }
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * Only forwards are considered.
     * @return The total number of goal announcements by the starting eleven forwards.
     */
    public int calculateStartingElevenGoalAnnouncements() {
        int total = 0;
        for (FootballPlayer p : firstEleven) {
            if (p.getPosition() == Position.FORWARD) {
                total += p.getGoalsScored();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder with the highest number in the team.
     * @return The midfielder with the highest number, or null if none.
     */
    public FootballPlayer findMidfielderWithHighestNumber() {
        FootballPlayer highest = null;
        int maxNumber = -1;
        for (FootballPlayer p : firstEleven) {
            if (p.getPosition() == Position.MIDFIELD) {
                if (p.getNumber() > maxNumber) {
                    maxNumber = p.getNumber();
                    highest = p;
                }
            }
        }
        for (FootballPlayer p : spareTeam) {
            if (p.getPosition() == Position.MIDFIELD) {
                if (p.getNumber() > maxNumber) {
                    maxNumber = p.getNumber();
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
        for (FootballPlayer p : spareTeam) {
            sum += p.getAge();
        }
        return sum / spareTeam.size();
    }

    /**
     * Count the total number of goal-saving announcements made by goalkeepers.
     * @return The total number of saves made by all goalkeepers.
     */
    public int countGoalkeeperSavesAnnouncements() {
        int total = 0;
        for (FootballPlayer p : firstEleven) {
            if (p.getPosition() == Position.GOALKEEPER) {
                total += p.getSavesMade();
            }
        }
        for (FootballPlayer p : spareTeam) {
            if (p.getPosition() == Position.GOALKEEPER) {
                total += p.getSavesMade();
            }
        }
        return total;
    }

    /**
     * Count the total number of announcements made by all forwards in the team.
     * @return The total number of goals scored by all forwards.
     */
    public int countForwardAnnouncements() {
        int total = 0;
        for (FootballPlayer p : firstEleven) {
            if (p.getPosition() == Position.FORWARD) {
                total += p.getGoalsScored();
            }
        }
        for (FootballPlayer p : spareTeam) {
            if (p.getPosition() == Position.FORWARD) {
                total += p.getGoalsScored();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:39:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample1\src\FJC.java:63: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample1\src\FJC.java:64: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
2 个错误
=== END COMPILE LOG ===*/
