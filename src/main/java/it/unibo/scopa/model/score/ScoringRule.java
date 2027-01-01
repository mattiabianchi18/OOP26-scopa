package it.unibo.scopa.model.score;

/**
 * Scoring rule for the end of a deal.
 */
public interface ScoringRule {

    /**
     * The name of the rule.
     *
     * @return rule name
     */
    String getName();

    /**
     * Calculates points for two teams.
     *
     * @param team1 first team pile
     * @param team2 second team pile
     * @return point assigned
     */
    RuleResult evaluate(TeamPile team1, TeamPile team2);
}
