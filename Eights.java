import java.util.ArrayList;
import java.util.Scanner;

/**
 * Simulates a game of Crazy Eights.
 * See https://en.wikipedia.org/wiki/Crazy_Eights.
 */
public class Eights {

    // private SmartPlayer one;
    // private SmartPlayer two;
    private ArrayList<Player> players;
    private Hand drawPile;
    private Hand discardPile;
    private Scanner in;
    private int currentPlayerIndex; // This keeps track of turn order

    /**
     * Initializes the state of the game.
     */
    public Eights(int numPlayers) {
        Deck deck = new Deck("Deck");
        deck.shuffle();

        players = new ArrayList<>();

        //create num players and deal cards
        for (int i = 0; i < numPlayers; i++) {
            Player p = new SmartPlayer("Player " + (i + 1));
            deck.deal(p.getHand(),5);
            players.add(p);
            
        }
        // deal cards to each player
        // one = new SmartPlayer("Allen");
        // deck.deal(one.getHand(), 5);
        // two = new SmartPlayer("Chris");
        // deck.deal(two.getHand(), 5);

        // turn one card face up
        discardPile = new Hand("Discards");
        deck.deal(discardPile, 1);

        // put the rest of the deck face down
        drawPile = new Hand("Draw pile");
        deck.dealAll(drawPile);

        // create the scanner we'll use to wait for the user
        in = new Scanner(System.in);
        currentPlayerIndex = 0;
    }

    /**
     * Returns true if either hand is empty.
     */
    public boolean isDone() {
        // return one.getHand().isEmpty() || two.getHand().isEmpty();
        for (Player p : players) {
            if (p.getHand().isEmpty()) {
                return true;
            }
            
        }
        return false;
    }

    /**
     * Moves cards from the discard pile to the draw pile and shuffles.
     */
    public void reshuffle() {
        // save the top card
        Card prev = discardPile.popCard();

        // move the rest of the cards
        discardPile.dealAll(drawPile);

        // put the top card back
        discardPile.addCard(prev);

        // shuffle the draw pile
        drawPile.shuffle();
    }

    /**
     * Returns a card from the draw pile.
     */
    public Card drawCard() {
        if (drawPile.isEmpty()) {
            reshuffle();
        }
        return drawPile.popCard();
    }

    /**
     * Switches players.
     */
    public Player nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        return players.get(currentPlayerIndex);
        // if (current == one) {
        //     return two;
        // } else {
        //     return one;
        // }
    }

    /**
     * Displays the state of the game.
     */
    public void displayState() {
        for (Player p : players) {
            p.display();  
        }
        // one.display();
        // two.display();
        discardPile.display();
        // System.out.print("Draw pile: ");
        System.out.println("Draw pile: " + drawPile.size() + " cards");
        //in.nextLine();
    }

    /**
     * One player takes a turn.
     */
    public void takeTurn(Player player) {
        Card prev = discardPile.lastCard();
        Card next = player.play(this, prev);
        discardPile.addCard(next);

        System.out.println(player.getName() + " plays " + next);
        System.out.println();
    }

    // plays multiple games and tracks wins.
    public void playGames(int numGames){
        int[] wins = new int[players.size()];

        for (int g = 0; g < numGames; g++) {
            while (!isDone()) {
                Player current = players.get(currentPlayerIndex);
                displayState();
                takeTurn(current);
                nextPlayer();
                
            }
            // find winner (lowest score)
            Player best = players.get(0);
            for (Player p : players) {
                p.displayScore();
                if (p.score()< best.score()) {
                    best = p;
                    
                }
                
            }
            int winnerIndex = players.indexOf(best);
            wins[winnerIndex]++;

            resetGame();
        }
        // pint results
        System.out.println("Result after " + numGames + " games ");
        for (int i = 0; i < players.size(); i++) {
            System.out.println(players.get(i).getName() + "wins: " + wins[i]);
            
        }
    }

    private void resetGame(){

        Deck deck = new Deck("Deck");
        deck.shuffle();

        for(Player p: players){
            while (!p.getHand().isEmpty()) {
                p.getHand().popCard();
                
        }
        deck.deal(p.getHand(), 5);
    }
        discardPile = new Hand("Discards");
        deck.deal(discardPile, 1);

        drawPile = new Hand("Draw pile");
        deck.dealAll(drawPile);

        currentPlayerIndex = 0;
}
        // while (!one.getHand().isEmpty()) {
        //     one.getHand().popCard();
            
        // }

        // while (!two.getHand().isEmpty()) {
        //     two.getHand().popCard();  
        // }
        
        // deck.deal(two.getHand(), 5);

        // turn one card face up


        // put the rest of the deck face down



    // }
    /**
     * Plays the game.
     */
    // public void playGame() {
        
    //     int oneWins = 0;
    //     int twoWins = 0;
    //     // keep playing until there's a winner
    //     for(int i=0; i < 100; i++){
    //         Player player = one;
    //         while (!isDone()) {
    //             displayState();
    //             takeTurn(player);
    //             player = nextPlayer(player);
    //         }

            // display the final score
    //         one.displayScore();
    //         two.displayScore();

    //         if(one.score() < two.score()){
    //             oneWins++;
    //         }
    //         else {
    //             twoWins++;
    //         }

    //         resetGame();
    // }

    // System.out.println("One wins: " + oneWins);
    // System.out.println("Two wins: " + twoWins);
    // }

    /**
     * Creates the game and runs it.
     */
    public static void main(String[] args) {
        Eights game = new Eights(3);
        game.playGames(100);
    
    }
}

//Exercise 14.3 One limitation of the program we wrote in this chapter is that it only handles two players. Modify the Eights class to create an ArrayList of players, and modify nextPlayer to select the next player.