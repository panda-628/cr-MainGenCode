import java.util.ArrayList;
import java.util.List;

 class Player {
    private int id;
    public String name;
    public int age;
    public int number;
    public String position;

public Player() {
    }
    public Player(int id, String name, int age, int number, String position) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.number = number;
        this.position = position;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public int getNumber() { return number; }
    public String getPosition() { return position; }
}

 class Team {
    private List<Player> startingTeam;
    private List<Player> reserveTeam;

    public Team() {
        this.startingTeam = new ArrayList<>();
        this.reserveTeam = new ArrayList<>();
    }

    public List<Player> getStartingTeam() {
        return startingTeam;
    }

    public List<Player> getReserveTeam() {
        return reserveTeam;
    }

    public void setStartingTeam(List<Player> startingTeam) {
        this.startingTeam = startingTeam;
    }

    public void setReserveTeam(List<Player> reserveTeam) {
        this.reserveTeam = reserveTeam;
    }

    public int countScoreAnnouncements() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("forward")) {
                count++;
            }
        }
        return count;
    }

    public Player findMidfielderWithHighestNumber() {
        if (startingTeam.isEmpty()) {
            return null;
        }
        Player maxPlayer = startingTeam.get(0);
        for (Player p : startingTeam) {
            if (p.position.equals("midfield") && p.number > maxPlayer.number) {
                maxPlayer = p;
            }
        }
        return maxPlayer;
    }

    public double calculateAverageAgeOfReserve() {
        if (reserveTeam.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Player p : reserveTeam) {
            sum += p.age;
        }
        return sum / reserveTeam.size();
    }

    public int countGoalkeeperAnnouncements() {
        int count = 0;
        for (Player p : startingTeam) {
            if (p.position.equals("goalkeeper")) {
                count++;
            }
        }
        return count;
    }

    public int countTotalForwardAnnouncements() {
        int count = 0;
        List<Player> allForwards = new ArrayList<>();
        allForwards.addAll(startingTeam);
        allForwards.addAll(reserveTeam);
        for (Player p : allForwards) {
            if (p.position.equals("forward")) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:47:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
