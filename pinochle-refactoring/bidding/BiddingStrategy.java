package bidding;

import java.util.List;

import ch.aplu.jcardgame.Card;

/**
 * Bidding strategy interface Defines different bidding strategy algorithms
 */
public interface BiddingStrategy {

    /**
     * Calculate bid value
     *
     * @param cards player's hand cards
     * @param currentBid current highest bid
     * @param isFirstBid whether this is the first bid
     * @param supportAddMeld whether additional meld rules are supported
     * @return bid value, 0 means pass
     */
    int calculateBid(List<Card> cards, int currentBid, boolean isFirstBid, boolean supportAddMeld);
}
