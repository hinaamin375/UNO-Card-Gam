/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uno;

public class Deck {
    public final static int LENGTH = 108;
    
    /**
     * 
     * @return total number of cards left in deck
     */
    public void CardsInDeck(int playerCard){
       
    
    System.out.println("Cards left in Deck ["+ (LENGTH-playerCard*7)+"]");
    
    }
}
