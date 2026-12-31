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
        final List<Capture> sameValue = cards.stream()
                .filter(c -> c.value() == card.value())
                .map(c -> new Capture(card, List.of(c)))
                .toList();
        if (!sameValue.isEmpty()) {
            return sameValue;
        }

        return allGroups().stream()
                .filter(group -> sum(group) == card.value())
                .map(group -> new Capture(card, group))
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

    private List<List<Card>> allGroups() {
        final List<List<Card>> groups = new ArrayList<>();
        groups.add(List.of());
        for (final Card c : cards) {
            final List<List<Card>> newGroups = new ArrayList<>();
            for (final List<Card> group : groups) {
                final List<Card> bigger = new ArrayList<>(group);
                bigger.add(c);
                newGroups.add(bigger);
            }
            groups.addAll(newGroups);
        }
        return groups;
    }

    private int sum(final List<Card> group) {
        return group.stream().mapToInt(Card::value).sum();
    }

}
