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
    private enum AnnouncementType type;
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

 enum AnnouncementType announcingType() {
        return type;
    }

    public void setType(AnnouncementType type) {
        this.type = type;
    }

    public String getType() {
        return announcingType().name;
    }

    public void setType(announcementType type) {
        this.type = type;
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

    public void addFirstEleven(Player p) {
        this.firstEleven.add(p);
        this.players.add(p);
    }

    public void addSpareTeam(Player p) {
        this.spareTeam.add(p);
        this.players.add(p);
    }

    /**
     * Calculates the total number of goal-scoring announcements made by the starting
     * eleven players. Only considers announcements of type SCORE from players
     * whose position is FORWARD.
     *
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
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
     * Finds the midfielder with the highest number. Returns null if none.
     *
     * @return The player with the highest number or null.
     */
    public Player findMidfielderWithHighestNumber() {
        if (players.isEmpty()) {
            return null;
        }
        Player highest = null;
        int maxNumber = -1;
        for (Player p : players) {
            if (p.position == Position.MIDFIELD && p.number > maxNumber) {
                maxNumber = p.number;
                highest = p;
            }
        }
        return highest != null ? highest : null;
    }

    /**
     * Calculates the average age of the spare team players.
     * Returns a double, 0.0 if no players.
     *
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
     * Only considers Goalkeeper players with their SAVE announcements.
     *
     * @return The total number of goal-saving announcements.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Player p : players) {
            if (p.position == Position.GOALKEEPER) {
                for (Announcement a : p.announcements) {
                    if (a.getType() == AnnouncementType.SAVE) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Counts the number of goal-scoring announcements made by forward players.
     *
     * @return The total number of goal-scoring announcements.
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
}
/*=== COMPILE LOG ===
2025-06-29 03:05:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:64: 错误: 需要'{'
    private enum AnnouncementType type;
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:67: 错误: 方法声明无效; 需要返回类型
    public Announcement(Date time, AnnouncementType type, Player player) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:81: 错误: 需要'{'
 enum AnnouncementType announcingType() {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:82: 错误: 非法的类型开始
        return type;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:82: 错误: 需要<标识符>
        return type;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:83: 错误: 需要',', '}'或';'
    }
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:89: 错误: 此处需要枚举常量
    public String getType() {
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample5\src\FJC.java:217: 错误: 进行语法分析时已到达文件结尾
}
 ^
8 个错误
=== END COMPILE LOG ===*/
