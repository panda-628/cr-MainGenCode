/**
 * The FootballPlayer class represents a football player with team, name, age, and number information.
 */
 class FootballPlayer {
    private String team;
    private String name;
    private int age;
    private int number;
    private String position;

    // Getter and setter methods for all private properties

    /**
     * Get the team of the football player.
     * @return The team of the football player.
     */
public FootballPlayer() {
    }
    public String getTeam() {
        return team;
    }

    /**
     * Set the team of the football player.
     * @param team The team of the football player.
     */
    public void setTeam(String team) {
        this.team = team;
    }

    // Other getter and setter methods for name, age, number, and position

    /**
     * Announce the goal scored by the forward player.
     * @return A message announcing the goal scored by the forward player.
     */
    public String scoreGoal() {
        if (this.position.equals("forward")) {
            return "Goal scored by player " + this.number + " - " + this.name;
        }
        return "";
    }

    /**
     * Announce the goal saved by the goalkeeper.
     * @return A message announcing the goal saved by the goalkeeper.
     */
    public String saveGoal() {
        if (this.position.equals("goalkeeper")) {
            return "Goal saved by player " + this.number + " - " + this.name;
        }
        return "";
    }
}


/**
 * The FootballTeam class represents a football team with a list of FootballPlayer objects.
 */
 class FootballTeam {
    private List<FootballPlayer> players;

    // Getter and setter methods for the list of players

    /**
     * Get the list of football players in the team.
     * @return The list of football players in the team.
     */
public FootballTeam() {
    }
    public List<FootballPlayer> getPlayers() {
        return players;
    }

    /**
     * Set the list of football players in the team.
     * @param players The list of football players in the team.
     */
    public void setPlayers(List<FootballPlayer> players) {
        this.players = players;
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of the team.
     * @return The total number of goal-scoring announcements for the starting eleven players.
     */
    public int calculateGoalScoringAnnouncements() {
        int count = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("forward")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Identify midfielder with highest number.
     * @return The midfielder player with the highest number within the team.
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        FootballPlayer highestNumberMidfielder = null;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("midfield")) {
                if (highestNumberMidfielder == null || player.getNumber() > highestNumberMidfielder.getNumber()) {
                    highestNumberMidfielder = player;
                }
            }
        }
        return highestNumberMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age of players in the spare team as a floating-point number.
     */
    public double calculateAverageAgeOfSpareTeamPlayers() {
        List<FootballPlayer> spareTeamPlayers = new ArrayList<>();
        for (FootballPlayer player : players) {
            if (!player.getPosition().equals("starting eleven")) {
                spareTeamPlayers.add(player);
            }
        }
        if (spareTeamPlayers.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        for (FootballPlayer player : spareTeamPlayers) {
            totalAge += player.getAge();
        }
        return (double) totalAge / spareTeamPlayers.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements made by all goalkeepers on the team.
     */
    public int countGoalSavingAnnouncementsByGoalkeepers() {
        int count = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("goalkeeper")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by all forwards on the team.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int count = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("forward")) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:59: 错误: 找不到符号
    private List<FootballPlayer> players;
            ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:67: 错误: 找不到符号
    public List<FootballPlayer> getPlayers() {
           ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:75: 错误: 找不到符号
    public void setPlayers(List<FootballPlayer> players) {
                           ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:86: 错误: 找不到符号
            if (player.getPosition().equals("forward")) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:100: 错误: 找不到符号
            if (player.getPosition().equals("midfield")) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:101: 错误: 找不到符号
                if (highestNumberMidfielder == null || player.getNumber() > highestNumberMidfielder.getNumber()) {
                                                             ^
  符号:   方法 getNumber()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:101: 错误: 找不到符号
                if (highestNumberMidfielder == null || player.getNumber() > highestNumberMidfielder.getNumber()) {
                                                                                                   ^
  符号:   方法 getNumber()
  位置: 类型为FootballPlayer的变量 highestNumberMidfielder
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:114: 错误: 找不到符号
        List<FootballPlayer> spareTeamPlayers = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:114: 错误: 找不到符号
        List<FootballPlayer> spareTeamPlayers = new ArrayList<>();
                                                    ^
  符号:   类 ArrayList
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:116: 错误: 找不到符号
            if (!player.getPosition().equals("starting eleven")) {
                       ^
  符号:   方法 getPosition()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:125: 错误: 找不到符号
            totalAge += player.getAge();
                              ^
  符号:   方法 getAge()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:137: 错误: 找不到符号
            if (player.getPosition().equals("goalkeeper")) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为FootballPlayer的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample10\src\FJC.java:151: 错误: 找不到符号
            if (player.getPosition().equals("forward")) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为FootballPlayer的变量 player
13 个错误
=== END COMPILE LOG ===*/
