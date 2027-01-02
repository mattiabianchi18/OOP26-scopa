package it.unibo.scopa.model.score;

import java.util.List;
import it.unibo.scopa.model.Card;
import it.unibo.scopa.model.Suit;

/**
 * Rule for the primiera point.
 */
public final class PrimieraRule implements ScoringRule {

    private static final int[] PRIMIERA_POINTS = {16, 12, 13, 14, 15, 18, 21, 10, 10, 10};

    @Override
    public String getName() {
        return "Primiera";
    }

    @Override
    public RuleResult evaluate(final TeamPile team1, final TeamPile team2) {
        final int score1 = getPrimieraValue(team1.cards());
        final int score2 = getPrimieraValue(team2.cards());
        int pts1 = 0;
        int pts2 = 0;

        if (score1 > score2) {
            pts1 = 1;
        } else if (score2 > score1) {
            pts2 = 1;
        }
        return new RuleResult(getName(), pts1, pts2);
    }

    private static int getPrimieraValue(final List<Card> cards) {
        int total = 0;
        boolean missingSuit = false;

        for (final Suit suit : Suit.values()) {
            int maxSuit = 0;
            for (final Card card : cards) {
                if (card.suit() == suit) {
                    final int points = PRIMIERA_POINTS[card.value() - 1];
                    if (points > maxSuit) {
                        maxSuit = points;
                    }
                }
            }
            if (maxSuit == 0) {
                missingSuit = true;
            }
            total += maxSuit;
        }

        if (missingSuit) {
            total = 0;
        }
        return total;
    }
}
