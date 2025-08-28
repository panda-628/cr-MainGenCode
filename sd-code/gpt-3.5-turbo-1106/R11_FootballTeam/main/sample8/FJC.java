/**
 * The FootballPlayer class represents a football player with team, name, age, and number information.
 */
 class FootballPlayer {
    private String team;
    private String name;
    private int age;
    private int number;
    private String position;

    // Getters and Setters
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
 * The FootballTeam class represents a football team with a list of football players.
 */
 class FootballTeam {
    private List<FootballPlayer> players;

    // Getters and Setters
public FootballTeam() {
    }
    public List<FootballPlayer> getPlayers() {
        return players;
    }

    public void setPlayers(List<FootballPlayer> players) {
        this.players = players;
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of a given football team.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncements() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equalsIgnoreCase("forward")) {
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
        FootballPlayer highestMidfielder = null;
        int highestNumber = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equalsIgnoreCase("midfield")) {
                if (player.getNumber() > highestNumber) {
                    highestMidfielder = player;
                    highestNumber = player.getNumber();
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate average age of spare team players.
     * @return The average age of players in the spare team as a floating-point number.
     */
    public double calculateAverageAgeOfSpareTeamPlayers() {
        int totalAge = 0;
        int count = 0;
        for (FootballPlayer player : players) {
            if (!player.getPosition().equalsIgnoreCase("starting eleven")) {
                totalAge += player.getAge();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        } else {
            return (double) totalAge / count;
        }
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements made by goalkeepers.
     */
    public int countGoalSavingAnnouncementsByGoalkeepers() {
        int totalAnnouncements = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition().equalsIgnoreCase("goalkeeper")) {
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
            if (player.getPosition().equalsIgnoreCase("forward")) {
                totalAnnouncements++;
            }
        }
        return totalAnnouncements;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:57: 错误: 找不到符号
    private List<FootballPlayer> players;
            ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:60: 错误: 找不到符号
    public List<FootballPlayer> getPlayers() {
           ^
  符号:   类 List
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:64: 错误: 找不到符号
    public void setPlayers(List<FootballPlayer> players) {
                           ^
  符号:   类 List
  位置: 类 FootballTeam
3 个错误
=== END COMPILE LOG ===*/
