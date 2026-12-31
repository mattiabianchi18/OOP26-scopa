package it.unibo.scopa.model.score;

import java.util.List;

/**
 * Score summary at the end of a deal.
 *
 * @param results list of results for each rule
 */
public record DealScore(List<RuleResult> results) {

    /**
     * Copies the results list.
     */
    public DealScore {
        results = List.copyOf(results);
    }

    /**
     * Total points won by team 1 in this deal.
     *
     * @return team 1 deal points
     */
    public int team1Total() {
        int sum = 0;
        for (final RuleResult res : results) {
            sum += res.team1Points();
        }
        return sum;
    }

    /**
     * Total points won by team 2 in this deal.
     *
     * @return team 2 deal points
     */
    public int team2Total() {
        int sum = 0;
        for (final RuleResult res : results) {
            sum += res.team2Points();
        }
        return sum;
    }
}
