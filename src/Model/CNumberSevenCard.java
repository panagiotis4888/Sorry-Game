/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author panka
 */
public class CNumberSevenCard extends CNumberCard{
    /** Constructor method
     * 
     * It creates a number seven card
     */
    public CNumberSevenCard(){
        
    }
    /**
     * Constructor method
     * 
     * It creates a number seven card and gives a description to it
     * @param description 
     */
    public CNumberSevenCard(String description){
        super(description,7);
    }
    /**
     * Observer method
     * 
     * Precondition: 2 pawns are given and two numbers that have a sum of 7
     * Postcondition: checks if the pawns can be played
     * @param pawn1
     * @param pawn2
     * @param number1
     * @param number2
     * @return true if the pawns can play or false if they cannot
     */
    public boolean CanPlay(Pawn pawn1, Pawn pawn2, int number1, int number2){
        
        return true;
    }
    
}
