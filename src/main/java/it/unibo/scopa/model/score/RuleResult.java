package it.unibo.scopa.model.score;

import java.util.Objects;

/**
 * Points given by one rule.
 *
 * @param ruleName rule name
 * @param team1Points team 1 points
 * @param team2Points team 2 points
 */
public record RuleResult(String ruleName, int team1Points, int team2Points) {

    /**
     * Checks name and points.
     */
    public RuleResult {
        Objects.requireNonNull(ruleName);
        if (team1Points < 0 || team2Points < 0) {
            throw new IllegalArgumentException("Negative points");
        }
    }
}
