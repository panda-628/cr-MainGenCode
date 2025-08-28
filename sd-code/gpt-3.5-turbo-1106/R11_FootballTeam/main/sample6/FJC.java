/**
 * FootballPlayer class represents a football player with team, name, age, and number information.
 */
 class FootballPlayer {
    private String team;
    private String name;
    private int age;
    private int number;
    private String position;

    // Getter and setter methods
public FootballPlayer() {
    }
    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}

/**
 * FootballTeam class represents a football team with a list of football players.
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
    public int calculateTotalGoalScoringAnnouncements() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("forward")) {
                totalAnnouncements += 1;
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
        int highestNumber = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("midfield")) {
                if (player.getNumber() > highestNumber) {
                    highestNumber = player.getNumber();
                    highestNumberMidfielder = player;
                }
            }
        }
        return highestNumberMidfielder;
    }

    /**
     * Calculate average age of spare team players.
     * @return The average age of spare team players as a floating-point number.
     */
    public double calculateAverageAgeOfSpareTeamPlayers() {
        int totalAge = 0;
        int count = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("spare")) {
                totalAge += player.getAge();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return (double) totalAge / count;
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements made by goalkeepers.
     */
    public int countGoalSavingAnnouncementsByGoalkeepers() {
        int savingAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("goalkeeper")) {
                savingAnnouncements += 1;
            }
        }
        return savingAnnouncements;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards.
     */
    public int calculateTotalAnnouncementsByForwards() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equals("forward")) {
                totalAnnouncements += 1;
            }
        }
        return totalAnnouncements;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample6\src\FJC.java:57: 错误: 找不到符号
    private List<FootballPlayer> players;
            ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample6\src\FJC.java:60: 错误: 找不到符号
    public List<FootballPlayer> getPlayers() {
           ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample6\src\FJC.java:64: 错误: 找不到符号
    public void setPlayers(List<FootballPlayer> players) {
                           ^
  符号:   类 List
  位置: 类 FootballTeam
3 个错误
=== END COMPILE LOG ===*/
