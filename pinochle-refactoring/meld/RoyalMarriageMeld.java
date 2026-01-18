package meld;

import java.util.Arrays;
import java.util.List;

import ch.aplu.jcardgame.Card;
import utils.CardUtils;
import utils.Rank;

/**
 * implement the rule of royal marriage check if the given cards contain a royal
 * marriage
 */
public class RoyalMarriageMeld implements IMeldRule {

    /**
     * check if the given cards contain a royal marriage
     *
     * @param cards the list of cards to check
     * @param trumpSuit the trump suit
     * @return the list of cards that form the royal marriage, or null if not
     */
    @Override
    public List<String> checkMeld(List<Card> cards, String trumpSuit) {
        List<String> cardsToCheck = Arrays.asList(
                Rank.QUEEN.getRankCardValue() + trumpSuit,
                Rank.KING.getRankCardValue() + trumpSuit);
        if (CardUtils.checkCardInList(cards, cardsToCheck)) {
            return cardsToCheck;
        }
        return null;
    }

    /**
     * get the points of the royal marriage
     *
     * @return the points of the royal marriage
     */
    @Override
    public int getPoints() {
        return 40;
    }

    /**
     * get the name of the royal marriage
     *
     * @return the name of the royal marriage
     */
    @Override
    public String getName() {
        return "Royal Marriage";
    }
}
