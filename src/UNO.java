/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;


//Main controller class for the UNO card game.Handles player turns, card distribution, and win conditions.
public class UNO {
     ArrayList <Player> players;           //total number of player
 
    private Card current;                  //current card
    private Deck deck;                     //deck
    
    //constructor
    public UNO (){
       
        this.current=new Card();
        this.players=new ArrayList<Player>();
        this.deck = new Deck(); 
    
    }
    
  
//for signing up the player
//Initializes the game by creating and registering players. Currently supports two simulated players.

    public  void initialize(){
		
		//adding players to the list
		for(int i = 0 ; i < 2 ; i++){
                  players.add(new Player("Player "+(i+1)));
                        
		}
		
	}
            
//Distributes an equal number of cards (7) to each player at the start of the game.
 
        public void distributeCards(){
              
            for(int i=0;i<this.players.size();i++){
                draw( 7,this.players.get(i));
        }
    }
// For drawing cards
 //Draws a specified number of cards and adds them to the given player's hand.
 //@param cards  number of cards to draw
 //@param player the player receiving the cards

    public  void draw(int cards, Player player)
    {
        for (int i = 0; i < cards; i++)
            player.getHand().addCard(new Card());
            
    }

      public void showStats(){
        
		 showNumCard();
                 System.out.print("Top Card: " +this.getCurrent().getFace()+"\t\t");
                 deck.CardsInDeck(players.size()+1);
		System.out.println("---------------------------------------"
				+ "-----------------------------------------");
        
       
    }
       
    //show the total number of cards of each player
     public  void showNumCard()
    {
       
           for (int i = 0; i < players.size(); i++){
               
            System.out.print(players.get(i).getName().toUpperCase()
            +"["+players.get(i).getHand().getNumCards()+"]        ");
        }
           
     System.out.println( );
    }
            
