import static org.junit.Assert.assertEquals;
import org.junit.Test;
public class CalculateAverageAgeOfSpareTeamTest {
    private FootballTeam team;
    private Player player1, player2, player3, player4, player5;
    
    @Test
    public void testAverageAgeWithAllPlayers() {
        // SetUp
        team = new FootballTeam();
        
        player1 = new Player();
        player1.setName("John");
        player1.setAge(25);
        player1.setPosition(Position.MIDFIELD);
        
        player2 = new Player();
        player2.setName("Alex");
        player2.setAge(28);
        player2.setPosition(Position.FORWARD);
        
        player3 = new Player();
        player3.setName("Sam");
        player3.setAge(30);
        player3.setPosition(Position.DEFENSE);
        
        player4 = new Player();
        player4.setName("Mike");
        player4.setAge(26);
        player4.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(player4);
        
        player5 = new Player();
        player5.setName("Karl");
        player5.setAge(24);
        player5.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(player5);

        team.addPlayerToFirstEleven(player1);
        team.addPlayerToFirstEleven(player2);
        team.addPlayerToFirstEleven(player3);

        // Testing: calculateAverageAgeOfSpareTeam()
        double averageAge = team.calculateAverageAgeOfSpareTeam();
        
        // Assertions
        assertEquals("Average age calculation failed", 25.0, averageAge, 0.01);
    }
    
    @Test
    public void testAverageAgeWithNoSparePlayers() {
        // SetUp
        team = new FootballTeam();
        
        player1 = new Player();
        player1.setName("John");
        player1.setAge(25);
        player1.setPosition(Position.MIDFIELD);
        
        player2 = new Player();
        player2.setName("Alex");
        player2.setAge(28);
        player2.setPosition(Position.FORWARD);
        
        player3 = new Player();
        player3.setName("Sam");
        player3.setAge(30);
        player3.setPosition(Position.DEFENSE);
        
        team.addPlayerToFirstEleven(player1);
        team.addPlayerToFirstEleven(player2);
        team.addPlayerToFirstEleven(player3);

        // Testing: calculateAverageAgeOfSpareTeam()
        double averageAge = team.calculateAverageAgeOfSpareTeam();
        
        // Assertions
        assertEquals("Average age calculation failed with no spare players", 0.0, averageAge, 0.01);
    }
    
    @Test
    public void testAverageAgeWithMixedAgeSparePlayers() {
        // SetUp
        team = new FootballTeam();
        
        player1 = new Player();
        player1.setName("John");
        player1.setAge(20);
        player1.setPosition(Position.MIDFIELD);
        
        player2 = new Player();
        player2.setName("Alex");
        player2.setAge(32);
        player2.setPosition(Position.FORWARD);
        
        player3 = new Player();
        player3.setName("Sam");
        player3.setAge(29);
        player3.setPosition(Position.DEFENSE);
        
        player4 = new Player();
        player4.setName("Mike");
        player4.setAge(35);
        player4.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(player4);
        
        player5 = new Player();
        player5.setName("Linda");
        player5.setAge(22);
        player5.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(player5);

        // Testing: calculateAverageAgeOfSpareTeam()
        double averageAge = team.calculateAverageAgeOfSpareTeam();
        
        // Assertions
        assertEquals("Average age calculation failed with mixed age spare players", 28.5, averageAge, 0.01);
    }

    @Test
    public void testAverageAgeWithOneSparePlayer() {
        // SetUp
        team = new FootballTeam();
        
        player1 = new Player();
        player1.setName("John");
        player1.setAge(27);
        player1.setPosition(Position.MIDFIELD);
        
        player2 = new Player();
        player2.setName("Alex");
        player2.setAge(29);
        player2.setPosition(Position.FORWARD);
        
        player3 = new Player();
        player3.setName("Sam");
        player3.setAge(23);
        player3.setPosition(Position.DEFENSE);
        
        player4 = new Player();
        player4.setName("Mike");
        player4.setAge(31);
        player4.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(player4);

        // Testing: calculateAverageAgeOfSpareTeam()
        double averageAge = team.calculateAverageAgeOfSpareTeam();
        
        // Assertions
        assertEquals("Average age calculation failed with one spare player", 31.0, averageAge, 0.01);
    }

    @Test
    public void testAverageAgeWithTwoIdenticalAgeSparePlayers() {
        // SetUp
        team = new FootballTeam();
        
        player1 = new Player();
        player1.setName("John");
        player1.setAge(22);
        player1.setPosition(Position.MIDFIELD);
        
        player2 = new Player();
        player2.setName("Alex");
        player2.setAge(30);
        player2.setPosition(Position.FORWARD);
        
        player3 = new Player();
        player3.setName("Sam");
        player3.setAge(28);
        player3.setPosition(Position.DEFENSE);
        
        player4 = new Player();
        player4.setName("Mike");
        player4.setAge(27);
        player4.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(player4);
        
        player5 = new Player();
        player5.setName("Karl");
        player5.setAge(27);
        player5.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(player5);

        // Testing: calculateAverageAgeOfSpareTeam()
        double averageAge = team.calculateAverageAgeOfSpareTeam();
        
        // Assertions
        assertEquals("Average age calculation failed with two identical age spare players", 27.0, averageAge, 0.01);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.007

OK (5 tests)


*/