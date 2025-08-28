import java.util.List;
import java.util.Date;

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    // Method to calculate the total number of goal-scoring announcements for the starting eleven players
    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of a given football team.
     * @return Total number of goal-scoring announcements by the starting eleven players.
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

    // Method to find the midfielder with the highest number
    /**
     * Identify midfielder with highest number within all players of a football team.
     * @return Player object representing the midfielder with the highest number, or null if no midfielders found.
     */
    public Player findMidfielderWithHighestNumber() {
        Player midfielderWithHighestNumber = null;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (midfieldWithHighestNumber == null || player.getNumber() > midfielderWithHighestNumber.getNumber()) {
                    midfielderWithHighestNumber = player;
                }
            }
        }
        return midfielderWithHighestNumber;
    }

    // Method to calculate the average age of spare team players
    /**
     * Calculate the average age of players in the spare team of a football team.
     * @return The average age of spare team players as a floating-point number, or 0.0 if the spare team is empty.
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

    // Method to calculate the number of goal-saving announcements made by all goalkeepers on the team
    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements made by goalkeepers, or 0 if no such announcements exist.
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

    // Method to calculate the total number of announcements made by all forwards on the team
    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards, or 0 if there are no forwards or no announcements.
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

    // Helper method to count the number of announcements for a specific player and announcement type
    private int countPlayerAnnouncements(Player player, AnnouncementType type) {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getPlayer() == player && announcement.getType() == type) {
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

    // Getter and setter methods for name, age, number, and position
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

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}

class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    // Getter and setter methods for time, type, and player
    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public AnnouncementType getType() {
        return type;
    }

    public void setType(AnnouncementType type) {
        this.type = type;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:42:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:89: 错误: 找不到符号
    private int countPlayerAnnouncements(Player player, AnnouncementType type) {
                                                        ^
  符号:   类 AnnouncementType
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:142: 错误: 找不到符号
    private AnnouncementType type;
            ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:154: 错误: 找不到符号
    public AnnouncementType getType() {
           ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:158: 错误: 找不到符号
    public void setType(AnnouncementType type) {
                        ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:104: 错误: 找不到符号
    private Position position;
            ^
  符号:   类 Position
  位置: 类 Player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:131: 错误: 找不到符号
    public Position getPosition() {
           ^
  符号:   类 Position
  位置: 类 Player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:135: 错误: 找不到符号
    public void setPosition(Position position) {
                            ^
  符号:   类 Position
  位置: 类 Player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:18: 错误: 找不到符号
            if (player.getPosition() == Position.FORWARD) {
                                        ^
  符号:   变量 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:19: 错误: 找不到符号
                totalGoals += countPlayerAnnouncements(player, AnnouncementType.SCORE);
                                                               ^
  符号:   变量 AnnouncementType
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:33: 错误: 找不到符号
            if (player.getPosition() == Position.MIDFIELD) {
                                        ^
  符号:   变量 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:34: 错误: 找不到符号
                if (midfieldWithHighestNumber == null || player.getNumber() > midfielderWithHighestNumber.getNumber()) {
                    ^
  符号:   变量 midfieldWithHighestNumber
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:66: 错误: 找不到符号
            if (player.getPosition() == Position.GOALKEEPER) {
                                        ^
  符号:   变量 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:67: 错误: 找不到符号
                totalSaves += countPlayerAnnouncements(player, AnnouncementType.SAVE);
                                                               ^
  符号:   变量 AnnouncementType
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:81: 错误: 找不到符号
            if (player.getPosition() == Position.FORWARD) {
                                        ^
  符号:   变量 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R11_FootballTeam_sample9\src\FJC.java:82: 错误: 找不到符号
                totalAnnouncements += countPlayerAnnouncements(player, AnnouncementType.SCORE);
                                                                       ^
  符号:   变量 AnnouncementType
  位置: 类 FootballTeam
15 个错误
=== END COMPILE LOG ===*/
