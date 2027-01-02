package it.unibo.scopa.model.score;

/**
 * Rule that counts the scopa made in the deal.
 */
public final class ScopaRule implements ScoringRule {

    @Override
    public String getName() {
        return "Scopa";
    }

    @Override
    public RuleResult evaluate(final TeamPile team1, final TeamPile team2) {
        return new RuleResult(getName(), team1.scopaCount(), team2.scopaCount());
    }
}
