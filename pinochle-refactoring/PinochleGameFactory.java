
import java.util.Properties;

import bidding.BiddingStrategy;
import bidding.BiddingStrategyFactory;
import ch.aplu.jcardgame.CardGame;

/**
 * game component factory class
 *
 * This factory class is responsible for creating and configuring all core
 * components in the Pinochle game, including: - Game flow controller - UI
 * manager - Card handler - Bidding manager - Game logger - Trump manager -
 * Trick manager - Score manager - Card deal manager
 */
public class PinochleGameFactory {

    private final Properties properties;
    private final int nbPlayers = 2;
    private final int seed = 30008;

    /**
     * constructor
     *
     * @param properties game configuration properties
     */
    public PinochleGameFactory(Properties properties) {
        this.properties = properties;
    }

    /**
     * create complete game flow controller
     *
     * this method is responsible for creating and configuring all game
     * components, and then assembling them into a complete game flow
     * controller.
     *
     * @param game main game object, used for UI manager initialization
     * @return configured game flow controller
     */
    public GameFlowController createGameFlowController(CardGame game) {
        // create UI manager
        PinochleUIManager uiManager = createUIManager(game);

        // create card handler
        CardHandler cardHandler = createCardHandler();

        // create bidding strategy and manager
        BiddingStrategy biddingStrategy = createBiddingStrategy();
        BiddingManager biddingManager = createBiddingManager(uiManager, biddingStrategy);

        // create game logger
        GameLogger gameLogger = createGameLogger(cardHandler);

        // create trump manager
        TrumpManager trumpManager = createTrumpManager(uiManager, cardHandler);

        // create trick manager
        TrickManager trickManager = createTrickManager(cardHandler, uiManager, gameLogger);

        // create score manager
        ScoreManager scoreManager = createScoreManager(uiManager, cardHandler);

        // create card deal manager
        CardDealManager cardDealManager = createCardDealManager(cardHandler);

        // create cut-throat manager
        CutThroatManager cutThroatManager = createCutThroatManager(cardHandler, cardDealManager, uiManager);

        return new GameFlowController(
                properties,
                uiManager,
                cardHandler,
                biddingManager,
                gameLogger,
                trickManager,
                scoreManager,
                trumpManager,
                cardDealManager,
                cutThroatManager
        );
    }

    /**
     * create UI manager
     *
     * responsible for creating and configuring the user interface manager,
     * handling all user interaction related functions.
     *
     * @param game main game object, used for UI component initialization and
     * event handling
     * @return configured UI manager instance
     */
    public PinochleUIManager createUIManager(CardGame game) {
        return new PinochleUIManager(game, nbPlayers, properties);
    }

    /**
     * create card handler
     *
     * responsible for creating the card handler, handling all card related
     * logic operations.
     *
     * use preset random seed to ensure the reproducibility of the game.
     *
     * @return configured card handler instance, trump suit will be set later
     */
    public CardHandler createCardHandler() {
        return new CardHandler(seed, null); // trumpSuit will be set later
    }

    /**
     * create bidding strategy
     *
     * create the corresponding bidding strategy according to the settings in
     * the configuration file.
     *
     * support smart bidding and basic bidding two strategies.
     *
     * @return configured bidding strategy instance
     */
    public BiddingStrategy createBiddingStrategy() {
        boolean useSmartBidding = Boolean.parseBoolean(
                properties.getProperty("players.0.smartbids", "false"));
        return BiddingStrategyFactory.createStrategy(useSmartBidding);
    }

    /**
     * create bidding manager
     *
     * responsible for creating the bidding manager, coordinating the bidding
     * process and strategy execution.
     *
     * @param uiManager UI manager, used for bidding interface display and
     * interaction
     * @param biddingStrategy bidding strategy, define the specific logic of
     * bidding
     * @return configured bidding manager instance
     */
    public BiddingManager createBiddingManager(PinochleUIManager uiManager,
            BiddingStrategy biddingStrategy) {
        return new BiddingManager(properties, uiManager, biddingStrategy);
    }

    /**
     * create game logger
     *
     * responsible for creating the game logger, recording all important events
     * and state changes during the game.
     *
     * @param cardHandler card handler, used for card information formatting and
     * recording
     * @return configured game logger instance
     */
    public GameLogger createGameLogger(CardHandler cardHandler) {
        return new GameLogger(cardHandler);
    }

    /**
     * create trump manager
     *
     * responsible for creating the trump manager, handling the selection,
     * setting and related logic of trump.
     *
     * @param uiManager UI manager, used for trump selection interface display
     * and interaction
     * @param cardHandler card handler, used for trump related card operations
     * @return configured trump manager instance
     */
    public TrumpManager createTrumpManager(PinochleUIManager uiManager,
            CardHandler cardHandler) {
        return new TrumpManager(properties, uiManager, cardHandler);
    }

    /**
     * create trick manager
     *
     * responsible for creating the trick manager, handling the execution logic
     * of each round of the game.
     *
     * @param cardHandler card handler, used for card operations and validation
     * in the trick
     * @param uiManager UI manager, used for trick interface display and
     * interaction
     * @param gameLogger game logger, used for recording the trick process
     * @return configured trick manager instance
     */
    public TrickManager createTrickManager(CardHandler cardHandler,
            PinochleUIManager uiManager,
            GameLogger gameLogger) {
        return new TrickManager(cardHandler, uiManager, gameLogger, properties);
    }

    /**
     * create score manager
     *
     * responsible for creating the score manager, handling the scoring logic
     *
     * @param uiManager UI manager, used for score interface display and update
     * @param cardHandler card handler, used for card analysis in score
     * calculation
     * @return configured score manager instance
     */
    public ScoreManager createScoreManager(PinochleUIManager uiManager,
            CardHandler cardHandler) {
        return new ScoreManager(uiManager, cardHandler, nbPlayers);
    }

    /**
     * create card deal manager
     *
     * responsible for creating the card deal manager, handling the card
     * distribution logic at the beginning of the game.
     *
     * @param cardHandler card handler, used for card shuffling and dealing
     * @return configured card deal manager instance
     */
    public CardDealManager createCardDealManager(CardHandler cardHandler) {
        return new CardDealManager(properties, cardHandler);
    }

    /**
     * create cut-throat manager
     *
     * responsible for creating the cut-throat manager, handling the special
     * logic for cut-throat mode including extra card distribution and
     * selection.
     *
     * @param properties game configuration properties
     * @param cardHandler card handler, used for card operations
     * @param cardDealManager card deal manager, used for card distribution
     * @param uiManager UI manager, used for cut-throat mode interface
     * @return configured cut-throat manager instance
     */
    public CutThroatManager createCutThroatManager(CardHandler cardHandler, CardDealManager cardDealManager, PinochleUIManager uiManager) {
        return new CutThroatManager(properties, cardHandler, cardDealManager, uiManager);
    }
}
