/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uno;

/**
 *
 * @author hinaa
 */
public class Player {
    
	private Hand p_hand;
	private String p_name;
        private boolean turn;// tells the player turn
	
	
	
	public Player(String name) {
		
		this.p_hand = new Hand();
		this.p_name = name;
	}
	
	
	

	
	/**
	 * Get the name of the player.
	 * @return the player's name.
	 */
	public String getName(){
		return this.p_name;
	}
        /**
	 * Get the name of the player.
	 * @return the player's name.
	 */
	public Hand getHand(){
		return this.p_hand;
	}

	
	/**
	 * @return the number of cards present in hand
	 */
	public int numCards(){
		return p_hand.getNumCards();
	}

    /**
     * @return the turn
     */
    public boolean isTurn() {
        return turn;
    }

    /**
     * @param trun the turn to set
     */
    public void setTurn(boolean turn) {
        this.turn = turn;
    }
	


}
