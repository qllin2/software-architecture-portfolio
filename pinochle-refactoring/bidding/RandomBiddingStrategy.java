package bidding;

import java.util.List;
import java.util.Random;

import ch.aplu.jcardgame.Card;

/**
 * Random bidding strategy Maintains original random bidding logic
 */
public class RandomBiddingStrategy implements BiddingStrategy {

    private final Random random;

    public RandomBiddingStrategy() {
        this.random = new Random();
    }

    @Override
    public int calculateBid(List<Card> cards, int currentBid, boolean isFirstBid, boolean supportAddMeld) {
        int randomBidBase = random.nextInt(3);
        return randomBidBase * 10;
    }
}
