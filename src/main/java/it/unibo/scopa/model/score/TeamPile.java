package it.unibo.scopa.model.score;

import java.util.List;
import it.unibo.scopa.model.Card;


/**
 * Cards and scope taken by a team in a deal.
 *
 * @param cards taken cards
 * @param scopaCount number of scope made
 */
public record TeamPile(List<Card> cards, int scopaCount) {

    /**
     * Checks values and copies the list.
     */
    public TeamPile {

        if (scopaCount < 0) {
            throw new IllegalArgumentException("Negative scopa count");
        }
        cards = List.copyOf(cards);
    }
}
