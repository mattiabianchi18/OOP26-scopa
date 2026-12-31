package it.unibo.scopa.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Default implementation of the table.
 */
public final class TableImpl implements Table {

    private final List<Card> cards = new ArrayList<>();

    @Override
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    @Override
    public List<Card> getCards() {
        return List.copyOf(cards);
    }

    @Override
    public List<Capture> getValidCaptures(final Card card) {
        return cards.stream()
                .filter(c -> c.value() == card.value())
                .map(c -> new Capture(card, List.of(c)))
                .toList();
    }

    @Override
    public void addCard(final Card card) {
        cards.add(card);
    }

    @Override
    public void applyCapture(final Capture capture) {
        if (!cards.containsAll(capture.takenCards())) {
            throw new IllegalArgumentException("Some taken cards are not on the table");
        }
        cards.removeAll(capture.takenCards());
    }

    @Override
    public List<Card> removeAll() {
        final List<Card> lastCards = List.copyOf(cards);
        cards.clear();
        return lastCards;
    }

}
