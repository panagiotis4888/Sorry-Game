/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author panka
 */
public class CSimpleNumberCard extends CNumberCard{
    /**
     * Constructor method
     * 
     * It creates a simple number card
     * 
     */
    public CSimpleNumberCard(){
        
    }
    /**
     * Constructor method
     * 
     * It creates a simple number card and gives a description to it
     * @param description 
     */
    public CSimpleNumberCard(String description, int number){
        super(description, number);
    }
    
   
}
