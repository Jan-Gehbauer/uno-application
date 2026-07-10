package uno.model;

/**
 * player status listener
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public interface PlayerStatusListener {
	
	public void playerStatusChanged(Player player, PlayerStatus newStatus);
}