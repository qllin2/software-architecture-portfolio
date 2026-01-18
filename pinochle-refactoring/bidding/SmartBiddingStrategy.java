package bidding;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ch.aplu.jcardgame.Card;
import meld.MeldCalculator;
import utils.HighCardSuitValueEvaluator;
import utils.MajoritySuitValueEvaluator;
import utils.Suit;

/**
 * Smart bidding strategy Implements intelligent bidding logic based on hand
 * analysis
 */
public class SmartBiddingStrategy implements BiddingStrategy {

    private final MeldCalculator meldCalculator;
    private final MajoritySuitValueEvaluator majoritySuitEvaluator;
    private final HighCardSuitValueEvaluator highCardSuitEvaluator;

    public SmartBiddingStrategy() {
        this.meldCalculator = new MeldCalculator();
        this.majoritySuitEvaluator = new MajoritySuitValueEvaluator();
        this.highCardSuitEvaluator = new HighCardSuitValueEvaluator();
    }

    @Override
    public int calculateBid(List<Card> cards, int currentBid, boolean isFirstBid, boolean supportAddMeld) {
        // Determine potential trump suit (suit with most cards)
        String potentialTrumpSuit = determinePotentialTrumpSuit(cards);

        // Calculate meld score
        int meldScore = meldCalculator.calculateMeldScore(cards, potentialTrumpSuit, supportAddMeld);

        if (isFirstBid) {
            // First bid equals total meld score
            return meldScore;
        }

        // For subsequent bids
        int bidIncrement = calculateBidIncrement(cards);
        int proposedBid = currentBid + bidIncrement;

        // Check if bid is acceptable
        int majoritySuitValue = majoritySuitEvaluator.evaluateValue(cards, potentialTrumpSuit);
        int highCardSuitValue = highCardSuitEvaluator.evaluateValue(cards, potentialTrumpSuit);
        int handValue = Math.max(majoritySuitValue, highCardSuitValue);
        int maxAcceptableBid = meldScore + handValue;

        if (proposedBid < maxAcceptableBid) {
            return bidIncrement;
        } else {
            return 0; // Pass
        }
    }

    /**
     * Determine potential trump suit based on suit with most cards
     */
    private String determinePotentialTrumpSuit(List<Card> cards) {
        Map<String, Integer> suitCounts = new HashMap<>();

        for (Card card : cards) {
            Suit suit = (Suit) card.getSuit();
            String suitShort = suit.getSuitShortHand();
            suitCounts.put(suitShort, suitCounts.getOrDefault(suitShort, 0) + 1);
        }

        String potentialTrumpSuit = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : suitCounts.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                potentialTrumpSuit = entry.getKey();
            }
        }

        return potentialTrumpSuit != null ? potentialTrumpSuit : Suit.CLUBS.getSuitShortHand();
    }

    /**
     * Calculate bid increment based on suit distribution
     */
    private int calculateBidIncrement(List<Card> cards) {
        Map<String, Integer> suitCounts = new HashMap<>();

        for (Card card : cards) {
            Suit suit = (Suit) card.getSuit();
            String suitShort = suit.getSuitShortHand();
            suitCounts.put(suitShort, suitCounts.getOrDefault(suitShort, 0) + 1);
        }

        // Check if any suit has 6 or more cards
        for (int count : suitCounts.values()) {
            if (count >= 6) {
                return 20; // Raise by 20 points
            }
        }

        return 10; // Otherwise raise by 10 points
    }
}
