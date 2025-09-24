import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("ArrayLists!");

        // create the king of hearts for testing
        Card testCard = new Card("Hearts", "K");
        // System.out.println(testCard);

        // create an empty arraylist of cards called deck
        ArrayList<Card> deck = new ArrayList<>();

        // add the king of hearts to the deck
        deck.add(testCard);

        // use get to print out the first card in the deck
        // System.out.println(deck.get(0));

        // a string array of all the values a card can have
        String[] values = {"2", "3", "4", "5","6", "7", "8", "9", "10", "J", "Q", "K", "A"};

        // add all the spades to the deck
        for (String value : values){
            deck.add(new Card("Spades", value));
        }

        // loop through arraylist by index to print the deck
        System.out.println("The deck contains:");
        for (int i = 0; i < deck.size(); i++){
            System.out.println(deck.get(i));
        }

        // update an element at the specified index in this case replacing the 5 of Spades with the newly created 7 of diamonds
        deck.set(4, new Card("Diamonds", "7"));

        // loop through arraylist using an enhanced for loop
        System.out.println("The deck contains:");
        for (Card card: deck){
            System.out.println(card);
        }

        // create a new empty arraylist of cards called hand
        ArrayList<Card> hand = new ArrayList<>();

        // deal the last two cards into the hand
        for (int i = 0; i < 2; i++){
            Card movingCard = deck.removeLast();
            hand.add(movingCard);
            // one line alternative
            // hand.add(deck.removeLast());
        }

        // print out the deck again after dealing two cards
        System.out.println("The deck contains:");
        for (Card card: deck){
            System.out.println(card);
        }

        // print out the hand, now containing two cards
        System.out.println("The hand contains:");
        for (Card card: hand){
            System.out.println(card);
        }
    }
}