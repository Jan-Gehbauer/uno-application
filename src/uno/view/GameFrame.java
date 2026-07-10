package uno.view;

import java.util.ArrayList;

import javax.swing.JFrame;

import uno.model.Board;
import uno.model.Player;

/**
 * JFrame to display the game
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
@SuppressWarnings("serial")
public class GameFrame extends JFrame {
	
	/**
	 * alternative constructor
	 * 
	 * @param board
	 */
	public GameFrame(Board board, ArrayList<Player> players) {
		
		setTitle("UNO");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		
		getContentPane().add(new GameView(board, players));
		
		pack();
		setLocationRelativeTo(null);
		setVisible(true);
	}
}