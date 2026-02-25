/*\
\' * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author 
 */
public class Deck {
    /**
     * Constructor method
     * 
     * It created the deck 
     */
	public List<Integer> numbers = new ArrayList<>();
	private List<Card> numbers1 = new ArrayList<>();
    public Deck(){
    	
    	
    	
    	//1,2,3,4,5,7,8,10,11,12
    for(int i=0;i<4;i++) {
    	CNumberOneCard 		karta1 = new CNumberOneCard("Karta1");
    	CNumberTwoCard 		karta2 = new CNumberTwoCard("Karta2");
    	CSimpleNumberCard 	karta3 = new CSimpleNumberCard("Karta3",3);
    	CNumberFourCard 	karta4 = new CNumberFourCard("Karta4");
    	CSimpleNumberCard 	karta5 = new CSimpleNumberCard("karta5",5);
    	CNumberSevenCard 	karta7 = new CNumberSevenCard("karta7");
    	CSimpleNumberCard 	karta8 =  new CSimpleNumberCard("karta8",8);
    	CNumberTenCard 		karta10 = new CNumberTenCard("karta10");
    	CNumberElevenCard 	karta11 = new CNumberElevenCard("karta11");
    	CSimpleNumberCard 	karta12 = new CSimpleNumberCard("karta12",12);
    	
    	
    	CSorryCard 			kartasorry = new CSorryCard("kartaSorry");
    	
    	
    	
    	
    	numbers1.add(karta1);
    	numbers1.add(karta2);
    	numbers1.add(karta3);
    	numbers1.add(karta4);
    	numbers1.add(karta5);
    	numbers1.add(karta7);
    	numbers1.add(karta8);
    	numbers1.add(karta10);
    	numbers1.add(karta11);
    	numbers1.add(karta12);
    	numbers1.add(kartasorry);
   
    }
    	
    	Collections.shuffle(numbers1);
    	
    for(int i=0;i<4;i++) {
    	numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(7);
        numbers.add(8);
        numbers.add(10);
        numbers.add(11);
        numbers.add(12);
        numbers.add(13); //auti einai i Sorry card
    }
        
        
    }
    /**
     * Transformer method
     * 
     * It initializes the card in the stack 
     * 
     * 
     */
    public void printkartes() {
    	System.out.println(numbers);
    }
    
    
    public Card getCard(int i) {
    	//pop
    	
    
        return numbers1.get(i);
    }
    
    public int getCard(int i, List<Integer>numbers) {
    	//pop
    	
        return numbers.get(i);
    }
    
    
    /**
     * Transformer method
     * 
     * This method shuffles the card in the stack so the game can be played
     * 
     * Precondition: a stack of cards is created
     * Postcondition: all cards are shuffled
     * @param cards 
     */
    public void shuffle() {
         
    	 Collections.shuffle(numbers1);
         Collections.shuffle(numbers);
        
       
         
    }
    /**
     * Observer method
     * 
     * This method checks if the player can press the button fold or not
     * @return 
     */
    public boolean Canfold(){
        return true;
    }
    
}
