import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Date;

// Other required imports
public class ArtworkTest {    
    // Do not generate @Before public void setUp() {...}

    @org.junit.Test
    public void tc1_CalculateTotalArtworkPriceForASingleArtwork() {
        // Test logic (implement test case 1 set up)
        Artist artist = new Artist("Alice", "1234567890", "A001", "alice@example.com", "123 Art St", Gender.FEMALE);
        Artwork artwork = new Artwork("Sunset Painting", "A beautiful sunset painting", ArtworkCategory.PAINTING, 500);
        artist.addArtwork(artwork);
        
        // Assertions
        assertEquals("Total artwork price mismatch", 500.0, artist.calculateTotalPrice(), 0.01); // Testing: calculateTotalPrice(): double
    }

    @org.junit.Test
    public void tc2_CalculateTotalArtworkPriceWithMultipleArtworks() {
        // Test logic (implement test case 2 set up)
        Artist artist = new Artist("Bob", "0987654321", "A002", "bob@example.com", "456 Art St", Gender.MALE);
        Artwork artwork1 = new Artwork("Starry Night", "A starry night scene", ArtworkCategory.PAINTING, 1200);
        Artwork artwork2 = new Artwork("Ocean View", "A beautiful ocean view", ArtworkCategory.PAINTING, 800);
        artist.addArtwork(artwork1);
        artist.addArtwork(artwork2);
        
        // Assertions
        assertEquals("Total artwork price mismatch", 2000.0, artist.calculateTotalPrice(), 0.01); // Testing: calculateTotalPrice(): double
    }

    @org.junit.Test
    public void tc3_CalculateTotalArtworkPriceWithZeroArtworks() {
        // Test logic (implement test case 3 set up)
        Artist artist = new Artist("Charlie", "1357924680", "A003", "charlie@example.com", "789 Art St", Gender.MALE);
        // The artist "Charlie" has no artworks listed.

        // Assertions
        assertEquals("Total artwork price mismatch", 0.0, artist.calculateTotalPrice(), 0.01); // Testing: calculateTotalPrice(): double
    }

    @org.junit.Test
    public void tc4_CalculateTotalArtworkPriceForArtworksWithDifferentPrices() {
        // Test logic (implement test case 4 set up)
        Artist artist = new Artist("Diana", "2468135790", "A004", "diana@example.com", "321 Art St", Gender.FEMALE);
        Artwork artwork1 = new Artwork("Marble Sculpture", "A beautiful marble sculpture", ArtworkCategory.SCULPTURE, 2500);
        Artwork artwork2 = new Artwork("Wooden Carving", "An intricate wooden carving", ArtworkCategory.SCULPTURE, 1500);
        Artwork artwork3 = new Artwork("Abstract Art", "A modern abstract art piece", ArtworkCategory.PAINTING, 300);
        artist.addArtwork(artwork1);
        artist.addArtwork(artwork2);
        artist.addArtwork(artwork3);
        
        // Assertions
        assertEquals("Total artwork price mismatch", 4300.0, artist.calculateTotalPrice(), 0.01); // Testing: calculateTotalPrice(): double
    }

    @org.junit.Test
    public void tc5_CalculateTotalArtworkPriceForAnArtistWithArtworksOfZeroPrice() {
        // Test logic (implement test case 5 set up)
        Artist artist = new Artist("Eve", "9876543210", "A005", "eve@example.com", "654 Art St", Gender.FEMALE);
        Artwork artwork1 = new Artwork("Sketch", "A free sketch", ArtworkCategory.PAINTING, 0);
        Artwork artwork2 = new Artwork("Portrait", "A beautiful portrait", ArtworkCategory.PAINTING, 1500);
        artist.addArtwork(artwork1);
        artist.addArtwork(artwork2);
        
        // Assertions
        assertEquals("Total artwork price mismatch", 1500.0, artist.calculateTotalPrice(), 0.01); // Testing: calculateTotalPrice(): double
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.011

OK (5 tests)


*/
