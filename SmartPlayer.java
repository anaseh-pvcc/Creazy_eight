public class SmartPlayer extends Player {
    
    public SmartPlayer(String name){
        super(name);
        hand = new Hand(name);
    }

    public Card play(Eights eights, Card prev){

        Card bestCandidate = null;
        int index = 0;
        for (int i = 0; i < hand.size(); i++) {
            Card card = hand.getCard(i);

            // if (card.getRank() == 8)
            //     return hand.popCard(i);
            if (card.getSuit() == prev.getSuit() || 
                card.getRank() == prev.getRank()) {
                
                if (card.getRank() == 8)
                    return hand.popCard(i);
                    
                if(bestCandidate == null){
                    bestCandidate = card;
                    index = i;
                }
                else if(card.getRank()>bestCandidate.getRank()){
                    bestCandidate = card;
                    index = i;
                }
            }
        }
        if(bestCandidate != null)
            return hand.popCard(index);
        else{
            bestCandidate = drawForMatch(eights, prev);
            index = hand.size() - 1;
        }

        return hand.popCard(index);

    }
}

// Exercise 14.1 Design a better strategy for the Player.play method. For example, if there are multiple cards you can play, and one of them is an eight, you might want to play the eight.

// Think of other ways you can minimize penalty points, such as playing the highest-ranking cards first. Write a new class that extends Player and overrides play to implement your strategy.

// NOTE: I did not override play(), but the method that does the compares . . .