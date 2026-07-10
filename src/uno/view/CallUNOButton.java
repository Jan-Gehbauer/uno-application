package uno.view;

import javax.swing.JButton;

import uno.controller.CallUNOController;
import uno.model.Player;

/**
 * button to call uno
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
@SuppressWarnings("serial")
public class CallUNOButton extends JButton {
	
	/**
	 * alternative constructor
	 */
	public CallUNOButton(Player player) {
		
		setText("Call UNO");
		addActionListener(new CallUNOController(player));
	}
}