/**
 * Represents a football player
 */
 class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;
    private Team team;

    // Getter and setter methods for all private properties

    /**
     * Announce the goal scored by the player
     * @return The announcement message
     */
public FootballPlayer() {
    }
    public String scoreGoal() {
        if (this.position == Position.FORWARD) {
            return "Goal scored by " + this.number + " - " + this.name;
        } else {
            return "";
        }
    }

    /**
     * Announce the goal saved by the player
     * @return The announcement message
     */
    public String saveGoal() {
        if (this.position == Position.GOALKEEPER) {
            return "Goal saved by " + this.number + " - " + this.name;
        } else {
            return "";
        }
    }
}

/**
 * Represents the position of a football player
 */
 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

/**
 * Represents a football team
 */
 class FootballTeam {
    private List<FootballPlayer> players;

    // Getter and setter methods for the list of players

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players
     * @return The total number of goal-scoring announcements
     */
public FootballTeam() {
    }
    public int calculateTotalGoalAnnouncements() {
        int totalGoals = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.FORWARD) {
                totalGoals++;
            }
        }
        return totalGoals;
    }

    /**
     * Identify midfielder with highest number
     * @return The midfielder player with the highest number
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        FootballPlayer highestMidfielder = null;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate average age of spare team players
     * @return The average age of spare team players
     */
    public double calculateAverageAgeOfSpareTeam() {
        List<FootballPlayer> spareTeam = new ArrayList<>();
        for (FootballPlayer player : players) {
            if (player.getPosition() != Position.FORWARD) {
                spareTeam.add(player);
            }
        }
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        for (FootballPlayer player : spareTeam) {
            totalAge += player.getAge();
        }
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team
     * @return The number of goal-saving announcements
     */
    public int countGoalSavingAnnouncements() {
        int totalSaves = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.GOALKEEPER) {
                totalSaves++;
            }
        }
        return totalSaves;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team
     * @return The total number of announcements made by forwards
     */
    public int calculateTotalForwardAnnouncements() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements++;
            }
        }
        return totalAnnouncements;
    }
}

/**
 * Represents a football team
 */
 class Team {
    private String name;

    // Getter and setter methods for the team name
public Team() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:52: 错误: 找不到符号
    private List<FootballPlayer> players;
            ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:63: 错误: 找不到符号
            if (player.getPosition() == Position.FORWARD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:77: 错误: 找不到符号
            if (player.getPosition() == Position.MIDFIELD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:78: 错误: 找不到符号
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                                                       ^
  符号:   方法 getNumber()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:78: 错误: 找不到符号
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                                                                                       ^
  符号:   方法 getNumber()
  位置: 类型为FootballPlayer的变量 highestMidfielder
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:91: 错误: 找不到符号
        List<FootballPlayer> spareTeam = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:91: 错误: 找不到符号
        List<FootballPlayer> spareTeam = new ArrayList<>();
                                             ^
  符号:   类 ArrayList
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:93: 错误: 找不到符号
            if (player.getPosition() != Position.FORWARD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:102: 错误: 找不到符号
            totalAge += player.getAge();
                              ^
  符号:   方法 getAge()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:114: 错误: 找不到符号
            if (player.getPosition() == Position.GOALKEEPER) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:128: 错误: 找不到符号
            if (player.getPosition() == Position.FORWARD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为FootballPlayer的变量 player
11 个错误
=== END COMPILE LOG ===*/
