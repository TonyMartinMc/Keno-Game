import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

class WinningsCalculatorTest {

    @Test
    @DisplayName("Test Spot 1 - Match 1")
    void testSpot1Match1() {
        assertEquals(2, WinningsCalculator.calculateWinnings(1, 1));
    }

    @Test
    @DisplayName("Test Spot 1 - Match 0")
    void testSpot1Match0() {
        assertEquals(0, WinningsCalculator.calculateWinnings(1, 0));
    }

    @Test
    @DisplayName("Test Spot 4 - Match 2")
    void testSpot4Match2() {
        assertEquals(1, WinningsCalculator.calculateWinnings(4, 2));
    }

    @Test
    @DisplayName("Test Spot 4 - Match 3")
    void testSpot4Match3() {
        assertEquals(5, WinningsCalculator.calculateWinnings(4, 3));
    }

    @Test
    @DisplayName("Test Spot 4 - Match 4")
    void testSpot4Match4() {
        assertEquals(75, WinningsCalculator.calculateWinnings(4, 4));
    }

    @Test
    @DisplayName("Test Spot 4 - Match 0")
    void testSpot4Match0() {
        assertEquals(0, WinningsCalculator.calculateWinnings(4, 0));
    }

    @Test
    @DisplayName("Test Spot 4 - Match 1")
    void testSpot4Match1() {
        assertEquals(0, WinningsCalculator.calculateWinnings(4, 1));
    }

    @Test
    @DisplayName("Test Spot 8 - Match 4")
    void testSpot8Match4() {
        assertEquals(2, WinningsCalculator.calculateWinnings(8, 4));
    }

    @Test
    @DisplayName("Test Spot 8 - Match 5")
    void testSpot8Match5() {
        assertEquals(12, WinningsCalculator.calculateWinnings(8, 5));
    }

    @Test
    @DisplayName("Test Spot 8 - Match 6")
    void testSpot8Match6() {
        assertEquals(50, WinningsCalculator.calculateWinnings(8, 6));
    }

    @Test
    @DisplayName("Test Spot 8 - Match 7")
    void testSpot8Match7() {
        assertEquals(750, WinningsCalculator.calculateWinnings(8, 7));
    }

    @Test
    @DisplayName("Test Spot 8 - Match 8")
    void testSpot8Match8() {
        assertEquals(10000, WinningsCalculator.calculateWinnings(8, 8));
    }

    @Test
    @DisplayName("Test Spot 8 - Match 0")
    void testSpot8Match0() {
        assertEquals(0, WinningsCalculator.calculateWinnings(8, 0));
    }

    @Test
    @DisplayName("Test Spot 10 - Match 0 (special case)")
    void testSpot10Match0() {
        assertEquals(5, WinningsCalculator.calculateWinnings(10, 0));
    }

    @Test
    @DisplayName("Test Spot 10 - Match 5")
    void testSpot10Match5() {
        assertEquals(2, WinningsCalculator.calculateWinnings(10, 5));
    }

    @Test
    @DisplayName("Test Spot 10 - Match 6")
    void testSpot10Match6() {
        assertEquals(15, WinningsCalculator.calculateWinnings(10, 6));
    }

    @Test
    @DisplayName("Test Spot 10 - Match 7")
    void testSpot10Match7() {
        assertEquals(40, WinningsCalculator.calculateWinnings(10, 7));
    }

    @Test
    @DisplayName("Test Spot 10 - Match 8")
    void testSpot10Match8() {
        assertEquals(450, WinningsCalculator.calculateWinnings(10, 8));
    }

    @Test
    @DisplayName("Test Spot 10 - Match 9")
    void testSpot10Match9() {
        assertEquals(4250, WinningsCalculator.calculateWinnings(10, 9));
    }

    @Test
    @DisplayName("Test Spot 10 - Match 10")
    void testSpot10Match10() {
        assertEquals(100000, WinningsCalculator.calculateWinnings(10, 10));
    }

    @Test
    @DisplayName("Test invalid spot count returns 0")
    void testInvalidSpotCount() {
        assertEquals(0, WinningsCalculator.calculateWinnings(5, 3));
        assertEquals(0, WinningsCalculator.calculateWinnings(0, 0));
        assertEquals(0, WinningsCalculator.calculateWinnings(-1, 1));
    }

    @Test
    @DisplayName("Test odds description for spot 1 is not empty")
    void testOddsDescriptionSpot1() {
        String odds = WinningsCalculator.getOddsDescription(1);
        assertNotNull(odds);
        assertTrue(odds.contains("1 Spot"));
    }

    @Test
    @DisplayName("Test odds description for spot 4 is not empty")
    void testOddsDescriptionSpot4() {
        String odds = WinningsCalculator.getOddsDescription(4);
        assertNotNull(odds);
        assertTrue(odds.contains("4 Spot"));
    }

    @Test
    @DisplayName("Test odds description for spot 8 is not empty")
    void testOddsDescriptionSpot8() {
        String odds = WinningsCalculator.getOddsDescription(8);
        assertNotNull(odds);
        assertTrue(odds.contains("8 Spot"));
    }

    @Test
    @DisplayName("Test odds description for spot 10 is not empty")
    void testOddsDescriptionSpot10() {
        String odds = WinningsCalculator.getOddsDescription(10);
        assertNotNull(odds);
        assertTrue(odds.contains("10 Spot"));
    }
}