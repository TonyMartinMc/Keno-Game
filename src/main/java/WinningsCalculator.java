public class WinningsCalculator {
    
    /**
     * Calculate winnings based on number of spots played and matches
     * Uses NC State Lottery Keno odds
     * Assumes $1 bet per drawing
     */
    public static int calculateWinnings(int spotsPlayed, int matchesFound) {
        if (spotsPlayed == 1) {
            return calculateSpot1Winnings(matchesFound);
        } else if (spotsPlayed == 4) {
            return calculateSpot4Winnings(matchesFound);
        } else if (spotsPlayed == 8) {
            return calculateSpot8Winnings(matchesFound);
        } else if (spotsPlayed == 10) {
            return calculateSpot10Winnings(matchesFound);
        }
        return 0;
    }
    
    /**
     * Spot 1 winnings (NC Lottery)
     */
    private static int calculateSpot1Winnings(int matches) {
        if (matches == 1) {
            return 2;
        }
        return 0;
    }
    
    /**
     * Spot 4 winnings (NC Lottery)
     */
    private static int calculateSpot4Winnings(int matches) {
        switch (matches) {
            case 2:
                return 1;
            case 3:
                return 5;
            case 4:
                return 75;
            default:
                return 0;
        }
    }
    
    /**
     * Spot 8 winnings (NC Lottery)
     */
    private static int calculateSpot8Winnings(int matches) {
        switch (matches) {
            case 4:
                return 2;
            case 5:
                return 12;
            case 6:
                return 50;
            case 7:
                return 750;
            case 8:
                return 10000;
            default:
                return 0;
        }
    }
    
    /**
     * Spot 10 winnings (NC Lottery)
     */
    private static int calculateSpot10Winnings(int matches) {
        switch (matches) {
            case 0:
                return 5;
            case 5:
                return 2;
            case 6:
                return 15;
            case 7:
                return 40;
            case 8:
                return 450;
            case 9:
                return 4250;
            case 10:
                return 100000;
            default:
                return 0;
        }
    }
    
    /**
     * Get the odds description for a specific spot level
     */
    public static String getOddsDescription(int spots) {
        StringBuilder odds = new StringBuilder();
        odds.append("Odds for ").append(spots).append(" Spot Game:\n\n");
        
        if (spots == 1) {
            odds.append("Match 1: 1 in 4 - Win $2\n");
        } else if (spots == 4) {
            odds.append("Match 2: 1 in 5 - Win $1\n");
            odds.append("Match 3: 1 in 24 - Win $5\n");
            odds.append("Match 4: 1 in 327 - Win $75\n");
        } else if (spots == 8) {
            odds.append("Match 4: 1 in 16 - Win $2\n");
            odds.append("Match 5: 1 in 83 - Win $12\n");
            odds.append("Match 6: 1 in 560 - Win $50\n");
            odds.append("Match 7: 1 in 6,233 - Win $750\n");
            odds.append("Match 8: 1 in 230,115 - Win $10,000\n");
        } else if (spots == 10) {
            odds.append("Match 0: 1 in 22 - Win $5\n");
            odds.append("Match 5: 1 in 20 - Win $2\n");
            odds.append("Match 6: 1 in 88 - Win $15\n");
            odds.append("Match 7: 1 in 621 - Win $40\n");
            odds.append("Match 8: 1 in 7,385 - Win $450\n");
            odds.append("Match 9: 1 in 163,382 - Win $4,250\n");
            odds.append("Match 10: 1 in 8,911,712 - Win $100,000\n");
        }
        
        return odds.toString();
    }
}