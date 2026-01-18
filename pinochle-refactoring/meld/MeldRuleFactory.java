package meld;

import java.util.ArrayList;
import java.util.List;

/**
 * factory class for creating and managing meld rules use singleton pattern to
 * ensure there is only one instance support management of original meld rules
 * and additional meld rules
 */
public class MeldRuleFactory {

    /**
     * singleton instance
     */
    private static MeldRuleFactory instance;

    /**
     * original meld rules list
     */
    private final List<IMeldRule> originalMeldRules;

    /**
     * additional meld rules list
     */
    private final List<IMeldRule> additionalMeldRules;

    /**
     * private constructor, initialize meld rules list
     */
    private MeldRuleFactory() {
        originalMeldRules = new ArrayList<>();
        additionalMeldRules = new ArrayList<>();
        initializeMeldRules();
    }

    /**
     * get singleton instance
     *
     * @return singleton instance of MeldRuleFactory
     */
    public static MeldRuleFactory getInstance() {
        if (instance == null) {
            instance = new MeldRuleFactory();
        }
        return instance;
    }

    /**
     * initialize all meld rules add original rules and additional rules to the
     * corresponding lists
     */
    private void initializeMeldRules() {
        originalMeldRules.add(new TenToAceRunMeld());
        originalMeldRules.add(new AceRunExtraKingMeld());
        originalMeldRules.add(new AceRunExtraQueenMeld());
        originalMeldRules.add(new RoyalMarriageMeld());

        additionalMeldRules.add(new DixMeld());
        additionalMeldRules.add(new AceRunAndRoyalMarriageMeld());
        additionalMeldRules.add(new DoubleRunMeld());
        additionalMeldRules.add(new CommonMarriageMeld());
        additionalMeldRules.add(new PinochleMeld());
        additionalMeldRules.add(new DoublePinochleMeld());
        additionalMeldRules.add(new AcesAroundMeld());
        additionalMeldRules.add(new JacksAboundMeld());
    }

    /**
     * get meld rules list based on whether to support additional meld rules
     *
     * @param supportAddMeld whether to support additional meld rules
     * @return sorted meld rules list by points in descending order
     */
    public List<IMeldRule> getMeldRules(boolean supportAddMeld) {
        List<IMeldRule> meldRules = new ArrayList<>(originalMeldRules);
        if (supportAddMeld) {
            meldRules.addAll(additionalMeldRules);
        }

        // sort meld rules list by points in descending order
        meldRules.sort((s1, s2) -> Integer.compare(s2.getPoints(), s1.getPoints()));
        return meldRules;
    }
}
