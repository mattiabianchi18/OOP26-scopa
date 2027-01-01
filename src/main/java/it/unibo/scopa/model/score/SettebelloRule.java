package it.unibo.scopa.model.score;

import it.unibo.scopa.model.Card;
import it.unibo.scopa.model.Suit;

/**
 * Rule for the 7 di denari point.
 */
public final class SettebelloRule implements ScoringRule {

    private static final Card SETTEBELLO = new Card(7, Suit.DENARI);

    @Override
    public String getName() {
        return "Settebello";
    }

    @Override
    public RuleResult evaluate(final TeamPile team1, final TeamPile team2) {
        int pts1 = 0;
        int pts2 = 0;

        if (team1.cards().contains(SETTEBELLO)) {
            pts1 = 1;
        } else if (team2.cards().contains(SETTEBELLO)) {
            pts2 = 1;
        }
        return new RuleResult(getName(), pts1, pts2);
    }
}
