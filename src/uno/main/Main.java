package uno.main;

import java.util.ArrayList;

import uno.model.Board;
import uno.model.Dealer;
import uno.model.Player;
import uno.view.GameFrame;

/**
 * main
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public class Main {
	
	/**
	 * main method
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		
		Board board;
		Dealer dealer;
		ArrayList<Player> players;
		
		board = new Board();
		
		players = new ArrayList<Player>();
		
		for (int i = 0; i < 4; i ++) {
			players.add(new Player("Player " + (i + 1), board));
		}
		
		for (int i = 0; i < players.size(); i ++) {
			players.get(i).setPlayers(players);
		}
		
		new GameFrame(board, players);
		
		dealer = new Dealer();
		dealer.spreadOut(players);
		dealer.addCardStack(board);
		
		players.get(0).startGame();
	}
}