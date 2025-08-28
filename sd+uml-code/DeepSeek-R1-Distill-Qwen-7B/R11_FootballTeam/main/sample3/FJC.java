import java.util.ArrayList;
import java.util.List;
import java.util.Date;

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

 class Player {
    private final int number;
    private final String name;
    private final int age;
    private final Position position;

    public Player(int number, String name, int age, Position position) {
        this.number = number;
        this.name = name;
        this.age = age;
        this.position = position;
    }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
}

 enum AnnouncementType {
    SCORE,
    SAVE
}

 class Announcement {
    private final Date time;
    private final int type;
    private final Player player;

    public Announcement(Date time, int type, Player player) {
        this.time = time;
        this.type = type;
        this.player = player;
    }

    public Date getTime() { return time; }
    public void setTime(Date time) { this.time = time; }
    public int getType() { return type; }
    public void setType(int type) { this.type = type; }
    public Player getPlayer() { return player; }
    public void setPlayer(Player player) { this.player = player; }
}

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    public FootballTeam() {
        this.firstEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
        this.players = new ArrayList<>();
        this.announcements = new ArrayList<>();
    }

    /**
     * Counts the number of goal-scoring announcements made by forwards in the first eleven players.
     * @param
     * @return The count of such announcements.
     */
    public int totalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Player p : firstEleven) {
            if (p.position == Position.FORWARD) {
                for (Announcement a : p.announcements) {
                    if (a.getType() == AnnouncementType.SCOR) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Finds the midfielder with the highest number. Returns null if no midfieldsers are found.
     * @param
     * @return The midfielder with the highest number or null.
     */
    public Player findMidfielderWithHighestNumber() {
        if (players.isEmpty()) {
            return null;
        }
        int maxNumber = -1;
        Player maxPlayer = null;
        for (Player p : players) {
            if (p.position == Position.MIDFIELD && p.number > maxNumber) {
                maxNumber = p.number;
                maxPlayer = p;
            }
        }
        return maxPlayer;
    }

    /**
     * Calculates the average age of players in the spare team. Returns 0.0 if the spare team is empty.
     * @param
     * @return The average age of the spare team.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Player p : spareTeam) {
            sum += p.age;
        }
        return sum / spareTeam.size();
    }

    /**
     * Counts the number of goal-saving announcements made by goalkeepers.
     * @param
     * @return The count of such announcements.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement a : announcements) {
            if (a.getType() == AnnouncementType.SAVE && a.getPlayer().position == Position.GOALKEEPER) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the total number of goal-scoring announcements made by forwards.
     * @param
     * @return The count of such announcements.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Player p : players) {
            if (p.position == Position.FORWARD) {
                for (Announcement a : p.announcements) {
                    if (a.getType() == AnnouncementType.SCOR) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Gets the list of first eleven players.
     * @return The list of first eleven players.
     */
    public List<Player> getFirstEleven() { return firstEleven; }

    /**
     * Sets the list of first eleven players.
     * @param newFirstEleven
     */
    public void setFirstEleven(List<Player> newFirstEleven) { this.firstEleven = newFirstEleven; }

    /**
     * Gets the list of spare team players.
     * @return The list of spare team players.
     */
    public List<Player> getSpareTeam() { return spareTeam; }

    /**
     * Sets the list of spare team players.
     * @param newSpareTeam
     */
    public void setSpareTeam(List<Player> newSpareTeam) { this.spareTeam = newSpareTeam; }

    /**
     * Gets the list of all players.
     * @return The list of all players.
     */
    public List<Player> getPlayers() { return players; }

    /**
     * Sets the list of all players.
     * @param newPlayers
     */
    public void setPlayers(List<Player> newPlayers) { this.players = newPlayers; }

    /**
     * Gets the list of all announcements.
     * @return The list of all announcements.
     */
    public List<Announcement> getAnnouncements() { return announcements; }

    /**
     * Sets the list of all announcements.
     * @param newAnnouncements
     */
    public void setAnnouncements(List<Announcement> newAnnouncements) { this.announcements = newAnnouncements; }

    /**
     * Adds a player to the first eleven.
     * @param player
     */
    public void addPlayerToFirstEleven(Player player) {
        if (firstEleven.size() < 11) {
            firstEleven.add(player);
            players.add(player);
        }
    }

    /**
     * Removes a player from the first eleven.
     * @param index The index of the player to remove.
     */
    public void removePlayerFromFirstEleven(int index) {
        if (index >= 0 && index < firstEleven.size()) {
            firstEleven.remove(index);
            players.remove(firstEleven.remove(index));
        }
    }

    /**
     * Adds a player to the spare team.
     * @param player
     */
    public void addPlayerToSpareTeam(Player player) {
        if (spareTeam.add(player) != null) {
            players.add(player);
        }
    }

    /**
     * Removes a player from the spare team.
     * @param index The index of the player to remove.
     */
    public void removePlayerFromSpareTeam(int index) {
        if (index >= 0 && index < spareTeam.size()) {
            spareTeam.remove(index);
            players.remove(spareTeam.remove(index));
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:05:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:40: 错误: 类重复: AnnouncementType
 enum AnnouncementType {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:31: 错误: 无法为 final 变量 number 分配值
    public void setNumber(int number) { this.number = number; }
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:33: 错误: 无法为 final 变量 name 分配值
    public void setName(String name) { this.name = name; }
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:35: 错误: 无法为 final 变量 age 分配值
    public void setAge(int age) { this.age = age; }
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:37: 错误: 无法为 final 变量 position 分配值
    public void setPosition(Position position) { this.position = position; }
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:57: 错误: 无法为 final 变量 time 分配值
    public void setTime(Date time) { this.time = time; }
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:59: 错误: 无法为 final 变量 type 分配值
    public void setType(int type) { this.type = type; }
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:61: 错误: 无法为 final 变量 player 分配值
    public void setPlayer(Player player) { this.player = player; }
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:85: 错误: position 在 Player 中是 private 访问控制
            if (p.position == Position.FORWARD) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:86: 错误: 找不到符号
                for (Announcement a : p.announcements) {
                                       ^
  符号:   变量 announcements
  位置: 类型为Player的变量 p
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:87: 错误: 找不到符号
                    if (a.getType() == AnnouncementType.SCOR) {
                                                       ^
  符号:   变量 SCOR
  位置: 类 AnnouncementType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:108: 错误: position 在 Player 中是 private 访问控制
            if (p.position == Position.MIDFIELD && p.number > maxNumber) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:108: 错误: number 在 Player 中是 private 访问控制
            if (p.position == Position.MIDFIELD && p.number > maxNumber) {
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:109: 错误: number 在 Player 中是 private 访问控制
                maxNumber = p.number;
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:127: 错误: age 在 Player 中是 private 访问控制
            sum += p.age;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:140: 错误: 二元运算符 '==' 的操作数类型错误
            if (a.getType() == AnnouncementType.SAVE && a.getPlayer().position == Position.GOALKEEPER) {
                            ^
  第一个类型:  int
  第二个类型: AnnouncementType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:140: 错误: position 在 Player 中是 private 访问控制
            if (a.getType() == AnnouncementType.SAVE && a.getPlayer().position == Position.GOALKEEPER) {
                                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:155: 错误: position 在 Player 中是 private 访问控制
            if (p.position == Position.FORWARD) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:156: 错误: 找不到符号
                for (Announcement a : p.announcements) {
                                       ^
  符号:   变量 announcements
  位置: 类型为Player的变量 p
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:157: 错误: 找不到符号
                    if (a.getType() == AnnouncementType.SCOR) {
                                                       ^
  符号:   变量 SCOR
  位置: 类 AnnouncementType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample3\src\FJC.java:241: 错误: 二元运算符 '!=' 的操作数类型错误
        if (spareTeam.add(player) != null) {
                                  ^
  第一个类型:  boolean
  第二个类型: <空值>
21 个错误
=== END COMPILE LOG ===*/
