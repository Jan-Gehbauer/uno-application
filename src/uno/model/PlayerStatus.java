package uno.model;

/**
 * player status
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public enum PlayerStatus {
	
	PLAYING,
	WAITING,
	WINNER,
	CANNOT_LAY_THIS_CARD,
	CANNOT_DRAW_CARD,
	CANNOT_CALL_UNO,
	CALLING_UNO;
}