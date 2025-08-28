import java.util.ArrayList;
import java.util.List;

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

    /**
     * Counts the total number of goal-scoring announcements for the starting eleven players.
     * Only considers forwards who scored goals.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Announcement a : announcements) {
            Player player = a.getPlayer();
            if (firstEleven.contains(player) && player.getposition() == Position.FORWARD && a.getType() == AnnouncementType.SCOR) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the midfielder with the highest number. Returns null if no midfields are found.
     */
    public Player findMidfielderWithHighestNumber() {
        Player best = null;
        int maxNumber = -1;
        for (Player p : players) {
            if (p.getposition() == Position.MIDFIELD && p.getNumber() > maxNumber) {
                best = p;
                maxNumber = p.getNumber();
            }
        }
        return best;
    }

    /**
     * Calculates the average age of the spare team players. Returns 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        double sum = 0;
        for (Player p : spareTeam) {
            sum += p.getAge();
        }
        int size = spareTeam.size();
        if (size == 0) {
            return 0.0;
        } else {
            return (double) sum / size;
        }
    }

    /**
     * Counts the number of goal-saving announcements made by goalkeepers.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement a : announcements) {
            Player player = a.getPlayer();
            if (player.getposition() == Position.GOALKEEPER && a.getType() == AnnouncementType.SAVE) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the total number of announcements made by forward players.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Announcement a : announcements) {
            Player player = a.getPlayer();
            if (player.getposition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:04:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:63: 错误: 找不到符号
    private Date time;
            ^
  符号:   类 Date
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:67: 错误: 找不到符号
    public Announcement(Date time, AnnouncementType type, Player player) {
                        ^
  符号:   类 Date
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:73: 错误: 找不到符号
    public Date getTime() {
           ^
  符号:   类 Date
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:77: 错误: 找不到符号
    public void setTime(Date time) {
                        ^
  符号:   类 Date
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:151: 错误: 找不到符号
            if (firstEleven.contains(player) && player.getposition() == Position.FORWARD && a.getType() == AnnouncementType.SCOR) {
                                                      ^
  符号:   方法 getposition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:151: 错误: 找不到符号
            if (firstEleven.contains(player) && player.getposition() == Position.FORWARD && a.getType() == AnnouncementType.SCOR) {
                                                                                                                           ^
  符号:   变量 SCOR
  位置: 类 AnnouncementType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:165: 错误: 找不到符号
            if (p.getposition() == Position.MIDFIELD && p.getNumber() > maxNumber) {
                 ^
  符号:   方法 getposition()
  位置: 类型为Player的变量 p
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:196: 错误: 找不到符号
            if (player.getposition() == Position.GOALKEEPER && a.getType() == AnnouncementType.SAVE) {
                      ^
  符号:   方法 getposition()
  位置: 类型为Player的变量 player
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample4\src\FJC.java:210: 错误: 找不到符号
            if (player.getposition() == Position.FORWARD) {
                      ^
  符号:   方法 getposition()
  位置: 类型为Player的变量 player
9 个错误
=== END COMPILE LOG ===*/
