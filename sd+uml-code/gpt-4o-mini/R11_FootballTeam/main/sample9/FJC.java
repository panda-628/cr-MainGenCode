import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a football team consisting of players and announcements.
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
     * Calculates the total number of goal-scoring announcements for the starting eleven players.
     * @return The total number of goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (firstEleven.contains(announcement.getPlayer()) && 
                announcement.getType() == AnnouncementType.SCORE) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the midfielder with the highest number.
     * @return The midfielder player with the highest number, or null if no midfielders found.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestMidfielder = null;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestMidfielder == null || player.getNumber() > highestMidfielder.getNumber()) {
                    highestMidfielder = player;
                }
            }
        }
        return highestMidfielder;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age as a floating-point number; returns 0.0 if the reserve team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double totalAge = 0;
        for (Player player : spareTeam) {
            totalAge += player.getAge();
        }
        return totalAge / spareTeam.size();
    }

    /**
     * Counts the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The count of goal-saving announcements; returns 0 if no such announcements exist.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getPlayer().getPosition() == Position.GOALKEEPER && 
                announcement.getType() == AnnouncementType.SAVE) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the total number of announcements made by all forward players.
     * @return The total number of announcements made by forwards; returns 0 if there are no forwards or no announcements.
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

    // Additional methods to manage players and announcements
    public void addPlayer(Player player) {
        players.add(player);
        if (firstEleven.size() < 11) {
            firstEleven.add(player);
        } else {
            spareTeam.add(player);
        }
    }

    public void addAnnouncement(Announcement announcement) {
        announcements.add(announcement);
    }

    public List<Player> getFirstEleven() {
        return firstEleven;
    }

    public List<Player> getSpareTeam() {
        return spareTeam;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public List<Announcement> getAnnouncements() {
        return announcements;
    }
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
 * Represents an announcement related to a player.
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

/**
 * Enum representing various player positions.
 */
enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE,
    GOALKEEPER
}

/**
 * Enum representing the types of announcements.
 */
enum AnnouncementType {
    SCORE,
    SAVE
}
/*=== COMPILE LOG ===
2025-06-30 13:12:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