    //show the top card and the player cards
    public  void showCard()
    {
       //tells the player turn
        for(int i=0;i<players.size();i++){
            System.out.print(players.get(i).getName().toUpperCase()+"'s Hand!" +"\t\t");
         
             //display cards of the player
             for (int j = 0; j < players.get(i).getHand().getNumCards(); j++)
                    {
                        
                        System.out.print((players.get(i).getHand().showCard(j)) + "  ");
                    }
             System.out.println( );
        }
            System.out.println("---------------------------------------"
				+ "-----------------------------------------");
        
    }
//method for two simulated players to play uno
//Core game loop that manages turns, card placement rules, special card effects, and determines the winner.
    public void play(){
         
     
        int choiceIndex; // Index of chosen card for both players
       
           int win = 0;// 0 - no result; 1 -player 1 win; 2 - player 2.
           Card topCard = getCurrent();// card on top of the "pile"
          String   currentColor = topCard.color; // Mainly used for wild cards
  
          players.get(0).setTurn(true);//initializing the game by player 1 turns
          
          //loop untill no win
            while (win==0){
               
                   if(players.get(0).isTurn()){ //checking if its player 1 turn or not
                       
                        System.out.println(players.get(0).getName()+" Turn");
                        choiceIndex = 0;
                        System.out.println("\nThe top card is: " + topCard.getFace());//showing top card
                        // Finding a card to place
                    for (choiceIndex = 0; choiceIndex < players.get(0).getHand().cardList.size(); choiceIndex++)
                    {
                        //if find a matching card then break the loop
                        if ( ((Card)  players.get(0).getHand().cardList.get(choiceIndex)).canPlace(topCard, currentColor) ) // Searching for playable cards
                            break; 
                    }
                    //if there is no matching card then draw card
                    if (choiceIndex == players.get(0).getHand().cardList.size() )
                    {
                         System.out.println("I've got nothing! Drawing cards...");
                         draw(1,players.get(0));
                         players.get(1).setTurn(true);//set next player turn to true
                         players.get(0).setTurn(false);//set this player turn to false
                    }else 
                    {
                        //when find a matching card
                         topCard = (Card) players.get(0).getHand().cardList.get(choiceIndex); //setting top card
                         players.get(0).getHand().cardList.remove(choiceIndex);//removing card from player hand
                         currentColor = topCard.color;//setting color
                         System.out.println("I choose " + topCard.getFace() + " !");//get face of the card
                   
                         players.get(1).setTurn(true);//set next player turn to true
                         players.get(0).setTurn(false);//set this player turn to false
                    // Must do as part of each turn because topCard can stay the same through a round
                         if (topCard.value >= 10)
                         {
                             
                         
                             players.get(1).setTurn(false);// Skipping turn
                         
                             switch (topCard.value)
                             {
                                 case 12: // Draw 2
                                 System.out.println("Drawing 2 cards for you...");
                                 draw(2,players.get(1));
                                 break;

                                 case 13: case 14: // Wild cards                         
                                 do // Picking a random color that's not none
                                 {
                                     currentColor = new Card().color;
                                 } while (currentColor == "none");

                                 System.out.println("New color is " + currentColor);
                                 if (topCard.value == 14) // Wild draw 4
                                 {
                                     System.out.println("Drawing 4 cards for you...");
                                     draw(4,players.get(1));
                                 }
                                 break;
                             }
                         }
               }}else{
                       
                       System.out.println(players.get(1).getName()+" Turn");
                           choiceIndex = 0;
                        System.out.println("\nThe top card is: " + topCard.getFace());//showing top card
                        // Finding a card to place
                    for (choiceIndex = 0; choiceIndex < players.get(1).getHand().cardList.size(); choiceIndex++)
                    { //if find a matching card then break the loop
                        if ( ((Card)  players.get(1).getHand().cardList.get(choiceIndex)).canPlace(topCard, currentColor) ) // Searching for playable cards
                            break; 
                    }//if there is no matching card then draw card
                    if (choiceIndex == players.get(1).getHand().cardList.size() )
                    {
                         System.out.println("I've got nothing! Drawing cards...");
                         draw(1,players.get(1));
                          players.get(0).setTurn(true);//set next player turn to true
                         players.get(1).setTurn(false);//set this player turn to false
                    }else 
                    {//when find a matching card
                         topCard = (Card) players.get(1).getHand().cardList.get(choiceIndex);//setting top card
                         players.get(1).getHand().cardList.remove(choiceIndex);//removing card from player hand
                         currentColor = topCard.color;
                         System.out.println("I choose " + topCard.getFace() + " !");
                   
                         players.get(0).setTurn(true);//set next player turn to true
                         players.get(1).setTurn(false);//set this player turn to false
                    // Must do as part of each turn because topCard can stay the same through a round
                         if (topCard.value >= 10)
                         {
                             
                         
                             players.get(0).setTurn(false);// Skipping turn
                         
                             switch (topCard.value)
                             {
                                 case 12: // Draw 2
                                 System.out.println("Drawing 2 cards for you...");
                                 draw(2,players.get(0));
                                 break;

                                 case 13: case 14: // Wild cards                         
                                 do // Picking a random color that's not none
                                 {
                                     currentColor = new Card().color;
                                 } while (currentColor == "none");

                                 System.out.println("New color is " + currentColor);
                                 if (topCard.value == 14) // Wild draw 4
                                 {
                                     System.out.println("Drawing 4 cards for you...");
                                     draw(4,players.get(0));
                                 }
                                 break;
                             }
                         }
                   }
                    
                   
                   // If decks are empty
                    if (players.get(0).getHand().cardList.size() == 0)
                        win = 1;
                    else if (players.get(1).getHand().cardList.size()  == 0)
                        win = 2;
            }
                   this.setCurrent(topCard);
            System.out.println("---------------------------------------"
				+ "-----------------------------------------");
                   
                    showCard();
            }
                  /*************Results**************/
            if (win == 1)
                System.out.println("Player 1 win :)");
            else 
                System.out.println("Player 2 win :(");

        

        System.out.println("Bye bye"); 
           
    
    }

     public static void main(String[] args)
    {
       

           System.out.println("---------------------------------------"
				+ "-----------------------------------------");
		System.out.println("\t\t\t\tUNO CARD GAME");
		System.out.println("---------------------------------------"
				+ "-----------------------------------------");
                UNO game = new UNO();
                
                game.initialize();    
        
                game.distributeCards();
         
                game.showStats();
       
                game.showCard();
                
                game.play();
      
         
    }

    /**
     * @return the top current card
     */
    public Card getCurrent() {
        return current;
    }

    /**
     * @param current the top current card to set
     */
    public void setCurrent(Card current) {
        this.current = current;
    }

                } 
    
    

