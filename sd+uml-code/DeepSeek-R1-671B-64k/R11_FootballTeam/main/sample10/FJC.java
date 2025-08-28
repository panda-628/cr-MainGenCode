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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return number == player.number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }
}

import java.util.Date;

 class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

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

import java.util.*;

 class FootballTeam {
    private List<Player> firstEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();
    private List<Player> players = new ArrayList<>();
    private List<Announcement> announcements = new ArrayList<>();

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
     * Calculates total goal-scoring announcements made by forwards in the starting eleven.
     * Counts SCORE announcements where player is in first eleven and has FORWARD position.
     * @return Total count of valid goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Announcement ann : announcements) {
            if (ann.getType() == AnnouncementType.SCORE && 
                firstEleven.contains(ann.getPlayer()) && 
                ann.getPlayer().getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds midfielder with highest number among all team players.
     * @return Midfielder with highest number or null if none exist
     */
    public Player findMidfielderWithHighestNumber() {
        return players.stream()
            .filter(p -> p.getPosition() == Position.MIDFIELD)
            .max(Comparator.comparingInt(Player::getNumber))
            .orElse(null);
    }

    /**
     * Calculates average age of spare team players.
     * @return Average age as double (0.0 if empty)
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) return 0.0;
        return spareTeam.stream()
            .mapToInt(Player::getAge)
            .average()
            .orElse(0.0);
    }

    /**
     * Counts goal-saving announcements made by goalkeepers.
     * @return Total count of SAVE announcements by GOALKEEPER players
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) announcements.stream()
            .filter(a -> a.getType() == AnnouncementType.SAVE)
            .map(Announcement::getPlayer)
            .filter(p -> p.getPosition() == Position.GOALKEEPER)
            .count();
    }

    /**
     * Calculates total announcements made by all forwards.
     * @return Total count of announcements by FORWARD players
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) announcements.stream()
            .map(Announcement::getPlayer)
            .filter(p -> p.getPosition() == Position.FORWARD)
            .count();
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:44:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R11_FootballTeam_sample10\src\FJC.java:65: 错误: 需要 class、interface、enum 或 record
import java.util.Date;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R11_FootballTeam_sample10\src\FJC.java:97: 错误: 需要 class、interface、enum 或 record
import java.util.*;
^
2 个错误
=== END COMPILE LOG ===*/
