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
public class CNumberCard extends Card {
    private int number;
    private int fora;
    /**
     * Transformer method
     * 
     * It sets the number of the card that is initialized
     * 
     * Precondition: the number given is > 0
     * Postcondition: the number of the current card is set to the number given
     * @param number 
     */
    public void setNumber(int number){
        this.number = number;
    }
    /**
     * Accessor method
     * 
     * It returns the number of the current card
     * 
     * @return the number of the current card
     */
    public int GetNumber(){
        return this.number;
    }
    /**
     * Transformer method
     * 
     * It sets how many times a card is played by a player
     * 
     * Precondition: the times that a card is played must always be > 0
     * Postcondition: it  increases how many times a card is played
     * @param fora 
     */
    public void setFora(int fora){
        this.fora += fora;
    }
    /**
     * Accessor method
     * 
     * It returns how many times a card is played
     * 
     * 
     * @return how many times a card is played
     */
    public int getFora(){
        return this.fora;
    }
    /**
     * Constructor method
     * 
     * It creates a number card and gives a specific description  for that card
     * 
     * Precondition: a description is given
     * Postcondition: a number card is created with its description 
     * @param description 
     */
    public CNumberCard(String description, int number){
        super(description);
        this.number = number;
    }
    /**
     * Constructor method
     * 
     * It creates a number card
     * 
     * Precondition: a card is created 
     * Postcondition: creates a number card
     */
    public CNumberCard(){
        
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
    @Override
    public void movePawn(Pawn pawn, Sorry con) {
    	int vim = this.GetNumber();
    	
    	Square my = pawn.getSquare();
    	
    	if(my==null||(pawn.getSquare().getThesix()==3&&pawn.getSquare().getThesiy()==15)||(pawn.getSquare().getThesix()==3&&pawn.getSquare().getThesiy()==16)) {//afetiria
    		if(this.number==1 || this.number==2) {
    			if(pawn.getColor() == Square.COLOR.red) {
    				pawn.setSquare(con.getSquares()[0][4]);
    				
    			}else {
    				pawn.setSquare(con.getSquares()[2][4]);
    			}
    		}else {
    			//if player can't move from the start choose fold kai kane throw kapoio exception!
    			this.setMove(false);
    		}
    	}else {
    		int x = my.getThesix();
    		int y = my.getThesiy();
    		if(this.number==-1) {
    			vim = 1;
    			for(int i=0;i<vim;i++) {
        			//kinisi ston [4][15] pinaka opoy to y einai to tetragwno poy briskete to pioni kai x i stili
        			if(y!=0) {
        				y--;
        			}else {
        		
        				
        					if(x!=0) {
        						x--;
        					}else {
        						x=3;
        					}
        				
        				
        					y=14;
        				
        		  }
        		}
        		
        		pawn.setSquare(con.getSquares()[x][y]);
    		
    		}else if(this.number==4) {

        		for(int i=0;i<vim;i++) {
        			//kinisi ston [4][15] pinaka opoy to y einai to tetragwno poy briskete to pioni kai x i stili
        			if(y!=0) {
        				y--;
        			}else {
        		
        				
        					if(x!=0) {
        						x--;
        					}else {
        						x=3;
        					}
        				
        				
        					y=14;
        				
        		  }
        		}
        		
        		pawn.setSquare(con.getSquares()[x][y]);
    		}else {
    		
    		for(int i=0;i<vim;i++) {
    			//kinisi ston [4][15] pinaka opoy to y einai to tetragwno poy briskete to pioni kai x i stili
    			y++;
    			if(y==15) {
    				x++;
    				if(x==4)
    					x=0;
    				y=0;
    			}
    		}
    		
    		pawn.setSquare(con.getSquares()[x][y]);
    	}
    	}
    	int x;
    	int y;
    	if(my!=null) {
    		my = pawn.getSquare();
        	x = my.getThesix();
        	y = my.getThesiy();
        	System.out.println("my new position is "+x+" "+y);
    	}else {
    		
    	}
    	


    	
    }
    
}
