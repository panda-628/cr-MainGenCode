import java.util.ArrayList;
import java.util.List;

/**
 * Represents a football team with players, their positions, and announcements.
 */
 class FootballTeam {
    private final List<Player> firstEleven;
    private final List<Player> spareTeam;
    private final List<Announcement> announcements;
    
    public FootballTeam() {
        this.firstEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
        this.announcements = new ArrayList<>();
    }
    
    /**
     * Adds a player to the team.
     * @param player the player to add.
     */
    public void addPlayer(Player player) {
        this.firstEleven.add(player);
        this.spareTeam.add(player);
    }
    
    /**
     * Removes a player from the team.
     * @param player the player to remove.
     */
    public void removePlayer(Player player) {
        this.firstEleven.remove(player);
        this.spareTeam.remove(player);
    }
    
    /**
     * Updates the team's announcements.
     * @param announcements the new list of announcements.
     */
    public void setAnnouncements(List<Announcement> announcements) {
        this.announcements = announcements;
    }
    
    /**
     * Retrieves the team's announcements.
     * @return the list of announcements.
     */
    public List<Announcement> getAnnouncements() {
        return this.announcements;
    }
    
    /**
     * Retrieves the first eleven players.
     * @return the list of first eleven players.
     */
    public List<Player> getFirstEleven() {
        return this.firstEleven;
    }
    
    /**
     * Retrieves the spare team players.
     * @return the list of spare team players.
     */
    public List<Player> getSpareTeam() {
        return this.spareTeam;
    }
    
    /**
     * Retrieves the player's announcements.
     * @param player the player to retrieve announcements for.
     * @return the list of announcements for the player.
     */
    public List<Announcement> getPlayerAnnouncements(Player player) {
        return player.getplayerAnnouncements();
    }
    
    /**
     * Sets the player's announcements.
     * @param player the player to set announcements for.
     * @param announcements the new list of announcements.
     */
    public void setPlayerAnnouncements(List<Announcement> announcements, Player player) {
        player.setPlayerAnnouncements(announcements);
    }
    
    /**
     * Calculates the total number of goal-scoring announcements by forwards in the first eleven players.
     * @return the total number of goal-scoring announcements by forwards.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Player player : getFirstEleven()) {
            if (player.getposition() == Position.FORWARD) {
                for (Announcement ann : player.getplayerAnnouncements()) {
                    if (ann.getType() == AnnouncementType.SCOR) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
    
    /**
     * Finds the midfielder with the highest number in the first eleven players. Returns null if no midfielders are found.
     * @return the midfielder with the highest number or null if none.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestNumberPlayer = null;
        int highestNumber = -1;
        for (Player player : getFirstEleven()) {
            if (player.getposition() == Position.MIDFIELD) {
                if (player.getNumber() > highestNumber) {
                    highestNumber = player.getNumber();
                    highestNumberPlayer = player;
                }
            }
        }
        return highestNumberPlayer;
    }
    
    /**
     * Calculates the average age of the spare team players. Returns 0.0 if the spare team is empty.
     * @return the average age of the spare team players.
     */
    public double calculateAverageAgeOfSpareTeam() {
        double sum = 0;
        for (Player player : getSpareTeam()) {
            sum += player.getAge();
        }
        int size = getSpareTeam().size();
        if (size == 0) {
            return 0.0;
        }
        return sum / size;
    }
    
    /**
     * Calculates the total number of goal-saving announcements made by goalkeepers.
     * @return the total number of goal-saving announcements by goalkeepers.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement ann : getAnnouncements()) {
            Player player = ann.getPlayer();
            if (player.getposition() == Position.GOALKEEPER && ann.getType() == AnnouncementType.SAVE) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Calculates the total number of announcements made by forwards.
     * @return the total number of announcements made by forwards.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Announcement ann : getAnnouncements()) {
            Player player = ann.getPlayer();
            if (player.getposition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Retrieves the position of a player.
     * @param player the player to retrieve the position for.
     * @return the position of the player.
     */
    public Position getPosition(Player player) {
        return player.getposition();
    }
    
    /**
     * Sets the position of a player.
     * @param player the player to set the position for.
     * @param position the new position.
     */
    public void setPosition(Player player, Position position) {
        player.setPosition(position);
    }
    
    /**
     * Retrieves the player's position.
     * @param player the player to retrieve the position for.
     * @return the position of the player.
     */
    public Position get(Position position) {
        return position;
    }
    
    /**
     * Sets the player's position.
     * @param position the new position.
     */
    public void set(Position position) {
        this.position = position;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:04:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:8: 错误: 找不到符号
    private final List<Player> firstEleven;
                       ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:9: 错误: 找不到符号
    private final List<Player> spareTeam;
                       ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:10: 错误: 找不到符号
    private final List<Announcement> announcements;
                       ^
  符号:   类 Announcement
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:22: 错误: 找不到符号
    public void addPlayer(Player player) {
                          ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:31: 错误: 找不到符号
    public void removePlayer(Player player) {
                             ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:40: 错误: 找不到符号
    public void setAnnouncements(List<Announcement> announcements) {
                                      ^
  符号:   类 Announcement
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:48: 错误: 找不到符号
    public List<Announcement> getAnnouncements() {
                ^
  符号:   类 Announcement
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:56: 错误: 找不到符号
    public List<Player> getFirstEleven() {
                ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:64: 错误: 找不到符号
    public List<Player> getSpareTeam() {
                ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:73: 错误: 找不到符号
    public List<Announcement> getPlayerAnnouncements(Player player) {
                                                     ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:73: 错误: 找不到符号
    public List<Announcement> getPlayerAnnouncements(Player player) {
                ^
  符号:   类 Announcement
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:82: 错误: 找不到符号
    public void setPlayerAnnouncements(List<Announcement> announcements, Player player) {
                                            ^
  符号:   类 Announcement
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:82: 错误: 找不到符号
    public void setPlayerAnnouncements(List<Announcement> announcements, Player player) {
                                                                         ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:108: 错误: 找不到符号
    public Player findMidfielderWithHighestNumber() {
           ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:173: 错误: 找不到符号
    public Position getPosition(Player player) {
                                ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:173: 错误: 找不到符号
    public Position getPosition(Player player) {
           ^
  符号:   类 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:182: 错误: 找不到符号
    public void setPosition(Player player, Position position) {
                            ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:182: 错误: 找不到符号
    public void setPosition(Player player, Position position) {
                                           ^
  符号:   类 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:191: 错误: 找不到符号
    public Position get(Position position) {
                        ^
  符号:   类 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:191: 错误: 找不到符号
    public Position get(Position position) {
           ^
  符号:   类 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:199: 错误: 找不到符号
    public void set(Position position) {
                    ^
  符号:   类 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:41: 错误: 无法为 final 变量 announcements 分配值
        this.announcements = announcements;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:92: 错误: 找不到符号
        for (Player player : getFirstEleven()) {
             ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:93: 错误: 找不到符号
            if (player.getposition() == Position.FORWARD) {
                                        ^
  符号:   变量 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:94: 错误: 找不到符号
                for (Announcement ann : player.getplayerAnnouncements()) {
                     ^
  符号:   类 Announcement
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:95: 错误: 找不到符号
                    if (ann.getType() == AnnouncementType.SCOR) {
                                         ^
  符号:   变量 AnnouncementType
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:109: 错误: 找不到符号
        Player highestNumberPlayer = null;
        ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:111: 错误: 找不到符号
        for (Player player : getFirstEleven()) {
             ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:112: 错误: 找不到符号
            if (player.getposition() == Position.MIDFIELD) {
                                        ^
  符号:   变量 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:128: 错误: 找不到符号
        for (Player player : getSpareTeam()) {
             ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:144: 错误: 找不到符号
        for (Announcement ann : getAnnouncements()) {
             ^
  符号:   类 Announcement
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:145: 错误: 找不到符号
            Player player = ann.getPlayer();
            ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:146: 错误: 找不到符号
            if (player.getposition() == Position.GOALKEEPER && ann.getType() == AnnouncementType.SAVE) {
                                        ^
  符号:   变量 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:146: 错误: 找不到符号
            if (player.getposition() == Position.GOALKEEPER && ann.getType() == AnnouncementType.SAVE) {
                                                                                ^
  符号:   变量 AnnouncementType
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:159: 错误: 找不到符号
        for (Announcement ann : getAnnouncements()) {
             ^
  符号:   类 Announcement
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:160: 错误: 找不到符号
            Player player = ann.getPlayer();
            ^
  符号:   类 Player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:161: 错误: 找不到符号
            if (player.getposition() == Position.FORWARD) {
                                        ^
  符号:   变量 Position
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample9\src\FJC.java:200: 错误: 找不到符号
        this.position = position;
            ^
  符号: 变量 position
38 个错误
=== END COMPILE LOG ===*/
