import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;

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
     * Calculates the total number of goal-scoring announcements made by forwards in the starting eleven.
     * Only counts announcements of type SCORE where the player is part of the first eleven and their position is FORWARD.
     * @return The total count of valid goal-scoring announcements.
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        return (int) announcements.stream()
            .filter(a -> a.getType() == AnnouncementType.SCORE)
            .map(Announcement::getPlayer)
            .filter(player -> firstEleven.contains(player) && player.getPosition() == Position.FORWARD)
            .count();
    }

    /**
     * Finds the midfielder player with the highest number among all players in the team.
     * @return The midfielder with the highest number, or null if no midfielders exist.
     */
    public Player findMidfielderWithHighestNumber() {
        Optional<Player> maxPlayer = players.stream()
            .filter(p -> p.getPosition() == Position.MIDFIELD)
            .max(Comparator.comparingInt(Player::getNumber));
        return maxPlayer.orElse(null);
    }

    /**
     * Computes the average age of players in the spare team.
     * @return The average age as a double. Returns 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeOfSpareTeam() {
        return spareTeam.stream()
            .mapToInt(Player::getAge)
            .average()
            .orElse(0.0);
    }

    /**
     * Counts the number of goal-saving announcements made by goalkeepers in the team.
     * @return The total count of SAVE announcements by players with position GOALKEEPER.
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) announcements.stream()
            .filter(a -> a.getType() == AnnouncementType.SAVE && a.getPlayer().getPosition() == Position.GOALKEEPER)
            .count();
    }

    /**
     * Calculates the total number of announcements made by forwards in the team.
     * @return The total count of announcements made by players with position FORWARD.
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) announcements.stream()
            .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
            .count();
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
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

enum AnnouncementType {
    SCORE, SAVE
}
/*=== COMPILE LOG ===
2025-06-27 12:46:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
