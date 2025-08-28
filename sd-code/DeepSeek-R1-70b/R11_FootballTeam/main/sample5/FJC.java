 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE
}

 class Player {
    private String name;
    private int age;
    private int number;
    private Position position;
    private boolean isGoalkeeper;
    private int announcementCount;

public Player() {
        this.announcementCount = 0;
    }
    public Player(String name, int age, int number, Position position, boolean isGoalkeeper) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.isGoalkeeper = isGoalkeeper;
        this.announcementCount = 0;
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

    public boolean isGoalkeeper() {
        return isGoalkeeper;
    }

    public void setGoalkeeper(boolean goalkeeper) {
        isGoalkeeper = goalkeeper;
    }

    public int getAnnouncementCount() {
        return announcementCount;
    }

    public void setAnnouncementCount(int announcementCount) {
        this.announcementCount = announcementCount;
    }
}

 class FootballTeam {
    private java.util.List<Player> startingEleven;
    private java.util.List<Player> spareTeam;

    public FootballTeam() {
        this.startingEleven = new java.util.ArrayList<>();
        this.spareTeam = new java.util.ArrayList<>();
    }

    public java.util.List<Player> getStartingEleven() {
        return startingEleven;
    }

    public void setStartingEleven(java.util.List<Player> startingEleven) {
        this.startingEleven = startingEleven;
    }

    public java.util.List<Player> getSpareTeam() {
        return spareTeam;
    }

    public void setSpareTeam(java.util.List<Player> spareTeam) {
        this.spareTeam = spareTeam;
    }

    public void addToStartingEleven(Player player) {
        if (!startingEleven.contains(player) && !spareTeam.contains(player)) {
            startingEleven.add(player);
        }
    }

    public void addToSpareTeam(Player player) {
        if (!startingEleven.contains(player) && !spareTeam.contains(player)) {
            spareTeam.add(player);
        }
    }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven players who are forwards.
     * @return The total count of announcements.
     */
    public int calculateStartingForwardsAnnouncements() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getAnnouncementCount();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder with the highest number within all players of the team.
     * @return The midfielder with the highest number, or null if none found.
     */
    public Player findHighestNumberMidfielder() {
        Player highest = null;
        int maxNumber = -1;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > maxNumber) {
                    maxNumber = player.getNumber();
                    highest = player;
                }
            }
        }
        for (Player player : spareTeam) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > maxNumber) {
                    maxNumber = player.getNumber();
                    highest = player;
                }
            }
        }
        return highest;
    }

    /**
     * Compute the average age of the spare team players.
     * @return The average age as a floating-point number.
     */
    public double calculateSpareTeamAverageAge() {
        if (spareTeam.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Player player : spareTeam) {
            sum += player.getAge();
        }
        return (double) sum / spareTeam.size();
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total count of goal-saving announcements.
     */
    public int countGoalkeeperSaves() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.DEFENSE && player.isGoalkeeper()) {
                total += player.getAnnouncementCount();
            }
        }
        for (Player player : spareTeam) {
            if (player.getPosition() == Position.DEFENSE && player.isGoalkeeper()) {
                total += player.getAnnouncementCount();
            }
        }
        return total;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total count of announcements.
     */
    public int countAllForwardsAnnouncements() {
        int total = 0;
        for (Player player : startingEleven) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getAnnouncementCount();
            }
        }
        for (Player player : spareTeam) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getAnnouncementCount();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:53:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
