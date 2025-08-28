import java.util.List;
import java.util.Date;

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    // Other properties, getter, and setter methods

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of a given football team.
     * @return Total number of goal-scoring announcements
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int totalGoals = 0;
        for (Player player : firstEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalGoals += countGoals(player);
            }
        }
        return totalGoals;
    }

    /**
     * Find the midfielder player with the highest number within all players of a football team.
     * @return Player with the highest number in the midfield
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        int maxNumber = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > maxNumber) {
                    maxNumber = player.getNumber();
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Compute the average age of players in the spare team of a football team.
     * @return Average age of spare team players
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
     * @return Total number of goal-saving announcements
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int totalSaves = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                totalSaves++;
            }
        }
        return totalSaves;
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

    private int countGoals(Player player) {
        int goals = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SCORE && announcement.getPlayer().equals(player)) {
                goals++;
            }
        }
        return goals;
    }
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

    // Other properties, getter, and setter methods
}

class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    // Other properties, getter, and setter methods
}

enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

enum AnnouncementType {
    SCORE,
    SAVE
}
/*=== COMPILE LOG ===
2025-06-29 03:42:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:19: 错误: 找不到符号
            if (player.getPosition() == Position.FORWARD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:34: 错误: 找不到符号
            if (player.getPosition() == Position.MIDFIELD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:35: 错误: 找不到符号
                if (player.getNumber() > maxNumber) {
                          ^
  符号:   方法 getNumber()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:36: 错误: 找不到符号
                    maxNumber = player.getNumber();
                                      ^
  符号:   方法 getNumber()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:54: 错误: 找不到符号
            totalAge += player.getAge();
                              ^
  符号:   方法 getAge()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:66: 错误: 找不到符号
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                            ^
  符号:   方法 getType()
  位置: 类型为Announcement的变量 announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:66: 错误: 找不到符号
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                                                                               ^
  符号:   方法 getPlayer()
  位置: 类型为Announcement的变量 announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:80: 错误: 找不到符号
            if (announcement.getPlayer().getPosition() == Position.FORWARD) {
                            ^
  符号:   方法 getPlayer()
  位置: 类型为Announcement的变量 announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:90: 错误: 找不到符号
            if (announcement.getType() == AnnouncementType.SCORE && announcement.getPlayer().equals(player)) {
                            ^
  符号:   方法 getType()
  位置: 类型为Announcement的变量 announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample8\src\FJC.java:90: 错误: 找不到符号
            if (announcement.getType() == AnnouncementType.SCORE && announcement.getPlayer().equals(player)) {
                                                                                ^
  符号:   方法 getPlayer()
  位置: 类型为Announcement的变量 announcement
10 个错误
=== END COMPILE LOG ===*/
