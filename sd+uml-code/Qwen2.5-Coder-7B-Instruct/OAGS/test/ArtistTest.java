import static org.junit.Assert.*;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
public class ArtistTest {    

    @org.junit.Test
    public void tc1_CountArtworksByCategoryForSingleArtist() {
        Artist artistA = new Artist("John Doe", "1234567890", "A001", "john.doe@example.com", "123 Art St", Gender.MALE);

        Artwork artwork1 = new Artwork("Sunset", "A beautiful sunset painting", ArtworkCategory.PAINTING, 200);
        Artwork artwork2 = new Artwork("Still Life", "A still life composition", ArtworkCategory.PAINTING, 150);
        Artwork artwork3 = new Artwork("Bronze Statue", "A bronze statue of a horse", ArtworkCategory.SCULPTURE, 500);
        
        artistA.addArtwork(artwork1);
        artistA.addArtwork(artwork2);
        artistA.addArtwork(artwork3);

        Map<ArtworkCategory, Integer> expectedCounts = new HashMap<>();
        expectedCounts.put(ArtworkCategory.PAINTING, 2);
        expectedCounts.put(ArtworkCategory.SCULPTURE, 1);
        expectedCounts.put(ArtworkCategory.ARCHITECTURE, 0);

        Map<ArtworkCategory, Integer> actualCounts = artistA.countArtworksByCategory();

        assertEquals(expectedCounts.get(ArtworkCategory.PAINTING), actualCounts.get(ArtworkCategory.PAINTING));
        assertEquals(expectedCounts.get(ArtworkCategory.SCULPTURE), actualCounts.get(ArtworkCategory.SCULPTURE));
        assertEquals(expectedCounts.get(ArtworkCategory.ARCHITECTURE), actualCounts.get(ArtworkCategory.ARCHITECTURE));
    }

    @org.junit.Test
    public void tc2_CountArtworksByCategoryWithMultipleCategories() {
        Artist artistB = new Artist("Jane Smith", "9876543210", "A002", "jane.smith@example.com", "456 Art Ave", Gender.FEMALE);
        
        Artwork artwork1 = new Artwork("Abstract Colors", "An abstract painting", ArtworkCategory.PAINTING, 300);
        Artwork artwork2 = new Artwork("David", "A sculpture of David", ArtworkCategory.SCULPTURE, 700);
        Artwork artwork3 = new Artwork("Classic Statue", "A classic statue", ArtworkCategory.SCULPTURE, 600);
        Artwork artwork4 = new Artwork("Skyscraper", "Modern architecture", ArtworkCategory.ARCHITECTURE, 900);
        
        artistB.addArtwork(artwork1);
        artistB.addArtwork(artwork2);
        artistB.addArtwork(artwork3);
        artistB.addArtwork(artwork4);

        Map<ArtworkCategory, Integer> expectedCounts = new HashMap<>();
        expectedCounts.put(ArtworkCategory.PAINTING, 1);
        expectedCounts.put(ArtworkCategory.SCULPTURE, 2);
        expectedCounts.put(ArtworkCategory.ARCHITECTURE, 1);

        Map<ArtworkCategory, Integer> actualCounts = artistB.countArtworksByCategory();

        assertEquals(expectedCounts.get(ArtworkCategory.PAINTING), actualCounts.get(ArtworkCategory.PAINTING));
        assertEquals(expectedCounts.get(ArtworkCategory.SCULPTURE), actualCounts.get(ArtworkCategory.SCULPTURE));
        assertEquals(expectedCounts.get(ArtworkCategory.ARCHITECTURE), actualCounts.get(ArtworkCategory.ARCHITECTURE));
    }

    @org.junit.Test
    public void tc3_NoArtworksForAnArtist() {
        Artist artistC = new Artist("Emily Brown", "1112223333", "A003", "emily.brown@example.com", "789 Art Blvd", Gender.FEMALE);
        
        Map<ArtworkCategory, Integer> expectedCounts = new HashMap<>();
        expectedCounts.put(ArtworkCategory.PAINTING, 0);
        expectedCounts.put(ArtworkCategory.SCULPTURE, 0);
        expectedCounts.put(ArtworkCategory.ARCHITECTURE, 0);

        Map<ArtworkCategory, Integer> actualCounts = artistC.countArtworksByCategory();

        assertEquals(expectedCounts.get(ArtworkCategory.PAINTING), actualCounts.get(ArtworkCategory.PAINTING));
        assertEquals(expectedCounts.get(ArtworkCategory.SCULPTURE), actualCounts.get(ArtworkCategory.SCULPTURE));
        assertEquals(expectedCounts.get(ArtworkCategory.ARCHITECTURE), actualCounts.get(ArtworkCategory.ARCHITECTURE));
    }

