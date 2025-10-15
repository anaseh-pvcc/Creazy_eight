public class EightsCard extends Card{

    public EightsCard(int rank, int suit){
        super(rank, suit);
    }

    public boolean match(EightsCard other){
        return this.getRank() == 8 ||
        this.getSuit() == other.getSuit() || 
        this.getRank() == other.getRank();
    }

    public int scoreCard(){
        int rank = getRank();
        if (rank == 8) return 20;
        if (rank > 10) return 10; // this is of J, Q, K
        return rank;
        
            
    }
}
// Exercise 14.4 When we designed the program for this chapter, we tried to minimize the number of classes. As a result, we ended up with a few awkward methods. For example, cardMatches is a static method in Player, but it would be more natural if it were an instance method in Card.

// The problem is that Card is supposed to be useful for any card game, not just Crazy Eights. You can solve this problem by adding a new class, EightsCard, that extends Card and provides a method, match, that checks whether two cards match according to the rules of Crazy Eights.

// At the same time, you could create a new class, EightsHand, that extends Hand and provides a method, scoreHand, that adds up the scores of the cards in the hand. And while you’re at it, you could add a method named scoreCard to EightsCard.