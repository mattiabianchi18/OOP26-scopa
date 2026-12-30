package it.unibo.scopa.model;

import java.util.List;

/**
 * Match info visible to the current player.
 */
public interface GameState {

    /**
     * Hand of the current player.
     *
     * @return cards in hand
     */
    List<Card> getCurrentHand();

    /**
     * Cards face up on the table.
     *
     * @return table cards
     */
    List<Card> getTableCards();

    /**
     * Possible captures with the given card.
     *
     * @param card card to play
     * @return list of valid captures
     */
    List<Capture> getValidCaptures(Card card);

    /**
     * Cards taken so far by the player's team.
     *
     * @return own team cards
     */
    List<Card> getOwnTeamCapturedCards();

    /**
     * Cards taken so far by the other team.
     *
     * @return opponent cards
     */
    List<Card> getOpponentTeamCapturedCards();

    /**
     * Checks if the game has 4 players in pairs.
     *
     * @return true if 4 players, false if 2
     */
    boolean isTeamMode();

    /**
     * Checks if the player's team made the last capture.
     *
     * @return true if last capture was by own team
     */
    boolean hasOwnTeamLastCapture();

    /**
     * Checks if the deck is finished.
     *
     * @return true if empty
     */
    boolean isDeckEmpty();

    /**
     * Total match points of the player's team.
     *
     * @return own team points
     */
    int getOwnTeamScore();

    /**
     * Total match points of the other team.
     *
     * @return opponent points
     */
    int getOpponentTeamScore();

}
