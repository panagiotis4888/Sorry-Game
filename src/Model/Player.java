/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.awt.Color;

import Model.Square.COLOR;

/**
 *
 * @author panka
 */
public class Player {
    private COLOR color;
    private String name;
    private Pawn pawn1, pawn2;
    private boolean playnow;
    /**
     * Transformer method
     * 
     * It gives a color to the current player
     * 
     * Precondition: one variable of COLOR type
     * Postcondition: the player now has a color
     * @param color 
     */
    public void setColor(COLOR color){
        this.color = color;
    }
    
    public Player(COLOR color){
    	pawn1 = new  Pawn(color, null, true);
    	pawn2 = new  Pawn(color, null, true);
    	
    }
    /**
     * Accessor method
     * 
     * @return the color of the player
     */
    public COLOR getColor(){
        return this.color;
    }
    /**
     * Transformer method
     * 
     * Gives a name to the player
     * 
     * Precondition: one variable of type string
     * Postcondition: the player now has a name
     * 
     * @param name 
     */
    public void setName(String name){
        this.name = name;
    }
    /**
     * Accessor method
     * 
     * @return the name of the player
     */
    public String getName(){
        return this.name;
    }
    /**
     * Transformer method
     * 
     * It creates a pawn for the player 
     * 
     * Precondition: a variable of type pawn is created and given to the function
     * Postcondition: now the player has a pawn 
     * @param pawn 
     */
    public void setPawn1(Pawn pawn){
        this.pawn1 = pawn;
    }
    /**
     * 
     * Transformer method
     * 
     * It creates the second  pawn for the player 
     * 
     * Precondition: a variable of type pawn is created and given to the function
     * Postcondition: now the player has two pawns 
     * @param pawn 
     */
    public void setPawn2(Pawn pawn){
        this.pawn2 = pawn;
    }
    /**
     * Accessor method
     * @return the first pawn of the player
     */
    public Pawn getPawn1(){
        return this.pawn1;
    }
    /**
     * Accessor method
     * @return the second pawn of the player
     */
    public Pawn getPawn2(){
        return this.pawn2;
    }
    /**
     * Observer method
     * 
     * Checks if a player plays now or not
     */
    public boolean IsTurn(){
     
       return this.playnow;
    }
   
    /**
     * Transformer method
     * 
     * It changes the turn for a player
     * 
     * Precondition: a variable of type boolean
     * Postcondition: the player plays or the enemy plays
     * @param playnow 
     */
     public void setTurn(boolean playnow){
         this.playnow = playnow;
    }
    
}
