package meld;

import java.util.List;

import ch.aplu.jcardgame.Card;
import utils.CardUtils;

/**
 * meld score calculator calculate the meld score for the given cards
 */
public class MeldCalculator {

    /**
     * meld rule factory instance
     */
    private final MeldRuleFactory factory;

    /**
     * constructor, initialize meld rule factory
     */
    public MeldCalculator() {
        this.factory = MeldRuleFactory.getInstance();
    }

    /**
     * calculate meld score calculate the total meld score for the given cards
     *
     * @param cardList the list of cards to calculate the meld score
     * @param trumpSuit the trump suit
     * @param supportAddMeld whether to support additional meld rules
     * @return the total meld score
     */
    public int calculateMeldScore(List<Card> cardList, String trumpSuit, boolean supportAddMeld) {
        int totalScore = 0;
        List<String> cardsToRemove;

        // calculate score for each meld rule
        List<IMeldRule> meldRules = factory.getMeldRules(supportAddMeld);

        for (IMeldRule meldRule : meldRules) {
            cardsToRemove = meldRule.checkMeld(cardList, trumpSuit);
            if (cardsToRemove != null) {
                totalScore += meldRule.getPoints();
                cardList = CardUtils.removeCardFromList(cardList, cardsToRemove);
            }
        }

        return totalScore;
    }
}
