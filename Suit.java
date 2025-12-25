public enum Suit {

	SPADES("s"), HEARTS("h"), DIAMONDS("d"), CLUBS("c");
		
		String symbol;

		Suit (String s) {
		this.symbol = s;
	}

	public String getSymbol() {
    		return symbol;
	}


}
