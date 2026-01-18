package utils;

import java.util.List;

import ch.aplu.jcardgame.Card;

/**
 * Hand value evaluator interface Used for evaluating different aspects of hand
 * strength
 */
public interface HandValueEvaluator {

    /**
     * Evaluate hand value based on specific criteria
     *
     * @param cards list of cards to evaluate
     * @param trumpSuit trump suit (used for determining majority suit)
     * @return evaluated value
     */
    int evaluateValue(List<Card> cards, String trumpSuit);
}
