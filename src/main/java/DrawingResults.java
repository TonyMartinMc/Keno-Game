import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class DrawingResults {
    private ArrayList<Integer> drawnNumbers;
    private Set<Integer> matchedNumbers;
    private int winnings;
    private int drawingNumber;
    
    public DrawingResults(int drawingNumber) {
        this.drawingNumber = drawingNumber;
        this.drawnNumbers = new ArrayList<>();
        this.matchedNumbers = new HashSet<>();
        this.winnings = 0;
    }
    
    public void setDrawnNumbers(ArrayList<Integer> numbers) {
        this.drawnNumbers = new ArrayList<>(numbers);
    }
    
    public ArrayList<Integer> getDrawnNumbers() {
        return new ArrayList<>(drawnNumbers);
    }
    
    public void setMatchedNumbers(Set<Integer> matched) {
        this.matchedNumbers = new HashSet<>(matched);
    }
    
    public Set<Integer> getMatchedNumbers() {
        return new HashSet<>(matchedNumbers);
    }
    
    public int getMatchCount() {
        return matchedNumbers.size();
    }
    
    public void setWinnings(int winnings) {
        this.winnings = winnings;
    }
    
    public int getWinnings() {
        return winnings;
    }
    
    public int getDrawingNumber() {
        return drawingNumber;
    }
}