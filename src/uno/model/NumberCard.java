package uno.model;

/**
 * number card
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public class NumberCard extends Card {
	
	/**
	 * alternative constructor
	 * 
	 * @param color
	 * @param value
	 */
	public NumberCard(CardColor color, CardValue value) {
		
		super(color, value);
		
		setType(CardType.NUMBER_CARD);
	}
}