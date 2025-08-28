import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a football team, containing players and managing various functionalities.
 */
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
     * Only forwards can generate score announcements.
     * @return The number of goal-scoring announcements for forwards in the starting eleven.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (firstEleven.contains(announcement.getPlayer()) && 
                announcement.getType() == AnnouncementType.SCORE && 
                announcement.getPlayer().getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The player with the highest number among midfielders, or null if none found.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        int highestNumber = Integer.MIN_VALUE;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD && player.getNumber() > highestNumber) {
                highestNumber = player.getNumber();
                highestMidfielder = player;
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculate the average age of spare team players.
     * @return The average age of players in the spare team, or 0.0 if empty.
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

    /**
     * Count the number of save announcements made by goalkeepers.
     * @return The number of save announcements for goalkeepers, or 0 if none.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SAVE && 
                announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of announcements made by forwards, or 0 if none.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getPlayer().getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }

    // Getters and setters for firstEleven, spareTeam, players, and announcements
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

/**
 * Enum representing positions of players in a football team.
 */
enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

/**
 * Represents a football player with attributes such as name, age, number, and position.
 */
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

    // Getters and setters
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

/**
 * Enum representing types of announcements.
 */
enum AnnouncementType {
    SCORE,
    SAVE
}

/**
 * Represents an announcement related to a player, including its time and type.
 */
class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    public Announcement(Date time, AnnouncementType type, Player player) {
        this.time = time;
        this.type = type;
        this.player = player;
    }

    // Getters and setters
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
2025-06-30 13:19:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
