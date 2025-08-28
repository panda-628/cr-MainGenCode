import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    // Getter and setter for firstEleven, spareTeam, players, and announcements

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of a given football team.
     * @return Total number of goal-scoring announcements
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int totalGoals = 0;
        for (Player player : firstEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalGoals += countPlayerAnnouncements(player, AnnouncementType.SCORE);
            }
        }
        return totalGoals;
    }

    /**
     * Find the midfielder player with the highest number within all players of a football team.
     * @return Player object representing the midfielder with the highest number
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        int highestNumber = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestMidfielder == null || player.getNumber() > highestNumber) {
                    highestMidfielder = player;
                    highestNumber = player.getNumber();
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Compute the average age of players in the spare team of a football team.
     * @return Average age of spare team players as a double value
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
        for (Player player : players) {
            if (player.getPosition() == Position.GOALKEEPER) {
                totalSaves += countPlayerAnnouncements(player, AnnouncementType.SAVE);
            }
        }
        return totalSaves;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return Total number of announcements made by forwards
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int totalAnnouncements = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.FORWARD) {
                totalAnnouncements += countPlayerAnnouncements(player, AnnouncementType.SCORE);
            }
        }
        return totalAnnouncements;
    }

    private int countPlayerAnnouncements(Player player, AnnouncementType type) {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getPlayer().equals(player) && announcement.getType() == type) {
                count++;
            }
        }
        return count;
    }
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

    // Getters and setters for name, age, number, and position

    // Constructor

}

enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    // Getters and setters for time, type, and player

    // Constructor
}

enum AnnouncementType {
    SCORE, SAVE
}
/*=== COMPILE LOG ===
2025-06-29 03:42:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample1\src\FJC.java:20: 错误: 找不到符号
            if (player.getPosition() == Position.FORWARD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample1\src\FJC.java:35: 错误: 找不到符号
            if (player.getPosition() == Position.MIDFIELD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample1\src\FJC.java:36: 错误: 找不到符号
                if (highestMidfielder == null || player.getNumber() > highestNumber) {
                                                       ^
  符号:   方法 getNumber()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample1\src\FJC.java:38: 错误: 找不到符号
                    highestNumber = player.getNumber();
                                          ^
  符号:   方法 getNumber()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample1\src\FJC.java:55: 错误: 找不到符号
            totalAge += player.getAge();
                              ^
  符号:   方法 getAge()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample1\src\FJC.java:67: 错误: 找不到符号
            if (player.getPosition() == Position.GOALKEEPER) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample1\src\FJC.java:81: 错误: 找不到符号
            if (player.getPosition() == Position.FORWARD) {
                      ^
  符号:   方法 getPosition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample1\src\FJC.java:91: 错误: 找不到符号
            if (announcement.getPlayer().equals(player) && announcement.getType() == type) {
                            ^
  符号:   方法 getPlayer()
  位置: 类型为Announcement的变量 announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample1\src\FJC.java:91: 错误: 找不到符号
            if (announcement.getPlayer().equals(player) && announcement.getType() == type) {
                                                                       ^
  符号:   方法 getType()
  位置: 类型为Announcement的变量 announcement
9 个错误
=== END COMPILE LOG ===*/
