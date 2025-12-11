/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uno;

import java.util.ArrayList;

/**
 *
 * @author 
 */
public class Hand {
    protected ArrayList <Card> cardList;
    
    
	public Hand(){
		this.cardList = new ArrayList<Card>();
	}
	
	/**
	 * Add a card in the hand of the player.
	 * @return if it was possible to add the card.
	 */
	
	public boolean addCard(Card card){
		return this.cardList.add(card);
	}

        /**
	 * Count the number of cards in the collection.
	 * @return the number of cards in the collection.
	 */
	public int getNumCards(){
		return this.cardList.size();
	}
        

	
	/**
	 * Show a card that is on the hand.
	 * @param index of the desired card.
	 * @return 
	 */
	public String showCard(int index){
		try{
			return this.cardList.get(index).getFace();
		} catch(IndexOutOfBoundsException e){
			return null;
		}
	}
        
    
}
