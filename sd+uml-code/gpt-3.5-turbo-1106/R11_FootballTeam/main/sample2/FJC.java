import java.util.List;

/**
 * Represents a football team with players and announcements.
 */
 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of a given football team.
     * @return Total number of goal-scoring announcements
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int totalGoals = 0;
        for (Player player : firstEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalGoals += player.getGoalsScored();
            }
        }
        return totalGoals;
    }

    /**
     * Find the midfielder player with the highest number within all players of a football team.
     * @return Player with the highest number in the midfield. Null if no midfielders found.
     */
    public Player findMidfielderWithHighestNumber() {
        Player midfielderWithHighestNumber = null;
        int maxNumber = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > maxNumber) {
                    maxNumber = player.getNumber();
                    midfielderWithHighestNumber = player;
                }
            }
        }
        return midfielderWithHighestNumber;
    }

    /**
     * Compute the average age of players in the spare team of a football team.
     * @return The average age of spare team players as a floating-point number. 0.0 if the reserve team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        for (Player player : spareTeam) {
            totalAge += player.getAge();
        }
        return (double) totalAge / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements made by goalkeepers. 0 if no such announcements exist.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int goalSaves = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                goalSaves++;
            }
        }
        return goalSaves;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards. 0 if there are no forwards or no announcements.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int totalAnnouncements = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getPlayer().getPosition() == Position.FORWARD) {
                totalAnnouncements++;
            }
        }
        return totalAnnouncements;
    }

    // Other getter and setter methods for private fields
}

/**
 * Represents a football player with team, name, age, number, and position information.
 */
 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalsScored;

    // Getter and setter methods for all private fields

    public int getGoalsScored() {
        return goalsScored;
    }

    public void setGoalsScored(int goalsScored) {
        this.goalsScored = goalsScored;
    }
}

/**
 * Represents the type of player position in football.
 */
 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

/**
 * Represents the type of announcement in football.
 */
 enum AnnouncementType {
    SCORE,
    SAVE
}

/**
 * Represents an announcement in football with time, type, and player information.
 */
 class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    // Getter and setter methods for all private fields
}
/*=== COMPILE LOG ===
2025-06-29 03:42:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample2\src\FJC.java:133: 错误: 找不到符号
    private Date time;
            ^
  符号:   类 Date
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample2\src\FJC.java:19: 错误: 找不到符号
            if (player.getPosition() == Position.FORWARD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample2\src\FJC.java:34: 错误: 找不到符号
            if (player.getPosition() == Position.MIDFIELD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample2\src\FJC.java:35: 错误: 找不到符号
                if (player.getNumber() > maxNumber) {
                          ^
  符号:   方法 getNumber()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample2\src\FJC.java:36: 错误: 找不到符号
                    maxNumber = player.getNumber();
                                      ^
  符号:   方法 getNumber()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample2\src\FJC.java:54: 错误: 找不到符号
            totalAge += player.getAge();
                              ^
  符号:   方法 getAge()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample2\src\FJC.java:66: 错误: 找不到符号
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                            ^
  符号:   方法 getType()
  位置: 类型为Announcement的变量 announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample2\src\FJC.java:66: 错误: 找不到符号
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                                                                               ^
  符号:   方法 getPlayer()
  位置: 类型为Announcement的变量 announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample2\src\FJC.java:80: 错误: 找不到符号
            if (announcement.getPlayer().getPosition() == Position.FORWARD) {
                            ^
  符号:   方法 getPlayer()
  位置: 类型为Announcement的变量 announcement
9 个错误
=== END COMPILE LOG ===*/
