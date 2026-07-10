package uno.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import uno.model.Player;

/**
 * call uno controller
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public class CallUNOController implements ActionListener {

	private Player player;
	
	/**
	 * alternative constructor
	 * 
	 * @param player
	 */
	public CallUNOController(Player player) {
		
		setPlayer(player);
	}
	
	/**
	 * override actionPerformed method
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		
		getPlayer().callUNO();
	}
	
	/**
	 * setter for player
	 * 
	 * @param player
	 */
	private void setPlayer(Player player) {
		
		this.player = player;
	}
	
	/**
	 * getter for player
	 * 
	 * @return player
	 */
	private Player getPlayer() {
		
		return player;
	}
}