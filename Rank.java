public enum Rank {
	ACE("ace",1), TWO("two",1), THREE("three",1), FOUR("four",1), FIVE("five",1), SIX("six",1), SEVEN("seven",1), EIGHT("eight",1), NINE("nine",1), TEN("ten",1), JACK("jack",1), QUEEN("queen",1), KING("king",13);

	private final String name;
	private final int value;

	Rank (String name, int value) {
		this.name = name;
		this.value = value;
	}

	public String getName() {
		return name;
	}
	
	public int getValue() {
		return value;
	}

}