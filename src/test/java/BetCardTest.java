import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

class BetCardTest {

    private BetCard betCard;

    @BeforeEach
    void setUp() {
        betCard = new BetCard();
    }

    @Test
    @DisplayName("Test valid spot selection - 1 spot")
    void testValidSpotSelection1() {
        assertTrue(betCard.setNumberOfSpots(1));
        assertEquals(1, betCard.getNumberOfSpots());
    }

    @Test
    @DisplayName("Test valid spot selection - 4 spots")
    void testValidSpotSelection4() {
        assertTrue(betCard.setNumberOfSpots(4));
        assertEquals(4, betCard.getNumberOfSpots());
    }

    @Test
    @DisplayName("Test valid spot selection - 8 spots")
    void testValidSpotSelection8() {
        assertTrue(betCard.setNumberOfSpots(8));
        assertEquals(8, betCard.getNumberOfSpots());
    }

    @Test
    @DisplayName("Test valid spot selection - 10 spots")
    void testValidSpotSelection10() {
        assertTrue(betCard.setNumberOfSpots(10));
        assertEquals(10, betCard.getNumberOfSpots());
    }

    @Test
    @DisplayName("Test invalid spot selection")
    void testInvalidSpotSelection() {
        assertFalse(betCard.setNumberOfSpots(5));
        assertFalse(betCard.setNumberOfSpots(0));
        assertFalse(betCard.setNumberOfSpots(-1));
    }

    @Test
    @DisplayName("Test valid drawing count - 1 drawing")
    void testValidDrawingCount1() {
        assertTrue(betCard.setNumberOfDrawings(1));
        assertEquals(1, betCard.getNumberOfDrawings());
    }

    @Test
    @DisplayName("Test valid drawing count - 4 drawings")
    void testValidDrawingCount4() {
        assertTrue(betCard.setNumberOfDrawings(4));
        assertEquals(4, betCard.getNumberOfDrawings());
    }

    @Test
    @DisplayName("Test invalid drawing count")
    void testInvalidDrawingCount() {
        assertFalse(betCard.setNumberOfDrawings(0));
        assertFalse(betCard.setNumberOfDrawings(5));
        assertFalse(betCard.setNumberOfDrawings(-1));
    }

    @Test
    @DisplayName("Test adding valid number")
    void testAddValidNumber() {
        betCard.setNumberOfSpots(4);
        assertTrue(betCard.addNumber(25));
        assertTrue(betCard.isNumberSelected(25));
    }

    @Test
    @DisplayName("Test adding invalid number - too low")
    void testAddInvalidNumberLow() {
        betCard.setNumberOfSpots(4);
        assertFalse(betCard.addNumber(0));
    }

    @Test
    @DisplayName("Test adding invalid number - too high")
    void testAddInvalidNumberHigh() {
        betCard.setNumberOfSpots(4);
        assertFalse(betCard.addNumber(81));
    }

    @Test
    @DisplayName("Test cannot add more than allowed spots")
    void testCannotExceedSpots() {
        betCard.setNumberOfSpots(1);
        assertTrue(betCard.addNumber(10));
        assertFalse(betCard.addNumber(20));
    }

    @Test
    @DisplayName("Test removing number")
    void testRemoveNumber() {
        betCard.setNumberOfSpots(4);
        betCard.addNumber(15);
        assertTrue(betCard.removeNumber(15));
        assertFalse(betCard.isNumberSelected(15));
    }

    @Test
    @DisplayName("Test toggle number on")
    void testToggleNumberOn() {
        betCard.setNumberOfSpots(4);
        assertTrue(betCard.toggleNumber(30));
        assertTrue(betCard.isNumberSelected(30));
    }

    @Test
    @DisplayName("Test toggle number off")
    void testToggleNumberOff() {
        betCard.setNumberOfSpots(4);
        betCard.addNumber(40);
        assertFalse(betCard.toggleNumber(40));
        assertFalse(betCard.isNumberSelected(40));
    }

    @Test
    @DisplayName("Test card is complete when all spots filled")
    void testCardComplete() {
        betCard.setNumberOfSpots(1);
        betCard.addNumber(5);
        assertTrue(betCard.isCardComplete());
    }

    @Test
    @DisplayName("Test card is not complete when spots not filled")
    void testCardNotComplete() {
        betCard.setNumberOfSpots(4);
        betCard.addNumber(10);
        assertFalse(betCard.isCardComplete());
    }

    @Test
    @DisplayName("Test clear selections")
    void testClearSelections() {
        betCard.setNumberOfSpots(4);
        betCard.addNumber(5);
        betCard.addNumber(10);
        betCard.clearSelections();
        assertEquals(0, betCard.getSelectedCount());
    }

    @Test
    @DisplayName("Test reset bet card")
    void testReset() {
        betCard.setNumberOfSpots(8);
        betCard.setNumberOfDrawings(3);
        betCard.addNumber(20);
        betCard.reset();
        assertEquals(0, betCard.getNumberOfSpots());
        assertEquals(1, betCard.getNumberOfDrawings());
        assertEquals(0, betCard.getSelectedCount());
    }

    @Test
    @DisplayName("Test random selection generates correct count")
    void testRandomSelectionCount() {
        betCard.setNumberOfSpots(10);
        betCard.selectRandomNumbers();
        assertEquals(10, betCard.getSelectedCount());
    }

    @Test
    @DisplayName("Test random selection no duplicates")
    void testRandomSelectionNoDuplicates() {
        betCard.setNumberOfSpots(10);
        betCard.selectRandomNumbers();
        assertEquals(10, betCard.getSelectedNumbers().size());
    }

    @Test
    @DisplayName("Test get selected numbers returns copy")
    void testGetSelectedNumbersReturnsCopy() {
        betCard.setNumberOfSpots(4);
        betCard.addNumber(5);
        var numbers = betCard.getSelectedNumbers();
        numbers.add(99);
        assertFalse(betCard.isNumberSelected(99));
    }

    @Test
    @DisplayName("Test cannot add duplicate numbers")
    void testCannotAddDuplicates() {
        betCard.setNumberOfSpots(4);
        assertTrue(betCard.addNumber(25));
        assertFalse(betCard.addNumber(25));
        assertEquals(1, betCard.getSelectedCount());
    }

    @Test
    @DisplayName("Test selected count is accurate")
    void testSelectedCount() {
        betCard.setNumberOfSpots(8);
        betCard.addNumber(1);
        betCard.addNumber(2);
        betCard.addNumber(3);
        assertEquals(3, betCard.getSelectedCount());
    }
}