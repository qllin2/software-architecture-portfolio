package utils;

import java.util.ArrayList;
import java.util.List;

import ch.aplu.jcardgame.Card;

public class CardUtils {

    /**
     * Get the name of a card
     *
     * @param card
     * @return the name of the card
     */
    public static String getCardName(Card card) {
        Suit suit = (Suit) card.getSuit();
        Rank rank = (Rank) card.getRank();
        return rank.getRankCardValue() + suit.getSuitShortHand();
    }

    /**
     * Check if a list of cards is in a list of card names
     *
     * @param cardList
     * @param cardsToCheck
     * @return true if the list of cards is in the list of card names, false
     * otherwise
     */
    public static boolean checkCardInList(List<Card> cardList, List<String> cardsToCheck) {
        ArrayList<String> cardsToRemove = new ArrayList<>(cardsToCheck);
        for (Card card : cardList) {
            String cardName = getCardName(card);
            cardsToRemove.remove(cardName);
        }
        return cardsToRemove.isEmpty();
    }

    /**
     * Remove a list of cards from a list of cards
     *
     * @param cardList
     * @param cardsToRemove
     * @return the list of cards without the cards to remove
     */
    public static List<Card> removeCardFromList(List<Card> cardList, List<String> cardsToRemove) {
        List<Card> newCardList = new ArrayList<>();
        List<String> newCardsToRemove = new ArrayList<>(cardsToRemove);
        for (Card card : cardList) {
            String cardName = getCardName(card);
            if (newCardsToRemove.contains(cardName)) {
                newCardsToRemove.remove(cardName);
            } else {
                newCardList.add(card);
            }
        }
        return newCardList;
    }
}
