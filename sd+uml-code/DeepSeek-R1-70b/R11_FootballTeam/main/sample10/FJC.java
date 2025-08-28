import java.util.Date;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Player player = (Player) obj;
        return this.number == player.number;
    }

    @Override
    public int hashCode() {
        return number;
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

    public FootballTeam(List<Player> firstEleven, List<Player> spareTeam, List<Player> players, List<Announcement> announcements) {
        this.firstEleven = firstEleven;
        this.spareTeam = spareTeam;
        this.players = players;
        this.announcements = announcements;
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players.
     * @return The count of goal-scoring announcements made by forwards in the first eleven.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int count = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SCORE) {
                Player player = announcement.getPlayer();
                if (player.getPosition() == Position.FORWARD && firstEleven.contains(player)) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Find the midfielder with the highest number in the team.
     * @return The midfielder with the highest number, or null if none found.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highestNumberMidfielder = null;
        int maxNumber = -1;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > maxNumber) {
                    maxNumber = player.getNumber();
                    highestNumberMidfielder = player;
                }
            }
        }
        return highestNumberMidfielder;
    }

    /**
     * Calculate the average age of the spare team players.
     * @return The average age, or 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        double totalAge = 0.0;
        for (Player player : spareTeam) {
            totalAge += player.getAge();
        }
        return totalAge / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by goalkeepers.
     * @return The count of goal-saving announcements.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int count = 0;
        for (Announcement announcement : announcements) {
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
     * @return The total count of announcements by forwards.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int count = 0;
        for (Announcement announcement : announcements) {
            Player player = announcement.getPlayer();
            if (player.getPosition() == Position.FORWARD) {
                count++;
            }
        }
        return count;
    }

    // Getters and setters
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
/*=== COMPILE LOG ===
2025-06-28 16:07:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
