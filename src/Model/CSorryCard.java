/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;



import Controller.Sorry;
import Model.Square.COLOR;

/**
 *
 * @author panka
 */
public class CSorryCard extends Card{
    private Pawn pawn;
    private Player enemy;
    /**
     * Transformer method
     * 
     * 
     * It sets the pawn created for the sorry card
     * @param pawn 
     */
    public void setPawn(Pawn pawn){
        this.pawn = pawn;
    }
    /**
     * Accessor method
     * 
     * It gets the pawn that the player chose to move
     * @return 
     */
    public Pawn getPawn(){
        return this.pawn;
    }
    /**
     * Constructor method
     * 
     * It creates a Sorry card
     */
    public CSorryCard(){
        
    }
    /**
     * Constructor method
     * 
     * It creates a Sorry card and gives  a description to it
     * @param description 
     */
    public CSorryCard(String description){
        super(description);
    }
    /**
     * Transformer method
     * 
     * It moves a pawn from a current position in the board
     * 
     * Precondition: the pawn can be moved
     * Postcondition: the pawns position is changed
     * @param pawn
     * @param tamplo 
     */
    @Override
    public void movePawn(Pawn pawn, Sorry con) {
    	int vim = 1;
    	
    		
    	Square my = pawn.getSquare();
    	
    	
    	if(my==null) {//afetiria
    		if(this.getDescription()== "kartaSorry") {
    			/*
    				pawn.setSquare(Trade());
        			if(this.getPawn().getColor()==COLOR.red) {
        				this.getPawn().setSquare(con.getSquares()[3][16]);
        			}else {
        				this.getPawn().setSquare(con.getSquares()[3][15]);
        			}
    			}else {
    				this.setMove(false);
    			}
    			
    			
    			 */
    			this.setMove(false);
    			
    		
    	}else {
    		int x = my.getThesix();
    		int y = my.getThesiy();
    		
    		for(int i=0;i<vim;i++) {
    			//kinisi ston [4][15] pinaka opoy kathe grammi einai i antistoixi stili tou board 16x16
    			y++;
    			if(y==15) {//an ftasei sto telos tis stilis pigene stin epomeni
    				x++;
    				if(x==4)//pigenei stin arxi!
    					x=0;
    				y=0;
    			}
    		}
    		
    		pawn.setSquare(con.getSquares()[x][y]);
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
    /**
     * 
     * It trades the position of player's pawn with the enemy player's pawn
     * 
     * Precondition: enemy player's pawn is not in the start position or in the Home position and the player's pawn is in the start
     * position
     * Postcondition: The enemy's and player's pawns are traded
     * 
     * @param enemy 
     */
    
    /**
     * 
     * @param enemy
     */
    public void setEnemy(Player enemy) {
    	this.enemy = enemy;
    }
    public Player getEnemy() {
    	return this.enemy;
    }
    

   
    public Square Trade(){
    	
       return getPawn().getSquare();
        
    }
    
}
