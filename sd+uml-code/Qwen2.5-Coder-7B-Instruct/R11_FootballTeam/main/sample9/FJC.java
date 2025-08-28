import java.util.*;
import java.util.stream.Collectors;

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    public FootballTeam() {
        firstEleven = new ArrayList<>();
        spareTeam = new ArrayList<>();
        players = new ArrayList<>();
        announcements = new ArrayList<>();
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of a given football team.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        return (int) firstEleven.stream()
                .flatMap(player -> player.getAnnouncements().stream())
                .filter(announcement -> announcement.getType() == AnnouncementType.SCORE && player.getPosition() == Position.FORWARD)
                .count();
    }

    /**
     * Identify midfielder with highest number.
     * @return The midfielder player with the highest number, or null if no midfielders found.
     */
    public Player findMidfielderWithHighestNumber() {
        return players.stream()
                .filter(player -> player.getPosition() == Position.MIDFIELD)
                .max(Comparator.comparingInt(Player::getNumber))
                .orElse(null);
    }

    /**
     * Calculate average age of spare team players.
     * @return The average age of spare team players, or 0.0 if the reserve team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        return spareTeam.stream()
                .mapToInt(Player::getAge)
                .average()
                .orElse(0.0);
    }

    /**
     * Calculate the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The number of goal-saving announcements.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) players.stream()
                .flatMap(player -> player.getAnnouncements().stream())
                .filter(announcement -> announcement.getType() == AnnouncementType.SAVE && player.getPosition() == Position.GOALKEEPER)
                .count();
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) players.stream()
                .filter(player -> player.getPosition() == Position.FORWARD)
                .flatMap(player -> player.getAnnouncements().stream())
                .count();
    }

    // Getters and Setters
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
}

enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private List<Announcement> announcements;

    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.announcements = new ArrayList<>();
    }

    // Getters and Setters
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

    public List<Announcement> getAnnouncements() {
        return announcements;
    }

    public void setAnnouncements(List<Announcement> announcements) {
        this.announcements = announcements;
    }
}

enum AnnouncementType {
    SCORE, SAVE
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

    // Getters and Setters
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
2025-06-28 21:18:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample9\src\FJC.java:24: 错误: 找不到符号
                .filter(announcement -> announcement.getType() == AnnouncementType.SCORE && player.getPosition() == Position.FORWARD)
                                                                                            ^
  符号:   变量 player
  位置: 类 FootballTeam
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R11_FootballTeam_sample9\src\FJC.java:60: 错误: 找不到符号
                .filter(announcement -> announcement.getType() == AnnouncementType.SAVE && player.getPosition() == Position.GOALKEEPER)
                                                                                           ^
  符号:   变量 player
  位置: 类 FootballTeam
2 个错误
=== END COMPILE LOG ===*/
