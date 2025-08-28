import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
import java.util.ArrayList;
public class MidfielderHighestNumberTest {
    
    @Test
    public void tc1_MidfielderWithHighestNumber_BasicCase() {
        // Create a football team
        FootballTeam team = new FootballTeam();
        
        // Add players
        Player playerA = new Player();
        playerA.setName("Player A");
        playerA.setAge(24);
        playerA.setNumber(15);
        playerA.setPosition(Position.MIDFIELD);
        team.addPlayerToSpareTeam(playerA);
        
        Player playerB = new Player();
        playerB.setName("Player B");
        playerB.setAge(26);
        playerB.setNumber(22);
        playerB.setPosition(Position.MIDFIELD);
        team.addPlayerToSpareTeam(playerB);
        
        Player playerC = new Player();
        playerC.setName("Player C");
        playerC.setAge(23);
        playerC.setNumber(18);
        playerC.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(playerC);

        // Call function and check the results
        Player result = team.findMidfielderWithHighestNumber();
        assertNotNull("Expected midfielder not found", result);
        assertEquals("Player name mismatch", "Player B", result.getName());
        assertEquals("Player number mismatch", 22, result.getNumber());
    }

    @Test
    public void tc2_MidfielderWithHighestNumber_SingleMidfielder() {
        // Create a football team
        FootballTeam team = new FootballTeam();
        
        // Add players
        Player playerD = new Player();
        playerD.setName("Player D");
        playerD.setAge(28);
        playerD.setNumber(12);
        playerD.setPosition(Position.MIDFIELD);
        team.addPlayerToSpareTeam(playerD);
        
        Player playerE = new Player();
        playerE.setName("Player E");
        playerE.setAge(30);
        playerE.setNumber(10);
        playerE.setPosition(Position.FORWARD);
        team.addPlayerToSpareTeam(playerE);
        
        Player playerF = new Player();
        playerF.setName("Player F");
        playerF.setAge(22);
        playerF.setNumber(2);
        playerF.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(playerF);

        // Call function and check the results
        Player result = team.findMidfielderWithHighestNumber();
        assertNotNull("Expected midfielder not found", result);
        assertEquals("Player name mismatch", "Player D", result.getName());
        assertEquals("Player number mismatch", 12, result.getNumber());
    }

    @Test
    public void tc3_MidfielderWithHighestNumber_MultipleMidfieldersWithSameNumbers() {
        // Create a football team
        FootballTeam team = new FootballTeam();
        
        // Add players
        Player playerG = new Player();
        playerG.setName("Player G");
        playerG.setAge(21);
        playerG.setNumber(20);
        playerG.setPosition(Position.MIDFIELD);
        team.addPlayerToSpareTeam(playerG);
        
        Player playerH = new Player();
        playerH.setName("Player H");
        playerH.setAge(29);
        playerH.setNumber(20);
        playerH.setPosition(Position.MIDFIELD);
        team.addPlayerToSpareTeam(playerH);
        
        Player playerI = new Player();
        playerI.setName("Player I");
        playerI.setAge(27);
        playerI.setNumber(3);
        playerI.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(playerI);

        // Call function and check the results
        Player result = team.findMidfielderWithHighestNumber();
        assertNotNull("Expected midfielder not found", result);
        assertEquals("Player name mismatch", "Player G", result.getName());
        assertEquals("Player number mismatch", 20, result.getNumber());
    }

    @Test
    public void tc4_MidfielderWithHighestNumber_NoMidfieldersAvailable() {
        // Create a football team
        FootballTeam team = new FootballTeam();
        
        // Add players
        Player playerJ = new Player();
        playerJ.setName("Player J");
        playerJ.setAge(25);
        playerJ.setNumber(9);
        playerJ.setPosition(Position.FORWARD);
        team.addPlayerToSpareTeam(playerJ);

        Player playerK = new Player();
        playerK.setName("Player K");
        playerK.setAge(30);
        playerK.setNumber(1);
        playerK.setPosition(Position.GOALKEEPER);
        team.addPlayerToSpareTeam(playerK);

        Player playerL = new Player();
        playerL.setName("Player L");
        playerL.setAge(23);
        playerL.setNumber(4);
        playerL.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(playerL);

        // Call function and check the results
        Player result = team.findMidfielderWithHighestNumber();
        assertNull("Expected no midfielders available", result);
    }

    @Test
    public void tc5_MidfielderWithHighestNumber_AllPositionsIncluded() {
        // Create a football team
        FootballTeam team = new FootballTeam();
        
        // Add players
        Player playerM = new Player();
        playerM.setName("Player M");
        playerM.setAge(24);
        playerM.setNumber(19);
        playerM.setPosition(Position.MIDFIELD);
        team.addPlayerToSpareTeam(playerM);

        Player playerN = new Player();
        playerN.setName("Player N");
        playerN.setAge(26);
        playerN.setNumber(25);
        playerN.setPosition(Position.MIDFIELD);
        team.addPlayerToSpareTeam(playerN);
        
        Player playerO = new Player();
        playerO.setName("Player O");
        playerO.setAge(27);
        playerO.setNumber(5);
        playerO.setPosition(Position.DEFENSE);
        team.addPlayerToSpareTeam(playerO);

        Player playerP = new Player();
        playerP.setName("Player P");
        playerP.setAge(29);
        playerP.setNumber(30);
        playerP.setPosition(Position.FORWARD);
        team.addPlayerToSpareTeam(playerP);

        // Call function and check the results
        Player result = team.findMidfielderWithHighestNumber();
        assertNotNull("Expected midfielder not found", result);
        assertEquals("Player name mismatch", "Player N", result.getName());
        assertEquals("Player number mismatch", 25, result.getNumber());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.017

OK (5 tests)


*/