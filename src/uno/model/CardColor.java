package uno.model;

/**
 * this enumeration provides all card colors and their sorting value
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public enum CardColor {
	
	BLUE {
		@Override
		public int getSortingValue() {
			
			return 0;
		}
	},
	GREEN {
		@Override
		public int getSortingValue() {
			
			return 1;
		}
	},
	RED {
		@Override
		public int getSortingValue() {
			
			return 2;
		}
	},
	YELLOW {
		@Override
		public int getSortingValue() {
			
			return 3;
		}
	},
	BLACK {
		@Override
		public int getSortingValue() {
			
			return 4;
		}
	};
	
	public abstract int getSortingValue();
}