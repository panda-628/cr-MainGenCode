import java.util.List;
import java.util.Date;

 class FootballTeam {
    private List<Player> firstEleven;
    private List<Player> spareTeam;
    private List<Player> players;
    private List<Announcement> announcements;

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players of a given football team.
     * @return int - Total number of goal-scoring announcements
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        int totalGoals = 0;
        for (Player player : firstEleven) {
            if (player.getPosition() == Position.FORWARD) {
                totalGoals++;
            }
        }
        return totalGoals;
    }

    /**
     * Identify midfielder with highest number within all players of a football team.
     * @return Player - Midfielder player with the highest number
     */
    public Player findMidfielderWithHighestNumber() {
        Player midfielderWithHighestNumber = null;
        int maxNumber = 0;
        for (Player player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (midfielderWithHighestNumber == null || player.getNumber() > maxNumber) {
                    midfielderWithHighestNumber = player;
                    maxNumber = player.getNumber();
                }
            }
        }
        return midfielderWithHighestNumber;
    }

    /**
     * Calculate average age of spare team players.
     * @return double - Average age of spare team players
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
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return int - Number of goal-saving announcements made by goalkeepers
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        int totalSaves = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getType() == AnnouncementType.SAVE && announcement.getPlayer().getPosition() == Position.GOALKEEPER) {
                totalSaves++;
            }
        }
        return totalSaves;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return int - Total number of announcements made by forwards
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        int totalAnnouncements = 0;
        for (Announcement announcement : announcements) {
            if (announcement.getPlayer().getPosition() == Position.FORWARD) {
                totalAnnouncements++;
            }
        }
        return totalAnnouncements;
    }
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
}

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
/*=== COMPILE LOG ===
2025-06-29 04:02:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
