/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author panka
 */
public class SSafetyZoneSquare extends Square{
    private Player player;
    private boolean occupy;
    /**
     * Transformer method
     * 
     * It sets the player that steps in the specific safety zone square
     * 
     * Precondition: The player can step into the safety zone square with his pawn 
     * Postcondition: the player is now in the safety zone 
     * @param player 
     */
    public void setPlayer(Player player){
        this.player = player;
        
    }
    /**
     * Accessor method
     * @return the player that is in the current safety zone square
     */
    public Player getPlayer(){
        return this.player;
    }
    /**
     * Constructor method
     * 
     * It creates a safety zone square
     */
    public SSafetyZoneSquare(){
        
    }
    /**
     * Constructor method
     * 
     * It creates a safety zone square and gives a color and a position to it
     * @param thesi
     * @param color 
     */
    public SSafetyZoneSquare(int x, int y){
        super(x,y);
    }
    /**
     * Transformer method
     * 
     * If a pawn steps into this square the square is declared as occupied
     * 
     * Precondition: A variable of type boolean and the pawn is allowed to step in this square
     * Postcondition: the safety zone square is now occupied
     * @param occupy 
     */
    public void setOccupy(boolean occupy){
        this.occupy = occupy;
    }
    
    
  
}
