import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.ArrayList;

class GameLogicTest {

    private GameLogic gameLogic;

    @BeforeEach
    void setUp() {
        gameLogic = new GameLogic();
    }

    @Test
    @DisplayName("Test game logic initializes with bet card")
    void testInitializesWithBetCard() {
        assertNotNull(gameLogic.getBetCard());
    }

    @Test
    @DisplayName("Test total winnings starts at 0")
    void testInitialTotalWinnings() {
        assertEquals(0, gameLogic.getTotalWinnings());
    }

    @Test
    @DisplayName("Test current drawing starts at 0")
    void testInitialCurrentDrawing() {
        assertEquals(0, gameLogic.getCurrentDrawingNumber());
    }

    @Test
    @DisplayName("Test draw numbers returns 20 numbers")
    void testDrawNumbersCount() {
        ArrayList<Integer> drawn = gameLogic.drawNumbers();
        assertEquals(20, drawn.size());
    }

    @Test
    @DisplayName("Test draw numbers has no duplicates")
    void testDrawNumbersNoDuplicates() {
        ArrayList<Integer> drawn = gameLogic.drawNumbers();
        long uniqueCount = drawn.stream().distinct().count();
        assertEquals(20, uniqueCount);
    }

    @Test
    @DisplayName("Test draw numbers are in valid range")
    void testDrawNumbersInRange() {
        ArrayList<Integer> drawn = gameLogic.drawNumbers();
        for (int num : drawn) {
            assertTrue(num >= 1 && num <= 80);
        }
    }

    @Test
    @DisplayName("Test process drawing increments current drawing")
    void testProcessDrawingIncrementsCount() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(50);
        gameLogic.getBetCard().setNumberOfDrawings(1);
        
        gameLogic.processDrawing();
        assertEquals(1, gameLogic.getCurrentDrawingNumber());
    }

    @Test
    @DisplayName("Test process drawing returns results")
    void testProcessDrawingReturnsResults() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(50);
        gameLogic.getBetCard().setNumberOfDrawings(1);
        
        DrawingResults results = gameLogic.processDrawing();
        assertNotNull(results);
    }

    @Test
    @DisplayName("Test process drawing adds to history")
    void testProcessDrawingAddsToHistory() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(50);
        gameLogic.getBetCard().setNumberOfDrawings(2);
        
        gameLogic.processDrawing();
        assertEquals(1, gameLogic.getDrawingHistory().size());
    }

    @Test
    @DisplayName("Test all drawings complete when count matches")
    void testAllDrawingsComplete() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(50);
        gameLogic.getBetCard().setNumberOfDrawings(1);
        
        assertFalse(gameLogic.allDrawingsComplete());
        gameLogic.processDrawing();
        assertTrue(gameLogic.allDrawingsComplete());
    }

    @Test
    @DisplayName("Test all drawings not complete when more remain")
    void testAllDrawingsNotComplete() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(50);
        gameLogic.getBetCard().setNumberOfDrawings(3);
        
        gameLogic.processDrawing();
        assertFalse(gameLogic.allDrawingsComplete());
    }

    @Test
    @DisplayName("Test get last drawing results")
    void testGetLastDrawingResults() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(50);
        gameLogic.getBetCard().setNumberOfDrawings(2);
        
        gameLogic.processDrawing();
        DrawingResults last = gameLogic.getLastDrawingResults();
        assertNotNull(last);
        assertEquals(1, last.getDrawingNumber());
    }

    @Test
    @DisplayName("Test last drawing results null when no drawings")
    void testLastDrawingResultsNullInitially() {
        assertNull(gameLogic.getLastDrawingResults());
    }

    @Test
    @DisplayName("Test bet card valid when complete")
    void testBetCardValidWhenComplete() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(25);
        assertTrue(gameLogic.isBetCardValid());
    }

    @Test
    @DisplayName("Test bet card invalid when incomplete")
    void testBetCardInvalidWhenIncomplete() {
        gameLogic.getBetCard().setNumberOfSpots(4);
        gameLogic.getBetCard().addNumber(25);
        assertFalse(gameLogic.isBetCardValid());
    }

    @Test
    @DisplayName("Test reset game clears drawing count")
    void testResetGameClearsDrawingCount() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(50);
        gameLogic.processDrawing();
        
        gameLogic.resetGame();
        assertEquals(0, gameLogic.getCurrentDrawingNumber());
    }

    @Test
    @DisplayName("Test reset game clears history")
    void testResetGameClearsHistory() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(50);
        gameLogic.processDrawing();
        
        gameLogic.resetGame();
        assertEquals(0, gameLogic.getDrawingHistory().size());
    }

    @Test
    @DisplayName("Test reset for new card clears bet card")
    void testResetForNewCardClearsBetCard() {
        gameLogic.getBetCard().setNumberOfSpots(4);
        gameLogic.getBetCard().addNumber(10);
        
        gameLogic.resetForNewCard();
        assertEquals(0, gameLogic.getBetCard().getNumberOfSpots());
    }

    @Test
    @DisplayName("Test game rules not empty")
    void testGameRulesNotEmpty() {
        String rules = GameLogic.getGameRules();
        assertNotNull(rules);
        assertTrue(rules.length() > 0);
    }

    @Test
    @DisplayName("Test game rules contains key information")
    void testGameRulesContent() {
        String rules = GameLogic.getGameRules();
        assertTrue(rules.contains("KENO"));
        assertTrue(rules.contains("1, 4, 8, or 10"));
    }

    @Test
    @DisplayName("Test multiple drawings accumulate winnings")
    void testMultipleDrawingsAccumulateWinnings() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(50);
        gameLogic.getBetCard().setNumberOfDrawings(3);
        
        int initialWinnings = gameLogic.getTotalWinnings();
        gameLogic.processDrawing();
        int afterFirstDrawing = gameLogic.getTotalWinnings();
        gameLogic.processDrawing();
        int afterSecondDrawing = gameLogic.getTotalWinnings();
        
        assertTrue(afterSecondDrawing >= afterFirstDrawing);
        assertTrue(afterFirstDrawing >= initialWinnings);
    }

    @Test
    @DisplayName("Test drawing history returns copy")
    void testDrawingHistoryReturnsCopy() {
        gameLogic.getBetCard().setNumberOfSpots(1);
        gameLogic.getBetCard().addNumber(50);
        gameLogic.processDrawing();
        
        var history = gameLogic.getDrawingHistory();
        history.clear();
        
        assertEquals(1, gameLogic.getDrawingHistory().size());
    }
}