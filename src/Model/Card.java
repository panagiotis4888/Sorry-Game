/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;



import Controller.Sorry;

/**
 *
 * @author panka
 */
public abstract class Card {
    private boolean played;
    private String description;
    private boolean ability_move = true;
    /**
     * Oberserver Method
     * 
     * @param ability_move
     * @return
     */
    public boolean canMove() {
    	return this.ability_move;
    }
    /**
     * Transformer Method
     * 
     */
    public void setMove(boolean move) {
    	this.ability_move = move;
    }
    /**
     * Transformer method
     * 
     * This method makes the card played unusable  for players or usable if the stack is created again
     * 
     * Precondition: one variable of type boolean
     * Postcondition: the card is usable or unusable
     * @param played 
     */
    public void setPlayed(boolean played){
        this.played = played;
    }
    /**
     * Observer method
     * 
     * This method checks the state of a card , if it is played or not
     * @return 
     */
    public boolean getPlayed(){
        return this.played;
    }
    /**
     * Transformer method
     * 
     * This method gives description to a card
     * @param description 
     */
    public void setDescription(String description){
        this.description =  description;
    }
    /**
     * Accessor method
     * 
     * This method gets the description of a card
     * @return 
     */
    public String getDescription(){
        return this.description;
    }
    /**
     * Constructor method
     * 
     * The constructor creates a card
     */
    public Card(){
    	this.description = null;
        this.played = false;
    }
    /**
     * Constructor method
     * 
     * This method creates a card and gives a description to it
     * @param description 
     */
    public Card(String description){
        this.description = description;
        this.played = false;
    }
   

    /**
     * Transformer method
     * 
     * This method gives a value(number) to the card
     * 
     * @param i 
     */
    void setValue(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    /**
     * Transformer method
     * 
     * This method gives the right image to the card created 
     * @param string 
     */
    void setImage(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
	
    /**
     * Transformer method
     * 
     * It moves a pawn from one place to another according to the card chosen or if the enemy player takes
     * the current square
     * 
     * 
     * Invariants: the existence of the pawn
     * Precondition: the pawn given can move from its place and the deck is initialized
     * Postcondition: the pawn moves from its current square to another square
     * @param pawn
     * @param tamplo 
     */
	public abstract void movePawn(Pawn pawn, Sorry con);
}

