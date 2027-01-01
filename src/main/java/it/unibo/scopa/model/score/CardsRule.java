package it.unibo.scopa.model.score;

/**
 * Cards Rule assigns one poit to the team with the most cards.
 */
public final class CardsRule implements ScoringRule {

    @Override
    public String getName() {
        return "Carte";
    }

    @Override
    public RuleResult evaluate(final TeamPile team1, final TeamPile team2) {
        final int cards1 = team1.cards().size();
        final int cards2 = team2.cards().size();
        int pts1 = 0;
        int pts2 = 0;

        if (cards1 > cards2) {
            pts1 = 1;
        } else if (cards2 > cards1) {
            pts2 = 1;
        }
        return new RuleResult(getName(), pts1, pts2);
    }
}
