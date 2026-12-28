package it.unibo.scopa.model;

import java.util.List;

/**
 * A capture made by a player.
 * 
 * @param playedCard the card played
 * @param takenCards the cards taken
 */
public record Capture(Card playedCard, List<Card> takenCards) {

    /**
     * Checks that at least one card is taken and copies the list.
     */
    public Capture {

        if (takenCards.isEmpty()) {
            throw new IllegalArgumentException("There is no capture");
        }

        takenCards = List.copyOf(takenCards);
    }
}
