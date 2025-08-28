import java.util.ArrayList;
import java.util.List;

 class Player {
    private String name;
    private int age;
    private int number;
    private String position;
    private Team team;

public Player() {
    }
    public Player(String name, int age, int number, String position, Team team) {
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
        this.team = team;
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    @Override
    public String toString() {
        return String.format("Player: %s, Age: %d, Number: %d, Position: %s, Team: %s",
                name, age, number, position, team);
    }
}

 class Team {
    private List<Player> players = new ArrayList<>();
    private List<Player> reserveTeam = new ArrayList<>();
    private String name;

    public Team(String name) {
        this.name = name;
    }

    public Player[] getPlayers() {
        return players.toArray(new Player[0]);
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void removePlayer(Player player) {
        players.remove(player);
    }

    public List<Player> getReserveTeam() {
        return reserveTeam;
    }

    public void addReservePlayer(Player player) {
        reserveTeam.add(player);
    }

    public void removeReservePlayer(Player player) {
        reserveTeam.remove(player);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int countScoreAnnouncements() {
        int count = 0;
        for (Player p : players) {
            if (p.getPosition().equals("forward")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the midfielder with the highest number. Returns null if no midfielders.
     */
    public Player findMidfielderWithHighestNumber() {
        Player highest = null;
        int maxNumber = -1;
        for (Player p : players) {
            if (p.getPosition().equals("midfielder")) {
                if (p.getNumber() > maxNumber) {
                    maxNumber = p.getNumber();
                    highest = p;
                }
            }
        }
        return highest;
    }

    public double calculateReserveTeamAverageAge() {
        double sum = 0.0;
        int count = 0;
        for (Player p : reserveTeam) {
            sum += p.getAge();
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public int countGoalkeeperAnnouncements() {
        int count = 0;
        for (Player p : players) {
            if (p.getPosition().equals("goalkeeper")) {
                count++;
            }
        }
        return count;
    }

    public int countForwardAnnouncements() {
        int count = 0;
        for (Player p : players) {
            if (p.getPosition().equals("forward")) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return String.format("Team: %s, Players: %d, Reserve: %d",
                name, players.size(), reserveTeam.size());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:44:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
