package uno.view;

import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import uno.model.Card;
import uno.model.CardType;

/**
 * card view
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
@SuppressWarnings("serial")
public class CardView extends ImageIcon {
	
	/**
	 * alternative constructor
	 * 
	 * @param card
	 */
	public CardView(Card card) {
		
		if (card.getType() != CardType.WILD_CARD) {
			try {
				setImage(ImageIO.read(new File("cards\\" + card.getColor() + "\\" + card.getColor() + "_" + card.getValue() + ".png")));
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else {
			try {
				setImage(ImageIO.read(new File("cards\\wild_cards\\" + card.getValue() + ".png")));
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	/**
	 * get a scaled instance of the image icon
	 * 
	 * @return scaled instance
	 */
	public ImageIcon getScaledInstance() {
		
		return new ImageIcon(getImage().getScaledInstance(160, 240, Image.SCALE_DEFAULT));
	}
}