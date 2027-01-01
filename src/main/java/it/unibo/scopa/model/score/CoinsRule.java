package it.unibo.scopa.model.score;

import java.util.List;

import it.unibo.scopa.model.Card;
import it.unibo.scopa.model.Suit;

/**
 * Rule for the denari point.
 */
public final class CoinsRule implements ScoringRule {

    @Override
    public String getName() {
        return "Denari";
    }

    private static int countDenari(final List<Card> cards) {
        int count = 0;

        for (final Card card : cards) {
            if (card.suit() == Suit.DENARI) {
                count++;
            }
        }
        return count;
    }

    @Override
    public RuleResult evaluate(final TeamPile team1, final TeamPile team2) {
        final int coins1 = countDenari(team1.cards());
        final int coins2 = countDenari(team2.cards());
        int pts1 = 0;
        int pts2 = 0;

        if (coins1 > coins2) {
            pts1 = 1;
        } else if (coins2 > coins1) {
            pts2 = 1;
        }
        return new RuleResult(getName(), pts1, pts2);
    }
}
