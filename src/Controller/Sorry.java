/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Controller;

import Model.CSorryCard;
import Model.Card;
import Model.Deck;
import Model.Pawn;
import Model.Player;
import Model.SEndSlideSquare;
import Model.SSimpleSquare;
import Model.SSlideSquare;
import Model.SStartSlideSquare;
import Model.SStartSquare;
import Model.Square;
import Model.Square.COLOR;

import javax.swing.text.View;


/**
 *
 * @author panka
 */
public class Sorry {
	
	
	private Square [][] Squares;
	Player YellowPlayer;
	Player RedPlayer;
	Deck deck;
	

    /**
     * @param deck
     * @param args the command line arguments
     */
	
	public Sorry() {
			deck = new Deck();
		 YellowPlayer =  new Player(COLOR.yellow);
		 RedPlayer = new Player(COLOR.red);
		
		Squares = new Square[4][17];
		
		for(int i=0;i<4;i++) {
		
			Squares[i][0] = new SSimpleSquare(i,0);
			Squares[i][1] = new SStartSlideSquare(i,1);
			Squares[i][2] = new SSlideSquare(i,2);
			Squares[i][3] = new SSlideSquare(i,3);
			Squares[i][4] = new SEndSlideSquare(i,4);
			Squares[i][5] = new SSimpleSquare(i,5);
			Squares[i][6] = new SSimpleSquare(i,6);
			Squares[i][7] = new SSimpleSquare(i,7);
			Squares[i][8] = new SSimpleSquare(i,8);
		
	
			Squares[i][9] = new SStartSlideSquare(i,9);
			Squares[i][10] = new SSlideSquare(i,10);
			Squares[i][11] = new SSlideSquare(i,11);
			Squares[i][12] = new SSlideSquare(i,12);
			Squares[i][13] = new SEndSlideSquare(i,13);
			Squares[i][14] = new SSimpleSquare(i,14);
			
		
		}
		Squares[3][15] = new SStartSquare(3,15);//yellow start
		Squares[3][16] = new SStartSquare(3,16);//red start
		
	
		
		
		
		
		
		
	}
	
	public Player getRedPlayer() {
		return this.RedPlayer;
	}
	
	public Player getYellowPlayer() {
		return this.YellowPlayer;
	}
	public Square[][] getSquares(){
		return this.Squares;
	}
    
   
    
    /**
     * Transformer method
     * 
     * This method initializes the cards of the game
     * 
     * Precondition: the cards are created from their constructors
     * Postcondition: the cards can now be used from the players
     * @param card 
     */
    public void initCards(Card card ){
        
    }
    /**
     * Transformer method
     * 
     * This method initializes the pawns in the deck
     * 
     * Precondition: the 2 pawns of each player are created
     * Postcondition: the pawns can now be used from the players
     * @param pawn1
     * @param pawn2 
     */
    public void initPawns(Pawn pawn1, Pawn pawn2){
    }

    /**
     * Transformer method
     * 
     * The player chooses a card from the stack
     * 
     * Precondition: the stack of the cards is created
     * Postcondition: the card in the top is removed from the stack
     * @return 
     */
    
    /**
     * Transformer method
     * 
     * Precondition: a card is chosen by the player
     * Postcondition:  according to what the card says the player moves his pawn
     * @param card
     * @param pawn 
     */
    public void movePawn(Card card,Pawn pawn){
        pawn.setActivity(true);
    }
    
    /**
     * Transformer method
     * 
     * Precondition: its the turn of the player that plays 
     * Postcondition: the player folds and the enemy plays now
     */
    public void ChooseFold(Player PlayerWhoPlayed, Player PlayerTurn){
    	PlayerWhoPlayed.setTurn(false);
		PlayerTurn.setTurn(true);
    }
    
    /**
     * Transformer method
     * 
     * Precondition: the player has both pawns in the home position
     * Postcondition: the player wins the game
     * @param player1
     * @param Player2 
     */
    public void chooseWinner(Player player1, Player Player2){
        
    }
    /**
     * Transformer method
     * 
     * This method starts the game from the beggining
     * 
     */
    private void StartGame(){
        
    }

	public Deck getDeck() {
		return this.deck;
	}
    
    
    
   
    
}
