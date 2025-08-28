import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class FootballTeam {
    private List<Player> firstEleven = new ArrayList<>();
    private List<Player> spareTeam = new ArrayList<>();
    private List<Player> players = new ArrayList<>();
    private List<Announcement> announcements = new ArrayList<>();

    /**
     * Adds a player to the first eleven if there are fewer than 11 players.
     * Also ensures the player is added to the team's overall players list and sets their team reference.
     * @param player the player to add to the first eleven.
     */
    public void addFirstElevenPlayer(Player player) {
        if (firstEleven.size() < 11) {
            if (!players.contains(player)) {
                players.add(player);
                player.setTeam(this);
            }
            firstEleven.add(player);
        }
    }

    /**
     * Adds a player to the spare team.
     * Also ensures the player is added to the team's overall players list and sets their team reference.
     * @param player the player to add to the spare team.
     */
    public void addSpareTeamPlayer(Player player) {
        if (!players.contains(player)) {
            players.add(player);
            player.setTeam(this);
        }
        spareTeam.add(player);
    }

    /**
     * Adds an announcement to the team's records.
     * @param announcement the announcement to add.
     */
    public void addAnnouncement(Announcement announcement) {
        announcements.add(announcement);
    }

    /**
     * Calculates the total number of valid goal-scoring announcements made by starting eleven forwards.
     * @return Total count of SCORE announcements by FORWARD players in first eleven
     */
    public int calculateTotalGoalScoringAnnouncementsForFirstEleven() {
        return (int) announcements.stream()
            .filter(a -> a.getType() == AnnouncementType.SCORE)
            .filter(a -> firstEleven.contains(a.getPlayer()))
            .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
            .count();
    }

    /**
     * Finds the midfielder with the highest player number
     * @return Midfielder with highest number, null if no midfielders exist
     */
    public Player findMidfielderWithHighestNumber() {
        return players.stream()
            .filter(p -> p.getPosition() == Position.MIDFIELD)
            .max((p1, p2) -> Integer.compare(p1.getNumber(), p2.getNumber()))
            .orElse(null);
    }

    /**
     * Calculates average age of spare team players
     * @return Average age as double, 0.0 if spare team is empty
     */
    public double calculateAverageAgeOfSpareTeam() {
        if (spareTeam.isEmpty()) return 0.0;
        return spareTeam.stream()
            .mapToInt(Player::getAge)
            .average()
            .orElse(0.0);
    }

    /**
     * Counts goal-saving announcements made by goalkeepers
     * @return Total count of SAVE announcements by GOALKEEPER players
     */
    public int calculateGoalSavingAnnouncementsByGoalkeeper() {
        return (int) announcements.stream()
            .filter(a -> a.getType() == AnnouncementType.SAVE)
            .filter(a -> a.getPlayer().getPosition() == Position.GOALKEEPER)
            .count();
    }

    /**
     * Calculates total announcements made by forwards (SCORE type)
     * @return Total count of SCORE announcements by FORWARD players
     */
    public int calculateTotalAnnouncementsForForwardPlayers() {
        return (int) announcements.stream()
            .filter(a -> a.getType() == AnnouncementType.SCORE)
            .filter(a -> a.getPlayer().getPosition() == Position.FORWARD)
            .count();
    }

    // Getters and setters
    public List<Player> getFirstEleven() { return firstEleven; }
    public void setFirstEleven(List<Player> firstEleven) { this.firstEleven = firstEleven; }
    public List<Player> getSpareTeam() { return spareTeam; }
    public void setSpareTeam(List<Player> spareTeam) { this.spareTeam = spareTeam; }
    public List<Player> getPlayers() { return players; }
    public void setPlayers(List<Player> players) { this.players = players; }
    public List<Announcement> getAnnouncements() { return announcements; }
    public void setAnnouncements(List<Announcement> announcements) { this.announcements = announcements; }
}

enum Position {
    FORWARD, MIDFIELD, DEFENSE, GOALKEEPER
}

enum AnnouncementType {
    SCORE, SAVE
}

class Announcement {
    private Date time;
    private AnnouncementType type;
    private Player player;

    // Getters and setters
    public Date getTime() { return time; }
    public void setTime(Date time) { this.time = time; }
    public AnnouncementType getType() { return type; }
    public void setType(AnnouncementType type) { this.type = type; }
    public Player getPlayer() { return player; }
    public void setPlayer(Player player) { this.player = player; }
}

class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private FootballTeam team;

    /**
     * Records a goal announcement if player is a forward
     * @return Goal announcement message or empty string
     */
    public String scoreGoal() {
        if (position == Position.FORWARD && team != null) {
            Announcement a = new Announcement();
            a.setType(AnnouncementType.SCORE);
            a.setPlayer(this);
            a.setTime(new Date());
            team.addAnnouncement(a);
            return "Player " + number + " " + name + " scored a goal!";
        }
        return "";
    }

    /**
     * Records a save announcement if player is a goalkeeper
     * @return Save announcement message or empty string
     */
    public String saveGoal() {
        if (position == Position.GOALKEEPER && team != null) {
            Announcement a = new Announcement();
            a.setType(AnnouncementType.SAVE);
            a.setPlayer(this);
            a.setTime(new Date());
            team.addAnnouncement(a);
            return "Goalkeeper " + number + " " + name + " saved the goal!";
        }
        return "";
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
    public FootballTeam getTeam() { return team; }
    public void setTeam(FootballTeam team) { this.team = team; }
}
/*=== COMPILE LOG ===
2025-06-27 12:47:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
