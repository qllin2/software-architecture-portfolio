package bidding;

/**
 * Bidding strategy factory Creates appropriate strategy instances based on
 * configuration
 */
public class BiddingStrategyFactory {

    /**
     * Create bidding strategy based on smart bidding flag
     *
     * @param useSmartBidding whether to use smart bidding strategy
     * @return appropriate bidding strategy instance
     */
    public static BiddingStrategy createStrategy(boolean useSmartBidding) {
        return useSmartBidding
                ? new SmartBiddingStrategy()
                : new RandomBiddingStrategy();
    }
}
