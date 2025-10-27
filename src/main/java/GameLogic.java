import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class GameLogic {
    private BetCard betCard;
    private ArrayList<DrawingResults> drawingHistory;
    private int currentDrawing;
    private int totalWinnings;
    private Random random;
    
    public GameLogic() {
        this.betCard = new BetCard();
        this.drawingHistory = new ArrayList<>();
        this.currentDrawing = 0;
        this.totalWinnings = 0;
        this.random = new Random();
    }
    
    public BetCard getBetCard() {
        return betCard;
    }
    
    public void resetGame() {
        betCard.reset();
        drawingHistory.clear();
        currentDrawing = 0;
    }
    
    public void resetForNewCard() {
        betCard.reset();
        drawingHistory.clear();
        currentDrawing = 0;
    }
    
    public int getTotalWinnings() {
        return totalWinnings;
    }
    
    public int getCurrentDrawingNumber() {
        return currentDrawing;
    }
    
    public ArrayList<DrawingResults> getDrawingHistory() {
        return new ArrayList<>(drawingHistory);
    }
    
    /**
     * Draw 20 random numbers between 1 and 80 with no duplicates
     */
    public ArrayList<Integer> drawNumbers() {
        Set<Integer> drawnSet = new HashSet<>();
        ArrayList<Integer> drawnList = new ArrayList<>();
        
        while (drawnSet.size() < 20) {
            int number = random.nextInt(80) + 1;
            if (drawnSet.add(number)) {
                drawnList.add(number);
            }
        }
        
        return drawnList;
    }
    
    /**
     * Process a drawing and calculate results
     */
    public DrawingResults processDrawing() {
        currentDrawing++;
        
        ArrayList<Integer> drawnNumbers = drawNumbers();
        Set<Integer> drawnSet = new HashSet<>(drawnNumbers);
        Set<Integer> playerNumbers = betCard.getSelectedNumbers();
        
        // Find matches
        Set<Integer> matches = new HashSet<>(playerNumbers);
        matches.retainAll(drawnSet);
        
        // Calculate winnings
        int winnings = WinningsCalculator.calculateWinnings(
            betCard.getNumberOfSpots(), 
            matches.size()
        );
        
        totalWinnings += winnings;
        
        // Store results
        DrawingResults results = new DrawingResults(currentDrawing);
        results.setDrawnNumbers(drawnNumbers);
        results.setMatchedNumbers(matches);
        results.setWinnings(winnings);
        
        drawingHistory.add(results);
        
        return results;
    }
    
    /**
     * Check if all drawings are complete
     */
    public boolean allDrawingsComplete() {
        return currentDrawing >= betCard.getNumberOfDrawings();
    }
    
    /**
     * Get the most recent drawing results
     */
    public DrawingResults getLastDrawingResults() {
        if (drawingHistory.isEmpty()) {
            return null;
        }
        return drawingHistory.get(drawingHistory.size() - 1);
    }
    
    /**
     * Validate bet card is ready to play
     */
    public boolean isBetCardValid() {
        return betCard.isCardComplete() && betCard.getNumberOfSpots() > 0;
    }
    
    /**
     * Get game rules as a string
     */
    public static String getGameRules() {
        return "KENO GAME RULES\n\n" +
               "Keno is a lottery-style game where you pick numbers and try to match them with randomly drawn numbers.\n\n" +
               "HOW TO PLAY:\n" +
               "1. Choose how many spots (numbers) you want to play: 1, 4, 8, or 10\n" +
               "2. Select your numbers from the bet card (1-80)\n" +
               "   - OR use Quick Pick to have numbers randomly selected for you\n" +
               "3. Choose how many consecutive drawings you want to play (1-4)\n" +
               "4. Start the drawing!\n\n" +
               "THE DRAWING:\n" +
               "- 20 random numbers (1-80) will be drawn with no duplicates\n" +
               "- Your winnings are based on how many of your numbers match the drawn numbers\n" +
               "- The more matches, the more you win!\n\n" +
               "SPECIAL NOTES:\n" +
               "- Each drawing costs $1\n" +
               "- For 10-spot games, matching 0 numbers also wins!\n" +
               "- Winnings are based on North Carolina State Lottery Keno payouts\n\n" +
               "Good luck!";
    }
}