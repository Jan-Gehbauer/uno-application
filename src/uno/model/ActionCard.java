package uno.model;

/**
 * action card
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public class ActionCard extends Card {

	/**
	 * alternative constructor
	 * 
	 * @param color
	 * @param value
	 */
	public ActionCard(CardColor color, CardValue value) {
		
		super(color, value);
		
		setType(CardType.ACTION_CARD);
	}
}