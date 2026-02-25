/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author panka
 */
public class CNumberTenCard extends CNumberCard{
    /**
     * Constructor method
     * 
     * It creates a number 10 card
     * 
     */
    public CNumberTenCard(){
        
    }
    /**
     * Constructor method
     * 
     * Precondition : A description is given
     * Postcondition: It initializes a number 10 card and gives a description to it
     * @param description 
     */
    public CNumberTenCard(String description){
        super(description,10);
    }
    /**
     * Transformer method
     * 
     * Precondition: A boolean variable is given
     * Postcondition: moves forward or backwards a pawn according to the player's choice
     * @param kinisi 
     */
    public void setKinisi(boolean kinisi){
        
    }
    /**
     * Observer method
     * 
     * Checks if a player moved or not
     * 
     * @return the move of a player
     */
    public boolean getKinisi(){
        return true;
    }
    
}
