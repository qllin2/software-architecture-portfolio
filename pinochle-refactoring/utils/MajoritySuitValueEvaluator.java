package utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ch.aplu.jcardgame.Card;

/**
 * Majority suit value evaluator Evaluates the total card value of the suit that
 * has the most cards
 */
public class MajoritySuitValueEvaluator implements HandValueEvaluator {

    @Override
    public int evaluateValue(List<Card> cards, String trumpSuit) {
        // Count cards by suit
        Map<String, Integer> suitCounts = new HashMap<>();
        Map<String, Integer> suitValues = new HashMap<>();

        for (Card card : cards) {
            Suit suit = (Suit) card.getSuit();
            Rank rank = (Rank) card.getRank();
            String suitShort = suit.getSuitShortHand();

            suitCounts.put(suitShort, suitCounts.getOrDefault(suitShort, 0) + 1);
            suitValues.put(suitShort, suitValues.getOrDefault(suitShort, 0) + rank.getScoreValue());
        }

        // Find majority suit
        String majoritySuit = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : suitCounts.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                majoritySuit = entry.getKey();
            }
        }

        return majoritySuit != null ? suitValues.getOrDefault(majoritySuit, 0) : 0;
    }
}
