package uno.model;

import java.util.Stack;

/**
 * class to generate a card deck
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public class CardDeckFactory {
	
	/**
	 * generate a card deck with all 108 cards
	 * 
	 * @return cardDeck
	 */
	public static Stack<Card> generateCardDeck() {
		
		Stack<Card> cardDeck;
		
		cardDeck = new Stack<Card>();
		
		// generate blue cards
		cardDeck.add(new NumberCard(CardColor.BLUE, CardValue.NUMBER_0));
		
		for (int i = 0; i < 2; i ++) {
			cardDeck.add(new NumberCard(CardColor.BLUE, CardValue.NUMBER_1));
			cardDeck.add(new NumberCard(CardColor.BLUE, CardValue.NUMBER_2));
			cardDeck.add(new NumberCard(CardColor.BLUE, CardValue.NUMBER_3));
			cardDeck.add(new NumberCard(CardColor.BLUE, CardValue.NUMBER_4));
			cardDeck.add(new NumberCard(CardColor.BLUE, CardValue.NUMBER_5));
			cardDeck.add(new NumberCard(CardColor.BLUE, CardValue.NUMBER_6));
			cardDeck.add(new NumberCard(CardColor.BLUE, CardValue.NUMBER_7));
			cardDeck.add(new NumberCard(CardColor.BLUE, CardValue.NUMBER_8));
			cardDeck.add(new NumberCard(CardColor.BLUE, CardValue.NUMBER_9));
			cardDeck.add(new ActionCard(CardColor.BLUE, CardValue.SKIP));
			cardDeck.add(new ActionCard(CardColor.BLUE, CardValue.REVERSE));
			cardDeck.add(new ActionCard(CardColor.BLUE, CardValue.DRAW_2_PLUS));
		}
		
		// generate green cards
		cardDeck.add(new NumberCard(CardColor.GREEN, CardValue.NUMBER_0));
		
		for (int i = 0; i < 2; i ++) {
			cardDeck.add(new NumberCard(CardColor.GREEN, CardValue.NUMBER_1));
			cardDeck.add(new NumberCard(CardColor.GREEN, CardValue.NUMBER_2));
			cardDeck.add(new NumberCard(CardColor.GREEN, CardValue.NUMBER_3));
			cardDeck.add(new NumberCard(CardColor.GREEN, CardValue.NUMBER_4));
			cardDeck.add(new NumberCard(CardColor.GREEN, CardValue.NUMBER_5));
			cardDeck.add(new NumberCard(CardColor.GREEN, CardValue.NUMBER_6));
			cardDeck.add(new NumberCard(CardColor.GREEN, CardValue.NUMBER_7));
			cardDeck.add(new NumberCard(CardColor.GREEN, CardValue.NUMBER_8));
			cardDeck.add(new NumberCard(CardColor.GREEN, CardValue.NUMBER_9));
			cardDeck.add(new ActionCard(CardColor.GREEN, CardValue.SKIP));
			cardDeck.add(new ActionCard(CardColor.GREEN, CardValue.REVERSE));
			cardDeck.add(new ActionCard(CardColor.GREEN, CardValue.DRAW_2_PLUS));
		}
		
		// generate red cards
		cardDeck.add(new NumberCard(CardColor.RED, CardValue.NUMBER_0));
		
		for (int i = 0; i < 2; i ++) {
			cardDeck.add(new NumberCard(CardColor.RED, CardValue.NUMBER_1));
			cardDeck.add(new NumberCard(CardColor.RED, CardValue.NUMBER_2));
			cardDeck.add(new NumberCard(CardColor.RED, CardValue.NUMBER_3));
			cardDeck.add(new NumberCard(CardColor.RED, CardValue.NUMBER_4));
			cardDeck.add(new NumberCard(CardColor.RED, CardValue.NUMBER_5));
			cardDeck.add(new NumberCard(CardColor.RED, CardValue.NUMBER_6));
			cardDeck.add(new NumberCard(CardColor.RED, CardValue.NUMBER_7));
			cardDeck.add(new NumberCard(CardColor.RED, CardValue.NUMBER_8));
			cardDeck.add(new NumberCard(CardColor.RED, CardValue.NUMBER_9));
			cardDeck.add(new ActionCard(CardColor.RED, CardValue.SKIP));
			cardDeck.add(new ActionCard(CardColor.RED, CardValue.REVERSE));
			cardDeck.add(new ActionCard(CardColor.RED, CardValue.DRAW_2_PLUS));
		}
		
		// generate yellow cards
		cardDeck.add(new NumberCard(CardColor.YELLOW, CardValue.NUMBER_0));
		
		for (int i = 0; i < 2; i ++) {
			cardDeck.add(new NumberCard(CardColor.YELLOW, CardValue.NUMBER_1));
			cardDeck.add(new NumberCard(CardColor.YELLOW, CardValue.NUMBER_2));
			cardDeck.add(new NumberCard(CardColor.YELLOW, CardValue.NUMBER_3));
			cardDeck.add(new NumberCard(CardColor.YELLOW, CardValue.NUMBER_4));
			cardDeck.add(new NumberCard(CardColor.YELLOW, CardValue.NUMBER_5));
			cardDeck.add(new NumberCard(CardColor.YELLOW, CardValue.NUMBER_6));
			cardDeck.add(new NumberCard(CardColor.YELLOW, CardValue.NUMBER_7));
			cardDeck.add(new NumberCard(CardColor.YELLOW, CardValue.NUMBER_8));
			cardDeck.add(new NumberCard(CardColor.YELLOW, CardValue.NUMBER_9));
			cardDeck.add(new ActionCard(CardColor.YELLOW, CardValue.SKIP));
			cardDeck.add(new ActionCard(CardColor.YELLOW, CardValue.REVERSE));
			cardDeck.add(new ActionCard(CardColor.YELLOW, CardValue.DRAW_2_PLUS));
		}
		
		// generate wild cards
		for (int i = 0; i < 4; i ++) {
			cardDeck.add(new WildCard(CardValue.COLOR_PICKER));
			cardDeck.add(new WildCard(CardValue.DRAW_4_PLUS));
		}
		
		return cardDeck;
	}
}