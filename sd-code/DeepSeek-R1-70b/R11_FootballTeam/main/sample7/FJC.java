import java.util.List;

 enum Position {
    FORWARD,
    MIDFIELD,
    DEFENSE
}

 enum Role {
    STRIKER,
    MIDFIELDER,
    GOALKEEPER,
    DEFENDER
}

 enum TeamStatus {
    STARTING,
    SPARE
}

 class FootballPlayer {
    private String name;
    private int age;
    private int number;
    private Position position;
    private Role role;
    private TeamStatus teamStatus;
    private int goalAnnouncements;
    private int saveAnnouncements;

public FootballPlayer() {
        this.goalAnnouncements = 0;
        this.saveAnnouncements = 0;
    }
    public FootballPlayer(String name, int age, int number, Position position, Role role, TeamStatus teamStatus) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.role = role;
        this.teamStatus = teamStatus;
        this.goalAnnouncements = 0;
        this.saveAnnouncements = 0;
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

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public TeamStatus getTeamStatus() { return teamStatus; }
    public void setTeamStatus(TeamStatus teamStatus) { this.teamStatus = teamStatus; }

    public int getGoalAnnouncements() { return goalAnnouncements; }
    public void setGoalAnnouncements(int goalAnnouncements) { this.goalAnnouncements = goalAnnouncements; }

    public int getSaveAnnouncements() { return saveAnnouncements; }
    public void setSaveAnnouncements(int saveAnnouncements) { this.saveAnnouncements = saveAnnouncements; }

    public void announceGoal() {
        if (this.position == Position.FORWARD) {
            this.goalAnnouncements++;
        }
    }

    public void announceSave() {
        if (this.role == Role.GOALKEEPER) {
            this.saveAnnouncements++;
        }
    }
}

 class FootballTeam {
    private List<FootballPlayer> players;

public FootballTeam() {
    }
    public FootballTeam(List<FootballPlayer> players) {
        this.players = players;
    }

    public List<FootballPlayer> getPlayers() { return players; }
    public void setPlayers(List<FootballPlayer> players) { this.players = players; }

    /**
     * Calculate the total number of goal-scoring announcements for the starting eleven forwards.
     * @return The total number of goal announcements made by starting forwards.
     */
    public int calculateStartingElevenGoalAnnouncements() {
        int total = 0;
        for (FootballPlayer player : players) {
            if (player.getTeamStatus() == TeamStatus.STARTING && player.getPosition() == Position.FORWARD) {
                total += player.getGoalAnnouncements();
            }
        }
        return total;
    }

    /**
     * Identify the midfielder with the highest number.
     * @return The midfielder player with the highest number, or null if no midfielders are found.
     */
    public FootballPlayer identifyMidfielderWithHighestNumber() {
        FootballPlayer maxPlayer = null;
        int maxNumber = -1;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.MIDFIELD) {
                if (player.getNumber() > maxNumber) {
                    maxNumber = player.getNumber();
                    maxPlayer = player;
                }
            }
        }
        return maxPlayer;
    }

    /**
     * Calculate the average age of the spare team players.
     * @return The average age as a floating-point number. Returns 0.0 if the spare team is empty.
     */
    public double calculateAverageAgeSpareTeam() {
        double totalAge = 0.0;
        int count = 0;
        for (FootballPlayer player : players) {
            if (player.getTeamStatus() == TeamStatus.SPARE) {
                totalAge += player.getAge();
                count++;
            }
        }
        return count == 0 ? 0.0 : totalAge / count;
    }

    /**
     * Count the number of goal-saving announcements made by all goalkeepers on the team.
     * @return The total number of save announcements made by goalkeepers.
     */
    public int countGoalkeeperSaveAnnouncements() {
        int total = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.DEFENSE && player.getRole() == Role.GOALKEEPER) {
                total += player.getSaveAnnouncements();
            }
        }
        return total;
    }

    /**
     * Calculate the total number of announcements made by all forwards on the team.
     * @return The total number of goal announcements made by all forwards. Returns 0 if there are no forwards.
     */
    public int calculateTotalForwardAnnouncements() {
        int total = 0;
        for (FootballPlayer player : players) {
            if (player.getPosition() == Position.FORWARD) {
                total += player.getGoalAnnouncements();
            }
        }
        return total;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:51:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
