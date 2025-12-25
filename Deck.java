import java.util.Random;

public class Deck {
	Card[] card;
	int topCard;

	public Deck() {
		 card = new Card[52]; 
		Suit suit[] = Suit.values(); 
		Rank rank[] = Rank.values();
		int counter = 0;

		for(int i = 0; i < suit.length; i++)
			for(int j = 0; j < rank.length; j++)
				card [counter++] = new Card(suit[i], rank[j]);
	} 


		public void display(){
   			 for(int i = 0; i < card.length; i++)
       				 System.out.println(card[i]);
		} 


		public void shuffle() {


			for (int i = 0; i<7000; i++){

			Random rand = new Random();
			int ran = rand.nextInt(52);

			Card temp = card[ran];
		        card[ran]=card[0];
        		card[0]=temp;
   			 }
		}


		public Card draw() { 
			return card[0];
	

	} 
}


