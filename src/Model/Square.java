/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author panka
 */
public abstract class Square {
    private int x;
    private int y;
    public enum COLOR{
        yellow,red,green, blue,white
    }
    COLOR color;
    
    private Pawn pawn;
    private Player player;
    private boolean occupy = false;
  
    
    /**
     * Transformer method
     * 
     * A pawn steps in the current square 
     * 
     * Precondition: the pawn is allowed to step in the square
     * Postcondition: the pawn now steps in the square
     * @param pawn 
     */
    public void setPawn(Pawn pawn){
       this.pawn = pawn;
    }
    /**
     * Accessor method
     * 
     * 
     * @return the pawn that is located in our square
     */
    public Pawn getPawn(){
        return this.pawn;
    }
    
    /**
     * Transformer method
     * 
     * It sets a position in the board for the square
     * 
     * Precondition: the square can be in the specific position 
     * Postcondition: the square is now located in the position given 
     * @param thesi 
     */
    public void setThesix(int x){
        this.x = x;
    }
    
    public void setThesiy(int y) {
    	this.y = y;
    }
    /**
     * Accessor method
     * 
     * @return the position of the pawn 
     */
    public int getThesix(){
        return this.x;
    }
    
    public int getThesiy() {
    	return this.y;
    }
    /**
     * Transformer method
     * 
     * Gives a color to the square
     * 
     * Precondition: A variable of COLOR type
     * Postcondition: the square now has a color
     * 
     * @param color 
     */
    public void setColor(COLOR color){
        this.color = color;
    }
    /**
     * Accessor method
     * 
     * @return the color of the square
     */
    public COLOR getColor(){
        return this.color;
    }
    /**
     * Constructor method
     * 
     * It creates a default square
     */
    public Square(){
        this.color = COLOR.white;
    }
    /**
     * Constructor method
     * 
     * It creates a square 
     * 
     * Precondition: the right position in the board is given 
     * Postcondition: the square is created in the right position of the board
     * 
     * @param thesi
     * 
     */
    public Square(int x, int y){
        this.x = x;
        this.y = y;
    }
    public void setOccupied(boolean occupy) {
    	this.occupy = occupy;
    }
    /**
     * Observer method
     * 
     * it checks if a square is occupied by a pawn or not
     * 
     * @return 
     */
    public boolean IsOccupied(){
        return this.occupy;
    }
    
}
