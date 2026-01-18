package meld;

import java.util.List;

import ch.aplu.jcardgame.Card;

/**
 * define the interface for imeld rule
 */
public interface IMeldRule {

    /**
     * check if the given cards satisfy the specific meld rule
     *
     * @param cards the list of cards to check
     * @param trumpSuit the trump suit
     * @return the list of cards that satisfy the rule, or null if not
     */
    List<String> checkMeld(List<Card> cards, String trumpSuit);

    /**
     * get the points of the meld rule
     *
     * @return the points of the meld rule
     */
    int getPoints();

    /**
     * get the name of the meld rule
     *
     * @return the name of the meld rule
     */
    String getName();
}
