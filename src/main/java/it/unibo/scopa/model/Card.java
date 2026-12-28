package it.unibo.scopa.model;

/**
 * A card of the deck.
 *
 * @param value the value, always from 1 to 10
 * @param suit the suit
 */
public record Card(int value, Suit suit) {

    /**
     * Checks that the card value is valid.
     */
    public Card {
        if (value < 1 || value > 10) {
            throw new IllegalArgumentException("Invalid card value: " + value);
        }
    }
}
