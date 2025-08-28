package turgutlu_football_team;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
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

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}

 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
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

    public List<Player> getFirstEleven() {
        return firstEleven;
    }

    public void setFirstEleven(List<Player> firstEleven) {
        this.firstEleven = firstEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    public void setSpareTeam(List<Player> spareTeam) {
        this.spareTeam = spareTeam;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public List<Announcement> getAnnouncements() {
        return announcements;
    }

    public void setAnnouncements(List<Announcement> announcements) {
        this.announcements = announcements;
    }

    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Player player : getFirstEleven()) {
            if (player.position == Position.FORWARD && 
                ((Announcement) getAnnouncementByPlayer(player)).getType() == AnnouncementType.SCORING) {
                count++;
            }
        }
        return count;
    }

    public Player findMidfielderWithHighestNumber() {
        Player highestNumberPlayer = null;
        int highestNumber = -1;
        for (Player player : getPlayers()) {
            if (player.position == Position.MIDFIELD) {
                if (player.number > highestNumber) {
                    highestNumber = player.number;
                    highestNumberPlayer = player;
                }
            }
        }
        return highestNumberPlayer;
    }

    public double calculateAverageAgeOfSpareTeam() {
        double sum = 0;
        int count = 0;
        for (Player player : getSpareTeam()) {
            sum += player.getAge();
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement announcement : getAnnouncements()) {
            Player player = ((Announcement) announcement).getPlayer();
            if (player.position == Position.GOALKEEPER && 
                ((Announcement) announcement).getType() == AnnouncementType.SAVE) {
                count++;
            }
        }
        return count;
    }

    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Announcement announcement : getAnnouncements()) {
            Player player = ((Announcement) announcement).getPlayer();
            if (player.position == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }

    private static Player getAnnouncementByPlayer(Player player) {
        for (Announcement announcement : getAnnouncements()) {
            if (announcement.getPlayer() == player) {
                return announcement;
            }
        }
        return null;
    }
}

 class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    public Announcement(Date time, AnnouncementType type, Player player) {
        this.time = time;
        this.type = type;
        this.player = player;
    }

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
2025-06-29 03:04:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:178: 错误: 找不到符号
    private AnnouncementType type;
            ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:181: 错误: 找不到符号
    public Announcement(Date time, AnnouncementType type, Player player) {
                                   ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:195: 错误: 找不到符号
    public AnnouncementType getType() {
           ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:199: 错误: 找不到符号
    public void setType(AnnouncementType type) {
                        ^
  符号:   类 AnnouncementType
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:108: 错误: position 在 Player 中是 private 访问控制
            if (player.position == Position.FORWARD && 
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:109: 错误: 不兼容的类型: Player无法转换为Announcement
                ((Announcement) getAnnouncementByPlayer(player)).getType() == AnnouncementType.SCORING) {
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:109: 错误: 找不到符号
                ((Announcement) getAnnouncementByPlayer(player)).getType() == AnnouncementType.SCORING) {
                                                                              ^
  符号:   变量 AnnouncementType
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:120: 错误: position 在 Player 中是 private 访问控制
            if (player.position == Position.MIDFIELD) {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:121: 错误: number 在 Player 中是 private 访问控制
                if (player.number > highestNumber) {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:122: 错误: number 在 Player 中是 private 访问控制
                    highestNumber = player.number;
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:147: 错误: position 在 Player 中是 private 访问控制
            if (player.position == Position.GOALKEEPER && 
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:148: 错误: 找不到符号
                ((Announcement) announcement).getType() == AnnouncementType.SAVE) {
                                                           ^
  符号:   变量 AnnouncementType
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:159: 错误: position 在 Player 中是 private 访问控制
            if (player.position == Position.FORWARD) {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:167: 错误: 无法从静态上下文中引用非静态 方法 getAnnouncements()
        for (Announcement announcement : getAnnouncements()) {
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample2\src\FJC.java:169: 错误: 不兼容的类型: Announcement无法转换为Player
                return announcement;
                       ^
15 个错误
=== END COMPILE LOG ===*/
