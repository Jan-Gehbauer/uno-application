package uno.model;

import java.util.ArrayList;

import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

/**
 * uno player
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public class Player {
	
	private boolean cardLaid;
	private boolean unoCalled;
	private boolean skipNextPlayer;
	private int cardsToDraw;
	private Direction direction;
	private CardColor desiredColor;
	private Board board;
	private String name;
	private DefaultListModel<Card> cards;
	private PlayerStatusModel status;
	private ArrayList<Player> players;
	
	/**
	 * alternative constructor
	 * 
	 * @param name
	 * @param board
	 */
	public Player(String name, Board board) {
		
		setName(name);
		setBoard(board);
		setCards(new DefaultListModel<Card>());
		setStatus(new PlayerStatusModel(this));
	}
	
	/**
	 * start the game
	 */
	public void startGame() {
		
		playTurn(0, Direction.CLOCKWISE_ROTATION, null);
	}
	
	/**
	 * start of the player turn
	 * 
	 * @param cardsToDraw
	 * @param direction
	 */
	public void playTurn(int cardsToDraw, Direction direction, CardColor desiredColor) {
		
		setCardsToDraw(cardsToDraw);
		setDirection(direction);
		setDesiredColor(desiredColor);
		
		setCardLaid(false);
		setUnoCalled(false);
		setSkipNextPlayer(false);
		
		getStatus().setPlayerStatus(PlayerStatus.PLAYING);
		
		sortCards();
		
		System.out.println("My turn: " + getName());
	}
	
	/**
	 * add a card to the cards
	 * 
	 * @param card
	 */
	public void obtainCard(Card card) {
		
		getCards().addElement(card);
	}
	
	/**
	 * lay a card
	 * 
	 * @param card
	 */
	public void layCard(Card card) {
		
		if (isValid(card)) {
			if (card.getType() == CardType.ACTION_CARD) {
				actionCardAction(card);
			}
			else if (card.getType() == CardType.WILD_CARD) {
				wildCardAction(card);
			}
			
			board.addLaidCard(getCards().remove(getCards().indexOf(card)));
			
			setCardLaid(true);
			
			finishTurn();
		} else {
			getStatus().setPlayerStatus(PlayerStatus.CANNOT_LAY_THIS_CARD);
			
			System.out.println("Cannot lay this card!");
		}
	}
	
	/**
	 * draw a card
	 */
	public void drawCard() {
		
		if (!canLayCard()) {
			Card drawnCard;
			
			drawnCard = getBoard().getCardFromStack();
			
			if (isValid(drawnCard)) {
				if (drawnCard.getType() == CardType.ACTION_CARD) {
					actionCardAction(drawnCard);
				}
				else if (drawnCard.getType() == CardType.WILD_CARD) {
					wildCardAction(drawnCard);
				}
				
				getBoard().addLaidCard(drawnCard);
			} else {
				obtainCard(drawnCard);
			}
			
			finishTurn();
		} else {
			getStatus().setPlayerStatus(PlayerStatus.CANNOT_DRAW_CARD);
			
			System.out.println("Cannot draw card!");
		}
	}
	
	/**
	 * call uno
	 */
	public void callUNO() {
		
		if (getCards().size() == 2 && canLayCard()) {
			setUnoCalled(true);
			getStatus().setPlayerStatus(PlayerStatus.CALLING_UNO);
			
			System.out.println(getName() + ": UNO!");
		} else {
			getStatus().setPlayerStatus(PlayerStatus.CANNOT_CALL_UNO);
			
			System.out.println("Cannot call UNO!");
		}
	}
	
	/**
	 * setter for players
	 * 
	 * @param players
	 */
	public void setPlayers(ArrayList<Player> players) {
		
		this.players = players;
	}
	
	/**
	 * getter for name
	 * 
	 * @return name
	 */
	public String getName() {
		
		return name;
	}
	
	/**
	 * getter for cards
	 * 
	 * @return cards
	 */
	public DefaultListModel<Card> getCards() {
		
		return cards;
	}
	
	/**
	 * getter for status
	 * 
	 * @return status
	 */
	public PlayerStatusModel getStatus() {
		
		return status;
	}
	
	/**
	 * obtain cards from the board
	 * 
	 * @param counter
	 */
	private void obtainCards(int counter) {
		
		for (int i = 0; i < counter; i ++) {
			getCards().addElement(getBoard().getCardFromStack());
		}
	}
	
	/**
	 * skip the next player
	 */
	private void skipNextPlayer() {
		
		setSkipNextPlayer(true);
	}
	
	/**
	 * add cards to draw
	 * 
	 * @param cardsToDraw
	 */
	private void addCardsToDraw(int cardsToDraw) {
		
		setCardsToDraw(getCardsToDraw() + cardsToDraw);
	}
	
	/**
	 * change the direction
	 */
	private void changeDirection() {
		
		if (getDirection() == Direction.CLOCKWISE_ROTATION) {
			setDirection(Direction.COUNTERCLOCKWISE_ROTATION);
		} else {
			setDirection(Direction.CLOCKWISE_ROTATION);
		}
	}
	
	/**
	 * choose any color
	 */
	private void chooseDesiredColor() {
		
		CardColor[] colors;
		CardColor desiredColor;
		
		colors = new CardColor[] { CardColor.BLUE, CardColor.GREEN, CardColor.RED, CardColor.YELLOW };
		
		desiredColor = null;
		
		while (desiredColor == null) {
			desiredColor = (CardColor) JOptionPane.showInputDialog(
					null,
					"Choose any color",
					"Desired Color",
					JOptionPane.PLAIN_MESSAGE,
					null,
					colors,
					CardColor.BLUE
			);
		}
		
		setDesiredColor(desiredColor);
	}
	
	/**
	 * action whenever an action card has been laid
	 * 
	 * @param card
	 */
	private void actionCardAction(Card card) {
		
		if (card.getValue() == CardValue.SKIP) {
			skipNextPlayer();
		}
		else if (card.getValue() == CardValue.REVERSE) {
			changeDirection();
		}
		else if (card.getValue() == CardValue.DRAW_2_PLUS) {
			addCardsToDraw(2);
		}
	}
	
	/**
	 * action whenever a wild card has been laid
	 * 
	 * @param card
	 */
	private void wildCardAction(Card card) {
		
		chooseDesiredColor();
		
		if (card.getValue() == CardValue.DRAW_4_PLUS) {
			addCardsToDraw(4);
		}
	}
	
	/**
	 * end of the player turn
	 */
	private void finishTurn() {
		
		if (!hasCards()) {
			getStatus().setPlayerStatus(PlayerStatus.WINNER);
			
			System.out.println(getName() + " won!");
		}
		else if (getCards().size() == 1) {
			if (!hasCalledUno()) {
				obtainCards(2);
			}
		}
		
		if (getCardsToDraw() > 0) {
			if (!hasLaidCard()) {
				obtainCards(getCardsToDraw());
				setCardsToDraw(0);
			} else {
				if (!(getBoard().getCardOnTop().getValue() == CardValue.DRAW_2_PLUS || getBoard().getCardOnTop().getValue() == CardValue.DRAW_4_PLUS)) {
					obtainCards(getCardsToDraw());
					setCardsToDraw(0);
				}
			}
		}
		
		getStatus().setPlayerStatus(PlayerStatus.WAITING);
		
		switchTurn();
	}
	
	/**
	 * switch the current player
	 */
	private void switchTurn() {
		
		if (getDirection() == Direction.CLOCKWISE_ROTATION) {
			if (!getSkipNextPlayer()) {
				if (getPlayerIndex() == 0 || getPlayerIndex() == 1 || getPlayerIndex() == 2) {
					getPlayers().get(getPlayerIndex() + 1).playTurn(getCardsToDraw(), getDirection(), getDesiredColor());
				} else {
					getPlayers().get(0).playTurn(getCardsToDraw(), getDirection(), getDesiredColor());
				}
			} else {
				if (getPlayerIndex() == 0 || getPlayerIndex() == 1) {
					getPlayers().get(getPlayerIndex() + 2).playTurn(getCardsToDraw(), getDirection(), getDesiredColor());
				}
				else if (getPlayerIndex() == 2) {
					getPlayers().get(0).playTurn(getCardsToDraw(), getDirection(), getDesiredColor());
				} else {
					getPlayers().get(1).playTurn(getCardsToDraw(), getDirection(), getDesiredColor());
				}
			}
		} else {
			if (!getSkipNextPlayer()) {
				if (getPlayerIndex() == 1 || getPlayerIndex() == 2 || getPlayerIndex() == 3) {
					getPlayers().get(getPlayerIndex() - 1).playTurn(getCardsToDraw(), getDirection(), getDesiredColor());
				} else {
					getPlayers().get(3).playTurn(getCardsToDraw(), getDirection(), getDesiredColor());
				}
			} else {
				if (getPlayerIndex() == 2 || getPlayerIndex() == 3) {
					getPlayers().get(getPlayerIndex() - 2).playTurn(getCardsToDraw(), getDirection(), getDesiredColor());
				}
				else if (getPlayerIndex() == 1) {
					getPlayers().get(3).playTurn(getCardsToDraw(), getDirection(), getDesiredColor());
				} else {
					getPlayers().get(2).playTurn(getCardsToDraw(), getDirection(), getDesiredColor());
				}
			}
		}
	}
	
	/**
	 * sort the cards
	 */
	private void sortCards() {
		
		boolean orderChanged;
		
		orderChanged = true;
		
		while (orderChanged) {
			
			orderChanged = false;
			
			for (int i = 0; i < getCards().size(); i ++) {
				if (i < getCards().size() - 1) {
					if (getCards().getElementAt(i).getColor().getSortingValue() > getCards().getElementAt(i + 1).getColor().getSortingValue()) {
						swapCards(i, i + 1);
						orderChanged = true;
					}
				}
			}
		}
		
		orderChanged = true;
		
		while (orderChanged) {
			
			orderChanged = false;
			
			for (int i = 0; i < getCards().size(); i ++) {
				if (i < getCards().size() - 1) {
					if (getCards().get(i).getColor() == getCards().get(i + 1).getColor()) {
						if (getCards().get(i).getValue().getSortingValue() > getCards().get(i + 1).getValue().getSortingValue()) {
							swapCards(i, i + 1);
							orderChanged = true;
						}
					}
				}
			}
		}
	}
	
	/**
	 * swap two cards
	 * 
	 * @param cards
	 * @param i
	 * @param j
	 */
	private void swapCards(int i, int j) {
		
		Card tempCard;
		
		tempCard = getCards().getElementAt(i + 1);
		
		getCards().set(i + 1, getCards().getElementAt(i));
		getCards().set(i, tempCard);
	}
	
	/**
	 * checks whether a card is valid or not
	 * 
	 * @param card
	 * @return valid
	 */
	private boolean isValid(Card card) {
		
		if (card.getType() == CardType.WILD_CARD) {
			return true;
		} else {
			if (getBoard().getCardOnTop().getType() != CardType.WILD_CARD) {
				if (getBoard().getCardOnTop().getColor() == card.getColor() || getBoard().getCardOnTop().getValue() == card.getValue()) {
					return true;
				} else {
					return false;
				}
			} else {
				if (getDesiredColor() == card.getColor() || getBoard().getCardOnTop().getValue() == card.getValue()) {
					return true;
				} else {
					return false;
				}
			}
		}
	}
	
	/**
	 * checks whether the player can lay a card or not
	 * 
	 * @return true if can lay card
	 */
	private boolean canLayCard() {
		
		for (int i = 0; i < getCards().size(); i ++) {
			if (isValid(getCards().get(i))) {
				return true;
			}
		}
		
		return false;
	}
	
	/**
	 * checks whether the player has laid a card or not
	 * 
	 * @return cardLaid
	 */
	private boolean hasLaidCard() {
		
		return getCardLaid();
	}
	
	/**
	 * checks whether the player has called uno or not
	 * 
	 * @return unoCalled
	 */
	private boolean hasCalledUno() {
		
		return getUnoCalled();
	}
	
	/**
	 * checks whether the player has cards or not
	 * 
	 * @return true if this list contains no elements
	 */
	private boolean hasCards() {
		
		return !getCards().isEmpty();
	}
	
	/**
	 * get the player index in the player array
	 * 
	 * @return index
	 */
	private int getPlayerIndex() {
		
		for (int i = 0; i < getPlayers().size(); i ++) {
			if (getPlayers().get(i) == this) {
				return i;
			}
		}
		
		return 0;
	}
	
	/**
	 * setter for card laid
	 * 
	 * @param cardLaid
	 */
	private void setCardLaid(boolean cardLaid) {
		
		this.cardLaid = cardLaid;
	}
	
	/**
	 * getter for card laid
	 * 
	 * @return cardLaid
	 */
	private boolean getCardLaid() {
		
		return cardLaid;
	}
	
	/**
	 * setter for uno called
	 * 
	 * @param unoCalled
	 */
	private void setUnoCalled(boolean unoCalled) {
		
		this.unoCalled = unoCalled;
	}
	
	/**
	 * getter for uno called
	 * 
	 * @return unoCalled
	 */
	private boolean getUnoCalled() {
		
		return unoCalled;
	}
	
	/**
	 * setter for skip next player
	 * 
	 * @param skipNextPlayer
	 */
	private void setSkipNextPlayer(boolean skipNextPlayer) {
		
		this.skipNextPlayer = skipNextPlayer;
	}
	
	/**
	 * getter for skip next player
	 * 
	 * @return skipNextPlayer
	 */
	private boolean getSkipNextPlayer() {
		
		return skipNextPlayer;
	}
	
	/**
	 * setter for cards to draw
	 * 
	 * @param cardsToDraw
	 */
	private void setCardsToDraw(int cardsToDraw) {
		
		this.cardsToDraw = cardsToDraw;
	}
	
	/**
	 * getter for cards to draw
	 * 
	 * @return cardsToDraw
	 */
	private int getCardsToDraw() {
		
		return cardsToDraw;
	}
	
	/**
	 * setter for direction
	 * 
	 * @param direction
	 */
	private void setDirection(Direction direction) {
		
		this.direction = direction;
	}
	
	/**
	 * getter for direction
	 * 
	 * @return direction
	 */
	private Direction getDirection() {
		
		return direction;
	}
	
	/**
	 * setter for desired color
	 * 
	 * @param desiredColor
	 */
	private void setDesiredColor(CardColor desiredColor) {
		
		this.desiredColor = desiredColor;
	}
	
	/**
	 * getter for desired color
	 * 
	 * @return desiredColor
	 */
	private CardColor getDesiredColor() {
		
		return desiredColor;
	}
	
	/**
	 * setter for board
	 * 
	 * @param board
	 */
	private void setBoard(Board board) {
		
		this.board = board;
	}
	
	/**
	 * getter for board
	 * 
	 * @return board
	 */
	private Board getBoard() {
		
		return board;
	}
	
	/**
	 * setter for name
	 * 
	 * @param name
	 */
	private void setName(String name) {
		
		this.name = name;
	}
	
	/**
	 * setter for cards
	 * 
	 * @param cards
	 */
	private void setCards(DefaultListModel<Card> cards) {
		
		this.cards = cards;
	}
	
	/**
	 * setter for status
	 * 
	 * @param status
	 */
	private void setStatus(PlayerStatusModel status) {
		
		this.status = status;
	}
	
	/**
	 * getter for players
	 * 
	 * @return players
	 */
	private ArrayList<Player> getPlayers() {
		
		return players;
	}
}