import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a football team with a first eleven, spare team, players, and announcements.
 */
 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    /**
     * Constructs a new FootballTeam with empty first eleven, spare team, players, and announcements.
     */
    public FootballTeam() {
        this.firstEleven = new ArrayList<>();
        this.spareTeam = new ArrayList<>();
        this.players = new ArrayList<>();
        this.announcements = new ArrayList<>();
    }

    /**
     * Calculates the total number of goal-scoring announcements for the starting eleven players of this football team.
     * @return The total number of goal-scoring announcements by forwards in the starting eleven.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Player player : firstEleven) {
            if (player.getPosition() == Position.FORWARD) {
                for (Announcement announcement : announcements) {
                    if (announcement.getType() == AnnouncementType.SCORE && announcement.getPlayer() == player) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Finds the midfielder player with the highest number within all players of this football team.
     * @return The midfielder player with the highest number or null if no such player exists.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestNumberMidfielder = null;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (highestNumberMidfielder == null || player.getNumber() > highestNumberMidfielder.getNumber()) {
                    highestNumberMidfielder = player;
                }
            }
        }
        return highestNumberMidfielder;
    }

    /**
     * Calculates the average age of spare team players.
     * @return The average age of spare team players as a double. Returns 0.0 if the spare team is empty.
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
     * Calculates the number of goal-saving announcements made by all goalkeepers on this team.
     * @return The number of goal-saving announcements by goalkeepers.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.GOALKEEPER) {
                for (Announcement announcement : announcements) {
                    if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer() == player) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Calculates the total number of announcements made by all forwards on this team.
     * @return The total number of announcements by forwards.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.FORWARD) {
                for (Announcement announcement : announcements) {
                    if (announcement.getPlayer() == player) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Adds a player to the first eleven.
     * @param player The player to add to the first eleven.
     */
    public void addToFirstEleven(Player player) {
        firstEleven.add(player);
        players.add(player);
    }

    /**
     * Adds a player to the spare team.
     * @param player The player to add to the spare team.
     */
    public void addToSpareTeam(Player player) {
        spareTeam.add(player);
        players.add(player);
    }

    /**
     * Adds an announcement to this team.
     * @param announcement The announcement to add.
     */
    public void addAnnouncement(Announcement announcement) {
        announcements.add(announcement);
    }

    // Getters and setters for private fields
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
 * Represents a position in football.
 */
enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

/**
 * Represents a player in football.
 */
class Player {
    private String name;
    private int age;
    private int number;
    private Position position;

    /**
     * Constructs a new Player with the given name, age, number, and position.
     * @param name The player's name.
     * @param age The player's age.
     * @param number The player's number.
     * @param position The player's position.
     */
    public Player(String name, int age, int number, Position position) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    // Getters and setters for private fields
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
 * Represents an announcement in football.
 */
class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    /**
     * Constructs a new Announcement with the given time, type, and player.
     * @param time The time of the announcement.
     * @param type The type of the announcement.
     * @param player The player associated with the announcement.
     */
    public Announcement(Date time, AnnouncementType type, Player player) {
        this.time = time;
        this.type = type;
        this.player = player;
    }

    // Getters and setters for private fields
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
 * Represents the type of an announcement in football.
 */
enum AnnouncementType {
    SCORE, SAVE
}
/*=== COMPILE LOG ===
2025-06-28 21:39:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
