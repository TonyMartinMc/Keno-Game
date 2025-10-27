import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class BetCard {
    private Set<Integer> selectedNumbers;
    private int numberOfSpots;
    private int numberOfDrawings;
    private boolean isComplete;
    
    public BetCard() {
        this.selectedNumbers = new HashSet<>();
        this.numberOfSpots = 0;
        this.numberOfDrawings = 1;
        this.isComplete = false;
    }
    
    public boolean setNumberOfSpots(int spots) {
        if (spots == 1 || spots == 4 || spots == 8 || spots == 10) {
            this.numberOfSpots = spots;
            return true;
        }
        return false;
    }
    
    public int getNumberOfSpots() {
        return numberOfSpots;
    }
    
    public boolean setNumberOfDrawings(int drawings) {
        if (drawings >= 1 && drawings <= 4) {
            this.numberOfDrawings = drawings;
            return true;
        }
        return false;
    }
    
    public int getNumberOfDrawings() {
        return numberOfDrawings;
    }
    
    public boolean addNumber(int number) {
        if (number < 1 || number > 80) {
            return false;
        }
        if (selectedNumbers.size() >= numberOfSpots) {
            return false;
        }
        return selectedNumbers.add(number);
    }
    
    public boolean removeNumber(int number) {
        return selectedNumbers.remove(number);
    }
    
    public boolean toggleNumber(int number) {
        if (selectedNumbers.contains(number)) {
            selectedNumbers.remove(number);
            return false;
        } else {
            if (selectedNumbers.size() < numberOfSpots) {
                selectedNumbers.add(number);
                return true;
            }
            return false;
        }
    }
    
    public boolean isNumberSelected(int number) {
        return selectedNumbers.contains(number);
    }
    
    public Set<Integer> getSelectedNumbers() {
        return new HashSet<>(selectedNumbers);
    }
    
    public boolean isCardComplete() {
        return selectedNumbers.size() == numberOfSpots && numberOfSpots > 0;
    }
    
    public void clearSelections() {
        selectedNumbers.clear();
        isComplete = false;
    }
    
    public void reset() {
        selectedNumbers.clear();
        numberOfSpots = 0;
        numberOfDrawings = 1;
        isComplete = false;
    }
    
    /**
     * Automatically select random numbers for the player
     */
    public void selectRandomNumbers() {
        selectedNumbers.clear();
        Random random = new Random();
        
        while (selectedNumbers.size() < numberOfSpots) {
            int number = random.nextInt(80) + 1;
            selectedNumbers.add(number);
        }
    }
    
    public int getSelectedCount() {
        return selectedNumbers.size();
    }
}