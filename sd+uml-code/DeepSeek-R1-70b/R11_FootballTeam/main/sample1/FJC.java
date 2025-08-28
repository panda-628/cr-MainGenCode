// Position.java
enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

// AnnouncementType.java
enum AnnouncementType {
    SCORE,
    SAVE
}

// Player.java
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
}

// Announcement.java
class Announcement {
    private java.util.Date time;
    private AnnouncementType type;
    private Player player;

    public java.util.Date getTime() {
        return time;
    }

    public void setTime(java.util.Date time) {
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

// FootballTeam.java
import java.util.ArrayList;
import java.util.List;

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
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The total count of goal-scoring announcements made by forwards in the first eleven.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Announcement announcement : this.announcements) {
            if (announcement.getType() == AnnouncementType.SCORE) {
                Player player = announcement.getPlayer();
                if (player.getPosition() == Position.FORWARD && this.firstEleven.contains(player)) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Find the midfielder with the highest number within the team.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public Player findMidfielderWithHighestNumber() {
        List<Player> midfielders = new ArrayList<>();
        for (Player player : this.players) {
            if (player.getPosition() == Position.MIDFIELD) {
                midfielders.add(player);
            }
        }
        if (midfielders.isEmpty()) {
            return null;
        }
        Player maxPlayer = midfielders.get(0);
        for (Player player : midfielders) {
            if (player.getNumber() > maxPlayer.getNumber()) {
                maxPlayer = player;
            }
        }
        return maxPlayer;
    }

    /**
     * Calculate the average age of the spare team players.
     * @return The average age as a floating-point number. Returns 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (this.spareTeam.isEmpty()) {
            return 0.0;
        }
        double totalAge = 0.0;
        for (Player player : this.spareTeam) {
            totalAge += player.getAge();
        }
        return totalAge / this.spareTeam.size();
    }

    /**
     * Calculate the number of goal-saving announcements made by goalkeepers.
     * @return The total count of goal-saving announcements.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement announcement : this.announcements) {
            if (announcement.getType() == AnnouncementType.SAVE) {
                Player player = announcement.getPlayer();
                if (player.getPosition() == Position.GOALKEEPER) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Calculate the total number of announcements made by forward players.
     * @return The total count of announcements made by forwards.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Announcement announcement : this.announcements) {
            Player player = announcement.getPlayer();
            if (player.getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:46:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample1\src\FJC.java:87: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R11_FootballTeam_sample1\src\FJC.java:88: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
2 个错误
=== END COMPILE LOG ===*/
