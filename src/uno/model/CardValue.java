package uno.model;

/**
 * this enumeration provides all card values and their sorting value
 * 
 * @author	Jan Gehbauer
 * @since	2019-07-04
 * @version	2.4
 */
public enum CardValue {
	
	NUMBER_0 {
		@Override
		public int getSortingValue() {
			
			return 0;
		}
	},
	NUMBER_1 {
		@Override
		public int getSortingValue() {
			
			return 1;
		}
	},
	NUMBER_2 {
		@Override
		public int getSortingValue() {
			
			return 2;
		}
	},
	NUMBER_3 {
		@Override
		public int getSortingValue() {
			
			return 3;
		}
	},
	NUMBER_4 {
		@Override
		public int getSortingValue() {
			
			return 4;
		}
	},
	NUMBER_5 {
		@Override
		public int getSortingValue() {
			
			return 5;
		}
	},
	NUMBER_6 {
		@Override
		public int getSortingValue() {
			
			return 6;
		}
	},
	NUMBER_7 {
		@Override
		public int getSortingValue() {
			
			return 7;
		}
	},
	NUMBER_8 {
		@Override
		public int getSortingValue() {
			
			return 8;
		}
	},
	NUMBER_9 {
		@Override
		public int getSortingValue() {
			
			return 9;
		}
	},
	SKIP {
		@Override
		public int getSortingValue() {
			
			return 10;
		}
	},
	REVERSE {
		@Override
		public int getSortingValue() {
			
			return 11;
		}
	},
	DRAW_2_PLUS {
		@Override
		public int getSortingValue() {
			
			return 12;
		}
	},
	COLOR_PICKER {
		@Override
		public int getSortingValue() {
			
			return 13;
		}
	},
	DRAW_4_PLUS {
		@Override
		public int getSortingValue() {
			
			return 14;
		}
	};
	
	public abstract int getSortingValue();
}