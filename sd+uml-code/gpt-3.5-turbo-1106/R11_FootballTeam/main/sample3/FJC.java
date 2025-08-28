import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    // Getter and setter methods for all private fields

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of a given football team.
     * @return Total number of goal-scoring announcements
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int totalGoalScoringAnnouncements = 0;
        for (Player player : firstEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalGoalScoringAnnouncements += player.getGoalScoringAnnouncements();
            }
        }
        return totalGoalScoringAnnouncements;
    }

    /**
     * Identify midfielder with highest number.
     * @return Player with the highest number among midfielders, or null if no midfielders found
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
     * Calculate average age of spare team players.
     * @return Average age of spare team players as a floating-point number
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
     * @return Number of goal-saving announcements made by goalkeepers
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int goalSavingAnnouncements = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                goalSavingAnnouncements++;
            }
        }
        return goalSavingAnnouncements;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return Total number of announcements made by forwards
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int totalForwardAnnouncements = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getPlayer().getPosition() == Position.FORWARD) {
                totalForwardAnnouncements++;
            }
        }
        return totalForwardAnnouncements;
    }
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private int goalScoringAnnouncements;

    // Getter and setter methods for all private fields

    public int getGoalScoringAnnouncements() {
        return goalScoringAnnouncements;
    }

    public void setGoalScoringAnnouncements(int goalScoringAnnouncements) {
        this.goalScoringAnnouncements = goalScoringAnnouncements;
    }
}

enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    // Getter and setter methods for all private fields
}

enum AnnouncementType {
    SCORE,
    SAVE
}
/*=== COMPILE LOG ===
2025-06-29 03:42:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample3\src\FJC.java:20: 错误: 找不到符号
            if (player.getPosition() == Position.FORWARD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample3\src\FJC.java:35: 错误: 找不到符号
            if (player.getPosition() == Position.MIDFIELD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample3\src\FJC.java:36: 错误: 找不到符号
                if (player.getNumber() > maxNumber) {
                          ^
  符号:   方法 getNumber()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample3\src\FJC.java:37: 错误: 找不到符号
                    maxNumber = player.getNumber();
                                      ^
  符号:   方法 getNumber()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample3\src\FJC.java:55: 错误: 找不到符号
            totalAge += player.getAge();
                              ^
  符号:   方法 getAge()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample3\src\FJC.java:67: 错误: 找不到符号
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                            ^
  符号:   方法 getType()
  位置: 类型为Announcement的变量 announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample3\src\FJC.java:67: 错误: 找不到符号
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                                                                               ^
  符号:   方法 getPlayer()
  位置: 类型为Announcement的变量 announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample3\src\FJC.java:81: 错误: 找不到符号
            if (announcement.getPlayer().getPosition() == Position.FORWARD) {
                            ^
  符号:   方法 getPlayer()
  位置: 类型为Announcement的变量 announcement
8 个错误
=== END COMPILE LOG ===*/
