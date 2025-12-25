public class Card {

	//Cards c = new Cards[52];


	public final Suit suit;
	public final Rank rank;

	public Card (Suit suit, Rank rank) {
		this.suit = suit;
		this.rank = rank;
	}

	public String toString() {
		return String.format("%s of %s",rank, suit);
	}

	public Suit getSuit() {
		return suit;
	}

	public Rank getRank() {
		return rank;
	}


}