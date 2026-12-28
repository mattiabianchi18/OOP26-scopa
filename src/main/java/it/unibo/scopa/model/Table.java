package it.unibo.scopa.model;

import java.util.List;

/**
 * The cards face up on the table.
 */
public interface Table {

    /**
     * Tells whether there are no cards on the table.
     *
     * @return true if the table is empty
     */
    boolean isEmpty();

    /**
     * Gives the cards currently on the table.
     *
     * @return an unmodifiable copy of the cards on the table
     */
    List<Card> getCards();

    /**
     * Computes all the captures allowed by the rules with the given card.
     * A capture takes one card with the same value, or more cards whose values
     * add up to it. If at least one card on the table has the same value,
     * captures by sum are not allowed. This method does not change the table.
     *
     * @param card the card to play
     * @return the valid captures, or an empty list if nothing can be taken
     */
    List<Capture> getValidCaptures(Card card);

    /**
     * Puts a card on the table.
     *
     * @param card the card to add
     */
    void addCard(Card card);

    /**
     * Removes from the table the cards taken by the given capture.
     * The played card is not added to the table.
     *
     * @param capture the capture chosen by the player
     */
    void applyCapture(Capture capture);

    /**
     * Removes all the cards from the table, at the end of a deal.
     *
     * @return the cards that were on the table
     */
    List<Card> removeAll();
}
