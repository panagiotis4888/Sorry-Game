/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author panka
 */
public class CNumberElevenCard extends CNumberCard {
    private Pawn pawn;
    /**
     * Transformer method
     * 
     * Precondition: player has atleast 2 pawns
     * Postcondition: it sets a pawn for the player
     * @param pawn 
     */
    public void setPawn(Pawn pawn){
        this.pawn = pawn;
    }
    /**
     * Accessor method
     * 
     * Precondition: the player has pawns
     * Postcondition: returns the pawn that was used last time
     * 
     * @return the pawn that the player used last time
     */
    public Pawn getPawn(){
        return this.pawn;
    }
    /**
     * Constructor method
     * 
     * It creates a number eleven card
     */
    public CNumberElevenCard(){
        
    }
    /**
     * Constructor method
     * 
     * It creates a number eleven card and gives it a description
     * 
     * Precondition: the description is a string
     * Postcondition: a description is given to the card
     *
     * @param description 
     */
    public CNumberElevenCard(String description){
        super(description,11);
    }
    /**
     * 
     *It  trades the enemy player's position of the pawn with the player's pawn
     * 
     * Precondition: the enemy player's pawn is not in the start or home position
     * Postcondition: the player's pawn occupies the position of the enemy pawn
     * @param enemy 
     */
    public void TradePawns(Pawn enemy){
        
    }
}
