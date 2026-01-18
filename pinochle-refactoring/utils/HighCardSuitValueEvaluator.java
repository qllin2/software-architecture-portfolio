package utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ch.aplu.jcardgame.Card;

/**
 * High card suit value evaluator Evaluates the total card value of the suit
 * that contains the most Aces, 10s, and Kings
 */
public class HighCardSuitValueEvaluator implements HandValueEvaluator {

    @Override
    public int evaluateValue(List<Card> cards, String trumpSuit) {
        // Count high cards (A, 10, K) by suit
        Map<String, Integer> highCardCounts = new HashMap<>();
        Map<String, Integer> suitValues = new HashMap<>();

        for (Card card : cards) {
            Suit suit = (Suit) card.getSuit();
            Rank rank = (Rank) card.getRank();
            String suitShort = suit.getSuitShortHand();

            // Count all card values for each suit
            suitValues.put(suitShort, suitValues.getOrDefault(suitShort, 0) + rank.getScoreValue());

            // Count high cards (A, 10, K)
            if (isHighCard(rank)) {
                highCardCounts.put(suitShort, highCardCounts.getOrDefault(suitShort, 0) + 1);
            }
        }

        // Find suit with most high cards
        String bestSuit = null;
        int maxHighCards = 0;
        for (Map.Entry<String, Integer> entry : highCardCounts.entrySet()) {
            if (entry.getValue() > maxHighCards) {
                maxHighCards = entry.getValue();
                bestSuit = entry.getKey();
            }
        }

        return bestSuit != null ? suitValues.getOrDefault(bestSuit, 0) : 0;
    }

    private boolean isHighCard(Rank rank) {
        return rank.getRankCardValue() == Rank.ACE.getRankCardValue()
                || rank.getRankCardValue() == Rank.TEN.getRankCardValue()
                || rank.getRankCardValue() == Rank.KING.getRankCardValue();
    }
}
