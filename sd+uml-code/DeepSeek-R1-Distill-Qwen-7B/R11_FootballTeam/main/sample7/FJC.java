import java.util.ArrayList;
import java.util.List;

enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

enum AnnouncementType {
    SCORE, SAVE
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

    public Player(String name, int age, int number, Position position) {
        setName(name);
        setAge(age);
        setName(number);
        setPosition(position);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getNumber() { return number; }
    public void setName(int number) { this.number = number; }

    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
}

class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    public Announcement(Date time, AnnouncementType type, Player player) {
        setTime(time);
        setType(type);
        setPlayer(player);
    }

    public Date getTime() { return time; }
    public void setTime(Date time) { this.time = time; }

    public AnnouncementType getType() { return type; }
    public void setType(AnnouncementType type) { this.type = type; }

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

    public void addPlayer(Player player) {
        players.add(player);
        if (players.size() > 11) {
            firstEleven.add(player);
        } else {
            firstEleven.remove(0);
            firstEleven.add(player);
        }
    }

    public void addAnnouncement(Announcement ann) {
        announcements.add(ann);
    }

    public List<Player> getFirstEleven() {
        return firstEleven;
    }

    public void setFirstEleven(List<Player> firstEleven) {
        this.firstEleven = firstEleven;
    }

    public List<Player> getSpares() {
        return spareTeam;
    }

    public void setSpareTeam(List<Player> spareTeam) {
        this.spareTeam = spareTeam;
    }

    public List<Player> getAllPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public List<Announcement> getAllAnnouncements() {
        return announcements;
    }

    public void setAnnouncements(List<Announcement> announcements) {
        this.announcements = announcements;
    }

    public Player findMidfielderWithHighestNumber() {
        if (firstEleven.isEmpty()) {
            return null;
        }
        Player bestPlayer = null;
        int maxNumber = -1;
        for (Player player : firstEleven) {
            if (player.position == Position.MIDFIELD) {
                int currentNumber = player.number;
                if (currentNumber > maxNumber) {
                    maxNumber = currentNumber;
                    bestPlayer = player;
                }
            }
        }
        return bestPlayer;
    }

    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Announcement ann : announcements) {
            Player player = ann.getPlayer();
            if (isPlayerInFirstEleven(player) && player.position == Position.FORWARD && ann.type == AnnouncementType.SCOR) {
                count++;
            }
        }
        return count;
    }

    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement ann : announcements) {
            Player player = ann.getPlayer();
            if (isPlayerInFirstEleven(player) && player.position == Position.GOALKEEPER && ann.type == AnnouncementType.SAVE) {
                count++;
            }
        }
        return count;
    }

    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Announcement ann : announcements) {
            Player player = ann.getPlayer();
            if (isPlayerInFirstEleven(player) && player.position == Position.FORWARD && ann.type == AnnouncementType.SCOR) {
                count++;
            }
        }
        return count;
    }

    private boolean isPlayerInFirstEleven(Player player) {
        for (Player p : firstEleven) {
            if (p == player) {
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:05:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:39: 错误: 找不到符号
    private Date time;
            ^
  符号:   类 Date
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:43: 错误: 找不到符号
    public Announcement(Date time, AnnouncementType type, Player player) {
                        ^
  符号:   类 Date
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:49: 错误: 找不到符号
    public Date getTime() { return time; }
           ^
  符号:   类 Date
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:50: 错误: 找不到符号
    public void setTime(Date time) { this.time = time; }
                        ^
  符号:   类 Date
  位置: 类 Announcement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:125: 错误: position 在 Player 中是 private 访问控制
            if (player.position == Position.MIDFIELD) {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:126: 错误: number 在 Player 中是 private 访问控制
                int currentNumber = player.number;
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:140: 错误: position 在 Player 中是 private 访问控制
            if (isPlayerInFirstEleven(player) && player.position == Position.FORWARD && ann.type == AnnouncementType.SCOR) {
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:140: 错误: type 在 Announcement 中是 private 访问控制
            if (isPlayerInFirstEleven(player) && player.position == Position.FORWARD && ann.type == AnnouncementType.SCOR) {
                                                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:140: 错误: 找不到符号
            if (isPlayerInFirstEleven(player) && player.position == Position.FORWARD && ann.type == AnnouncementType.SCOR) {
                                                                                                                    ^
  符号:   变量 SCOR
  位置: 类 AnnouncementType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:151: 错误: position 在 Player 中是 private 访问控制
            if (isPlayerInFirstEleven(player) && player.position == Position.GOALKEEPER && ann.type == AnnouncementType.SAVE) {
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:151: 错误: type 在 Announcement 中是 private 访问控制
            if (isPlayerInFirstEleven(player) && player.position == Position.GOALKEEPER && ann.type == AnnouncementType.SAVE) {
                                                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:162: 错误: position 在 Player 中是 private 访问控制
            if (isPlayerInFirstEleven(player) && player.position == Position.FORWARD && ann.type == AnnouncementType.SCOR) {
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:162: 错误: type 在 Announcement 中是 private 访问控制
            if (isPlayerInFirstEleven(player) && player.position == Position.FORWARD && ann.type == AnnouncementType.SCOR) {
                                                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R11_FootballTeam_sample7\src\FJC.java:162: 错误: 找不到符号
            if (isPlayerInFirstEleven(player) && player.position == Position.FORWARD && ann.type == AnnouncementType.SCOR) {
                                                                                                                    ^
  符号:   变量 SCOR
  位置: 类 AnnouncementType
14 个错误
=== END COMPILE LOG ===*/