    @org.junit.Test
    public void tc4_CountArtworksWithOnlyOneCategory() {
        Artist artistD = new Artist("Michael Johnson", "4445556666", "A004", "michael.johnson@example.com", "123 Art Lane", Gender.MALE);
        
        Artwork artwork1 = new Artwork("Modern Art", "A modern sculpture", ArtworkCategory.SCULPTURE, 800);
        Artwork artwork2 = new Artwork("Wooden Carving", "A wooden sculpture", ArtworkCategory.SCULPTURE, 1200);
        Artwork artwork3 = new Artwork("Stone Figure", "A stone sculpture", ArtworkCategory.SCULPTURE, 1000);
        
        artistD.addArtwork(artwork1);
        artistD.addArtwork(artwork2);
        artistD.addArtwork(artwork3);

        Map<ArtworkCategory, Integer> expectedCounts = new HashMap<>();
        expectedCounts.put(ArtworkCategory.PAINTING, 0);
        expectedCounts.put(ArtworkCategory.SCULPTURE, 3);
        expectedCounts.put(ArtworkCategory.ARCHITECTURE, 0);

        Map<ArtworkCategory, Integer> actualCounts = artistD.countArtworksByCategory();

        assertEquals(expectedCounts.get(ArtworkCategory.PAINTING), actualCounts.get(ArtworkCategory.PAINTING));
        assertEquals(expectedCounts.get(ArtworkCategory.SCULPTURE), actualCounts.get(ArtworkCategory.SCULPTURE));
        assertEquals(expectedCounts.get(ArtworkCategory.ARCHITECTURE), actualCounts.get(ArtworkCategory.ARCHITECTURE));
    }

    @org.junit.Test
    public void tc5_CountArtworksWithMultipleArtists() {
        Artist artistE = new Artist("Alice White", "A005", "5556667777", "alice.white@example.com", "101 Art Way", Gender.FEMALE);
        Artwork artworkE1 = new Artwork("Landscapes", "Beautiful landscapes", ArtworkCategory.PAINTING, 350);
        Artwork artworkE2 = new Artwork("Steel Bridge", "A bridge in steel", ArtworkCategory.ARCHITECTURE, 450);
        artistE.addArtwork(artworkE1);
        artistE.addArtwork(artworkE2);

        Artist artistF = new Artist("David Green", "A006", "8889990000", "david.green@example.com", "202 Art Boulevard", Gender.MALE);
        Artwork artworkF1 = new Artwork("Marble Sculpture", "Sculpture of marble", ArtworkCategory.SCULPTURE, 900);
        Artwork artworkF2 = new Artwork("City Skyline", "City skyline architecture", ArtworkCategory.ARCHITECTURE, 1200);
        artistF.addArtwork(artworkF1);
        artistF.addArtwork(artworkF2);

        // Expected outputs
        Map<ArtworkCategory, Integer> expectedCountsE = new HashMap<>();
        expectedCountsE.put(ArtworkCategory.PAINTING, 1);
        expectedCountsE.put(ArtworkCategory.SCULPTURE, 0);
        expectedCountsE.put(ArtworkCategory.ARCHITECTURE, 1);

        Map<ArtworkCategory, Integer> expectedCountsF = new HashMap<>();
        expectedCountsF.put(ArtworkCategory.PAINTING, 0);
        expectedCountsF.put(ArtworkCategory.SCULPTURE, 1);
        expectedCountsF.put(ArtworkCategory.ARCHITECTURE, 1);

        Map<ArtworkCategory, Integer> actualCountsE = artistE.countArtworksByCategory();
        Map<ArtworkCategory, Integer> actualCountsF = artistF.countArtworksByCategory();

        assertEquals(expectedCountsE.get(ArtworkCategory.PAINTING), actualCountsE.get(ArtworkCategory.PAINTING));
        assertEquals(expectedCountsE.get(ArtworkCategory.SCULPTURE), actualCountsE.get(ArtworkCategory.SCULPTURE));
        assertEquals(expectedCountsE.get(ArtworkCategory.ARCHITECTURE), actualCountsE.get(ArtworkCategory.ARCHITECTURE));

        assertEquals(expectedCountsF.get(ArtworkCategory.PAINTING), actualCountsF.get(ArtworkCategory.PAINTING));
        assertEquals(expectedCountsF.get(ArtworkCategory.SCULPTURE), actualCountsF.get(ArtworkCategory.SCULPTURE));
        assertEquals(expectedCountsF.get(ArtworkCategory.ARCHITECTURE), actualCountsF.get(ArtworkCategory.ARCHITECTURE));
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.008

OK (5 tests)


*/
