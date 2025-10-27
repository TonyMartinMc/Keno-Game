import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

class DrawingResultsTest {

    private DrawingResults results;

    @BeforeEach
    void setUp() {
        results = new DrawingResults(1);
    }

    @Test
    @DisplayName("Test drawing results initializes with drawing number")
    void testInitializesWithDrawingNumber() {
        assertEquals(1, results.getDrawingNumber());
    }

    @Test
    @DisplayName("Test set and get drawn numbers")
    void testSetAndGetDrawnNumbers() {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(10);
        numbers.add(15);
        
        results.setDrawnNumbers(numbers);
        assertEquals(3, results.getDrawnNumbers().size());
        assertTrue(results.getDrawnNumbers().contains(5));
    }

    @Test
    @DisplayName("Test drawn numbers returns copy")
    void testDrawnNumbersReturnsCopy() {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        results.setDrawnNumbers(numbers);
        
        ArrayList<Integer> retrieved = results.getDrawnNumbers();
        retrieved.add(99);
        
        assertEquals(1, results.getDrawnNumbers().size());
    }

    @Test
    @DisplayName("Test set and get matched numbers")
    void testSetAndGetMatchedNumbers() {
        Set<Integer> matched = new HashSet<>();
        matched.add(7);
        matched.add(14);
        
        results.setMatchedNumbers(matched);
        assertEquals(2, results.getMatchedNumbers().size());
        assertTrue(results.getMatchedNumbers().contains(7));
    }

    @Test
    @DisplayName("Test matched numbers returns copy")
    void testMatchedNumbersReturnsCopy() {
        Set<Integer> matched = new HashSet<>();
        matched.add(7);
        results.setMatchedNumbers(matched);
        
        Set<Integer> retrieved = results.getMatchedNumbers();
        retrieved.add(99);
        
        assertEquals(1, results.getMatchedNumbers().size());
    }

    @Test
    @DisplayName("Test get match count")
    void testGetMatchCount() {
        Set<Integer> matched = new HashSet<>();
        matched.add(1);
        matched.add(2);
        matched.add(3);
        
        results.setMatchedNumbers(matched);
        assertEquals(3, results.getMatchCount());
    }

    @Test
    @DisplayName("Test match count zero initially")
    void testMatchCountZeroInitially() {
        assertEquals(0, results.getMatchCount());
    }

    @Test
    @DisplayName("Test set and get winnings")
    void testSetAndGetWinnings() {
        results.setWinnings(100);
        assertEquals(100, results.getWinnings());
    }

    @Test
    @DisplayName("Test winnings zero initially")
    void testWinningsZeroInitially() {
        assertEquals(0, results.getWinnings());
    }

    @Test
    @DisplayName("Test drawing number preserved")
    void testDrawingNumberPreserved() {
        DrawingResults results2 = new DrawingResults(5);
        assertEquals(5, results2.getDrawingNumber());
    }
}