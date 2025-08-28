/**
 * Represents a football player.
 */
 class FootballPlayer {
    private String name;
    private int age;
    private String position;
    private int number;

    // Getter and setter methods
public FootballPlayer() {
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}

/**
 * Represents a football team.
 */
 class FootballTeam {
    private List<FootballPlayer> players;

    // Getter and setter methods
public FootballTeam() {
    }
    public List<FootballPlayer> getPlayers() {
        return players;
    }

    public void setPlayers(List<FootballPlayer> players) {
        this.players = players;
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of the team.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateGoalScoringAnnouncements() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players.subList(0, 11)) {
            if (player.getPosition().equals("forward")) {
                totalAnnouncements++;
            }
        }
        return totalAnnouncements;
    }

    /**
     * Identify midfielder with highest number.
     * @return The midfielder player with the highest number, or null if no midfielders found.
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
     * @return The average age of players in the spare team.
     */
    public float calculateAverageAgeOfSpareTeamPlayers() {
        List<FootballPlayer> spareTeam = players.subList(11, players.size());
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
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements made by goalkeepers.
     */
    public int countGoalSavingAnnouncementsByGoalkeepers() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("goalkeeper")) {
                totalAnnouncements++;
            }
        }
        return totalAnnouncements;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("forward")) {
                totalAnnouncements++;
            }
        }
        return totalAnnouncements;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample5\src\FJC.java:48: 错误: 找不到符号
    private List<FootballPlayer> players;
            ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample5\src\FJC.java:51: 错误: 找不到符号
    public List<FootballPlayer> getPlayers() {
           ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample5\src\FJC.java:55: 错误: 找不到符号
    public void setPlayers(List<FootballPlayer> players) {
                           ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample5\src\FJC.java:94: 错误: 找不到符号
        List<FootballPlayer> spareTeam = players.subList(11, players.size());
        ^
  符号:   类 List
  位置: 类 FootballTeam
4 个错误
=== END COMPILE LOG ===*/
