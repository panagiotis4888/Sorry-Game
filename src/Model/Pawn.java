    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import Model.Square.COLOR;

/**
 *
 * @author panka
 */
public class Pawn {
   private COLOR color;
   private Square square;
   private boolean activity;
   /**
    * Constructor method
    * 
    * It creates a pawn
    */
   public Pawn(){
       
   }
   /**
    * Constructor method
    * 
    * It created a pawn and gives a color to it, sets an activity and a current square
    * @param color
    * @param square
    * @param activity 
    */
   public Pawn(COLOR color, Square square, boolean activity){
       this.color = color;
    
   }
   /**
    * Transformer method
    * 
    * It gives a color to the pawn 
    * 
    * Precondition: a variable of COLOR type
    * Postcondition: now the pawn is colored
    * 
    * @param color 
    */
   public void setColor(COLOR color){
       this.color = color;
   }
   /**
    * Accessor  method
    * 
    * It returns the current color of the pawn
    * @return 
    */
   public COLOR getColor(){
       return this.color;
   }
   /**
    * Transformer method
    * 
    * This method sets the square for the pawn to step into it
    * 
    * Precondition: one variable of type square and the square is not occupied by another pawn
    * Postcondition: the square is now occupied
    * @param square 
    */
   public void setSquare(Square square){
       this.square = square;
   }
   /**
    * Accessor method
    * 
    * This method returns the current square that the pawn steps into it
    * @return 
    */
   public Square getSquare(){
       return this.square;
   }
   /**
    * Transformer method
    * 
    * It sets the activity of a  pawn if it can be played or not
    * 
    * Precondition: one vatriable of type boolean is given
    * Postcondition: the pawn can be played or cannot be played
    * @param activity 
    */
   public void setActivity(boolean activity){
       this.activity = activity;
   }
   /**
    * Observer method
    * 
    * It checks if a pawn can be used or not 
    * @return 
    */
    public boolean getActivity(){
       return this.activity;
   }
}
