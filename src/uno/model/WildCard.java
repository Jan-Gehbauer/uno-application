package uno.model;

/**
 * wild card
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public class WildCard extends Card {
	
	/**
	 * alternative constructor
	 * 
	 * @param value
	 */
	public WildCard(CardValue value) {
		
		super(CardColor.BLACK, value);
		
		setType(CardType.WILD_CARD);
	}
}