package uno.view;

import javax.swing.JButton;

import uno.controller.DrawCardController;
import uno.model.Player;

/**
 * button to draw a card
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
@SuppressWarnings("serial")
public class DrawCardButton extends JButton {
	
	/**
	 * alternative constructor
	 */
	public DrawCardButton(Player player) {
		
		setText("Draw Card");
		addActionListener(new DrawCardController(player));
	}
}