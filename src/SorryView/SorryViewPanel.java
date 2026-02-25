package SorryView;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import Controller.Sorry;
import Model.CNumberCard;
import Model.CNumberTenCard;
import Model.CNumberTwoCard;
import Model.CSimpleNumberCard;
import Model.CSorryCard;
import Model.Card;
import Model.Deck;
import Model.Pawn;
import Model.Player;
import Model.SStartSquare;
import Model.Square;
import Model.Square.COLOR;

import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import java.awt.TextArea;

import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Random;
import java.awt.event.ActionEvent;
import javax.swing.JLayeredPane;
import javax.swing.JOptionPane;
import javax.swing.JToolBar;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.JTextArea;

public class SorryViewPanel extends JFrame{

	private static final long serialVersionUID = 1L;
	private javax.swing.JLayeredPane JLayeredPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SorryViewPanel frame = new SorryViewPanel();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	public int times_pressed = 1;
	public boolean plays = true;
	public boolean CardPressed = false;
	public boolean flag_yellowpawn1 = false;
	public boolean flag_yellowpawn2 = false;
	public boolean flag_redpawn1 = false;
	public boolean flag_redpawn2 = false;
	
	
	public JLabel Squares[][];
	public Sorry controller;
	Player YellowPlayer = new Player(COLOR.yellow);
	Player RedPlayer = new Player(COLOR.red);
	Deck kartes;
	Card SelectedCard=null;
	
	JTextArea textArea = new JTextArea();
	JButton YellowPawn1;
	JButton YellowPawn2;
	JButton RedPawn1;
	JButton RedPawn2;
	Pawn PYellow1 = new Pawn();
	Pawn PYellow2 = new Pawn();
	Pawn PRed1 = new Pawn();
	Pawn PRed2 = new Pawn();
	
	
	
	
	public void pawnPressed(Pawn p, boolean exit) {
		
		boolean iseight = false;
		boolean istwelve = false;
		if(SelectedCard instanceof CSimpleNumberCard) {
			if(((CSimpleNumberCard)SelectedCard).GetNumber()==8) {
				iseight=true;
			}
		}
		if(SelectedCard instanceof CSimpleNumberCard) {
			if(((CSimpleNumberCard)SelectedCard).GetNumber()==12){
				istwelve = true;
			}
		}
		
		
		if(plays==true &&  (CardPressed==true || iseight || istwelve)) {
			if((YellowPlayer.IsTurn()==true && p.getColor()==COLOR.yellow) ||
					(RedPlayer.IsTurn()==true && p.getColor()==COLOR.red)) {
				/*
				 * 
				 * MERIKI YLOPOIHSH TIS SORRY
				int choice1=0;
				if(SelectedCard instanceof CSorryCard) {
					if(p.getSquare() != null) {
					Object[] options = {"choose the 1st pawn", "choose the 2nd pawn"};
					choice1 = JOptionPane.showOptionDialog(
			                null,
			                "You drew a Sorry card. Choose your move:",
			                "Sorry Card",
			                JOptionPane.YES_NO_OPTION,
			                JOptionPane.QUESTION_MESSAGE,
			                null,
			                options,
			                options[0]);
			        
			        if (choice1 == JOptionPane.YES_OPTION) {
			            if(p.getColor()==COLOR.red) {
			            	if(PYellow1.getSquare()!=null) {
			            		((CSorryCard)SelectedCard).setPawn(PYellow1);
			            	}
			            }
			            if(p.getColor()==COLOR.yellow) {
			            	if(PRed1.getSquare()!=null) {
			            		((CSorryCard)SelectedCard).setPawn(PRed1);
			            	}
			            }
			            
			        } else {
			        	 if(p.getColor()==COLOR.red) {
				            	if(PYellow2.getSquare()!=null) {
				            		((CSorryCard)SelectedCard).setPawn(PYellow2);
				            	}
				         }
			        	 if(p.getColor()==COLOR.yellow) {
				            	if(PRed2.getSquare()!=null) {
				            		((CSorryCard)SelectedCard).setPawn(PRed2);
				            		
				            	}
				         }
		 	        	 
			        }
					}
				}
				*/
				
				if(SelectedCard instanceof CNumberTenCard) {
					 Object[] options = {"Move 10 steps forward", "Move 1 step backward"};
				        int choice = JOptionPane.showOptionDialog(
				                null,
				                "You drew a Number 10 card. Choose your move:",
				                "Number 10 Card",
				                JOptionPane.YES_NO_OPTION,
				                JOptionPane.QUESTION_MESSAGE,
				                null,
				                options,
				                options[0]);
				        
				        if (choice == JOptionPane.YES_OPTION) {
				            
				        } else {
				        	 ((CNumberCard)SelectedCard).setNumber(-1);
				        }
				}
				//allazei to pawn
				SelectedCard.movePawn(p, controller);
				/*
				 * 
				 * MERIKI YLOPOIHSH TIS SORRY CARD
				if(SelectedCard instanceof CSorryCard) {
				if(((CSorryCard)SelectedCard).getPawn().getSquare()!=null) {
				JLabel l1 = Squares[((CSorryCard)SelectedCard).getPawn().getSquare().getThesix()][((CSorryCard)SelectedCard).getPawn().getSquare().getThesiy()];
				if(((CSorryCard)SelectedCard).getPawn().getColor()==COLOR.red) {
					if(choice1 == JOptionPane.YES_OPTION) {
						RedPawn1.setBounds(l1.getBounds().x, l1.getBounds().y, 17, 17);
					}else {
						RedPawn2.setBounds(l1.getBounds().x, l1.getBounds().y, 17, 17);
					}
				}
				if(((CSorryCard)SelectedCard).getPawn().getColor()==COLOR.yellow) {
					if(choice1 == JOptionPane.YES_OPTION) {
						YellowPawn1.setBounds(l1.getBounds().x, l1.getBounds().y, 17, 17);
					}else {
						YellowPawn2.setBounds(l1.getBounds().x, l1.getBounds().y, 17, 17);
					}
				}
				}
				}
				*/
				if(p.getSquare() != null) {
				
				//topotheteite sto label
				JLabel l = Squares[p.getSquare().getThesix()][p.getSquare().getThesiy()];
				

					if(p == controller.getRedPlayer().getPawn1()) {
						RedPawn1.setBounds(l.getBounds().x, l.getBounds().y, 17, 17);
					}
					if(p == controller.getRedPlayer().getPawn2()) {
						RedPawn2.setBounds(l.getBounds().x, l.getBounds().y, 17, 17);
					}
					if(p == controller.getYellowPlayer().getPawn1()) {
						YellowPawn1.setBounds(l.getBounds().x, l.getBounds().y, 17, 17);
					}
					if(p == controller.getYellowPlayer().getPawn2()) {
						YellowPawn2.setBounds(l.getBounds().x, l.getBounds().y, 17, 17);
					}
					
					
					if(exit)return;
					CardPressed=false;
					
					if(!(SelectedCard instanceof CNumberTwoCard)) {
						
						
						if(YellowPlayer.IsTurn()==true) {
							//allagi seiras paixtwn
							YellowPlayer.setTurn(false);
							RedPlayer.setTurn(true);
							System.out.println("Twra paizei o kokkinos");
						}else {
							
							YellowPlayer.setTurn(true);
							RedPlayer.setTurn(false);
							System.out.println("Twra paizei o kitrinos");
						}
						
						
					}
				
					
				}
				
				
				
			}
		}
	}
	
	
	/**
	 * Create the frame.
	 */
	public SorryViewPanel() {
		
		Squares = new JLabel[4][17];
		controller = new Sorry();
		
		
		 YellowPlayer = controller.getYellowPlayer();
		 RedPlayer = controller.getRedPlayer();
		 
		  kartes =  controller.getDeck();
		
		setTitle("Sorry!");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 811, 552);
		
		
		
		JLayeredPane = new JLayeredPane();
		JLayeredPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(JLayeredPane);
		JLayeredPane.setLayout(null);
		
		
		
		
		Border border1 = BorderFactory.createLineBorder(Color.black, 2);
		Border border2 = BorderFactory.createLineBorder(Color.red,3);
		Border border3 = BorderFactory.createLineBorder(Color.yellow,3);
		
		JPanel panel = new JPanel();
		panel.setBounds(396, 27, 399, 486);
		panel.setLayout(null);
		
		JButton CardsButton = new JButton("");
		CardsButton.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/cards/backCard1.png")));
		CardsButton.setSelectedIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/cards/backCard1.png")));
		CardsButton.setBounds(131, 59, 49, 75);
		panel.add(CardsButton);
		
		
		kartes.shuffle();
	
		JLabel Kartes = new JLabel();
		Kartes.setBounds(193,59,49,75);
		panel.add(Kartes);
		
		textArea.setBounds(131, 249, 129, 94);
		textArea.append("Info Box\n");
		panel.add(textArea);
		
		
				
		CardsButton.addActionListener(new ActionListener() {
			int i =0;
			@Override
			public void actionPerformed(ActionEvent e) {
				if(i<kartes.numbers.size()) {
					
		
				if(CardPressed==false) {
					Card c = controller.getDeck().getCard(i);
					
					
					
					
					SelectedCard = c;
					
					if(c instanceof CSorryCard) {
						Kartes.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/cards/cardSorry.png")));
					}else {
						Kartes.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/cards/card"+((CNumberCard)c).GetNumber()+".png")));
					}
					
					times_pressed++;
					
					CardPressed = true;
					
					if(c instanceof CSimpleNumberCard) {
						CSimpleNumberCard cd = (CSimpleNumberCard)c;
						if(cd.GetNumber()==3 || cd.GetNumber() ==5) {
							
							if(YellowPlayer.IsTurn()==true){
								pawnPressed(YellowPlayer.getPawn1(),true);
								pawnPressed(YellowPlayer.getPawn2(),false);
							}else {
								pawnPressed(RedPlayer.getPawn1(),true);
								pawnPressed(RedPlayer.getPawn2(),false);
							}
							
						}
						//an erthei to 8 exei to dikaiwma na paiksei alli karta
						if(cd.GetNumber()==8){
							CardPressed = false;
						}
						//to idio kai gia tin 12
						if(cd.GetNumber()==12) {
							CardPressed = false;
						}
						
					
						
					}
					
					if( c instanceof CSorryCard) {
						CSorryCard cd1 = (CSorryCard)c;
						if(YellowPlayer.IsTurn()==false) {
							cd1.setEnemy(RedPlayer);
						}else {
							cd1.setEnemy(YellowPlayer);
						}
						
					}
					System.out.println("Cards Left: "+(kartes.numbers.size()-i)+"\n");
					textArea.append("Cards Left: \n");
					textArea.append(""+(kartes.numbers.size()-i));
					i++;
					
					
				}

			  
			}else {
				kartes.shuffle();
				i=0;
			}
		}
			
			
			
				
			
		});
		
		
		
		
		
		Random noumero = new Random();
		int turn;
		
		turn  = noumero.nextInt(2)+1;
		System.out.println(turn);
		textArea.append("Turn: Player "+turn);
		//mono stin arxi tha ginete auto!
		if(turn==1) {
			textArea.append(" (Yellow)\n");
			YellowPlayer.setTurn(true);
			RedPlayer.setTurn(false);
		}else {
			textArea.append(" (Red)\n");
			YellowPlayer.setTurn(false);
			RedPlayer.setTurn(true);
		}
		
		 YellowPawn1 = new JButton("");
		YellowPawn1.setBounds(263, 353, 17, 17);
		JLayeredPane.add(YellowPawn1);
		YellowPawn1.setOpaque(true);
		YellowPawn1.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/pawns/yellowPawn1_1.png")));
		YellowPawn1.addActionListener(new ActionListener() {
			int i = 0;
			@Override
			public void actionPerformed(ActionEvent e) {
			
				PYellow1.setActivity(true);
				pawnPressed(controller.getYellowPlayer().getPawn1(),false);
				if(YellowPawn1.getBounds().intersects(RedPawn1.getBounds())) {
					PRed1.setSquare(controller.getSquares()[3][16]);
					JLabel l = Squares[PRed1.getSquare().getThesix()][PRed1.getSquare().getThesiy()];
					RedPawn1.setBounds(l.getBounds().x, l.getBounds().y, 17, 17);
					
				}
				if(YellowPawn1.getBounds().intersects(RedPawn2.getBounds())) {
					PRed2.setSquare(controller.getSquares()[3][16]);
					JLabel l = Squares[PRed2.getSquare().getThesix()][PRed2.getSquare().getThesiy()];
					RedPawn2.setBounds(l.getBounds().x+15, l.getBounds().y, 17, 17);
					
				}
			
				
			}
			
		});
		
		 YellowPawn2 = new JButton("");
		YellowPawn2.setBounds(283, 353, 17, 17);
		JLayeredPane.add(YellowPawn2);
		YellowPawn2.setOpaque(true);
		YellowPawn2.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/pawns/yellowPawn2_1.png")));
		YellowPawn2.addActionListener(new ActionListener() {
			int i = 0;
			@Override
			public void actionPerformed(ActionEvent e) {
			
				PYellow2.setActivity(true);
				pawnPressed(controller.getYellowPlayer().getPawn2(),false);
				if(YellowPawn2.getBounds().intersects(RedPawn1.getBounds())) {
					PRed1.setSquare(controller.getSquares()[3][16]);
					JLabel l = Squares[PRed1.getSquare().getThesix()][PRed1.getSquare().getThesiy()];
					RedPawn1.setBounds(l.getBounds().x, l.getBounds().y, 17, 17);
					
				}
				if(YellowPawn2.getBounds().intersects(RedPawn2.getBounds())) {
					PRed2.setSquare(controller.getSquares()[3][16]);
					JLabel l = Squares[PRed2.getSquare().getThesix()][PRed2.getSquare().getThesiy()];
					RedPawn2.setBounds(l.getBounds().x+15, l.getBounds().y, 17, 17);
					
				}
					
					
			}
			
		});
		
		 RedPawn1 = new JButton("");
		RedPawn1.setBounds(89, 59, 17, 17);
		JLayeredPane.add(RedPawn1);
		RedPawn1.setOpaque(true);
		RedPawn1.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/pawns/redPawn1_1.png")));
		RedPawn1.addActionListener(new ActionListener() {
			int i = 0;
			@Override
			public void actionPerformed(ActionEvent e) {
			 
				PRed1.setActivity(true);
				pawnPressed(controller.getRedPlayer().getPawn1(),false);
				if(RedPawn1.getBounds().intersects(YellowPawn1.getBounds())) {
					PYellow1.setSquare(controller.getSquares()[3][15]);
					JLabel l = Squares[PYellow1.getSquare().getThesix()][PYellow1.getSquare().getThesiy()];
					YellowPawn1.setBounds(l.getBounds().x, l.getBounds().y, 17, 17);
					
				}
				if(RedPawn1.getBounds().intersects(YellowPawn2.getBounds())) {
					PYellow2.setSquare(controller.getSquares()[3][15]);
					JLabel l = Squares[PYellow2.getSquare().getThesix()][PYellow2.getSquare().getThesiy()];
					YellowPawn2.setBounds(l.getBounds().x+15, l.getBounds().y, 17, 17);
					
				}
				
				
			}
			
		});
		
		 RedPawn2 = new JButton("");
		RedPawn2.setBounds(108, 59, 17, 17);
		JLayeredPane.add(RedPawn2);
		RedPawn2.setOpaque(true);
		RedPawn2.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/pawns/redPawn2_1.png")));
		RedPawn2.addActionListener(new ActionListener() {
			int i = 0;
			@Override
			public void actionPerformed(ActionEvent e) {
			 
				
				PRed2.setActivity(true);
				pawnPressed(controller.getRedPlayer().getPawn2(),false);
				
				if(RedPawn2.getBounds().intersects(YellowPawn1.getBounds())) {
					PYellow1.setSquare(controller.getSquares()[3][15]);
					JLabel l = Squares[PYellow1.getSquare().getThesix()][PYellow1.getSquare().getThesiy()];
					YellowPawn1.setBounds(l.getBounds().x, l.getBounds().y, 17, 17);
					
				}
				if(RedPawn2.getBounds().intersects(YellowPawn2.getBounds())) {
					PYellow2.setSquare(controller.getSquares()[3][15]);
					JLabel l = Squares[PYellow2.getSquare().getThesix()][PYellow2.getSquare().getThesiy()];
					YellowPawn2.setBounds(l.getBounds().x+15, l.getBounds().y, 17, 17);
					
				}
				
				
			}
			
		});
		
		//Fold event
		JButton FoldButton = new JButton("Fold Button");
		FoldButton.setBounds(131, 205, 129, 33);
		FoldButton.setBackground(Color.RED);
		panel.add(FoldButton);
		FoldButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(SelectedCard!=null) {
					
				
				if(SelectedCard.canMove()==false) {
					//allakse tin seira kai kane to plays=true; kai to gegonos oti exei patisei karta false
					//plays=true;
					CardPressed = false;
					//controller.ChooseFold(YellowPlayer, RedPlayer);
					if(YellowPlayer.IsTurn()==true) {
						//allagi seiras paixtwn
						System.out.println("patithike to fold ap ton kitrino");
						
						
						YellowPlayer.setTurn(false);
						RedPlayer.setTurn(true);
					}else {
						System.out.println("patithike to fold ap ton kokkino");
						
						YellowPlayer.setTurn(true);
						RedPlayer.setTurn(false);
					}
					
					
					
				}
				
			
			}
		}
			
		});
		
		JLabel Squarelabel = new JLabel(" ");
		Squarelabel.setBounds(0, 27, 26, 23);
		Squarelabel.setBorder(border1);
		JLayeredPane.add(Squarelabel);
		
		JLabel SquareLabel2 = new JLabel(" ");
		SquareLabel2.setBounds(0, 51, 26, 23);
		SquareLabel2.setBorder(border1);
		JLayeredPane.add(SquareLabel2);
		
		JLabel SquareLabel3 = new JLabel(" ");
		SquareLabel3.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/greenSlideEnd.png")));
		SquareLabel3.setBounds(0, 74, 26, 23);
		SquareLabel3.setBorder(border1);
		JLayeredPane.add(SquareLabel3);
		
		JLabel SquareLabel4 = new JLabel("");
		SquareLabel4.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/greenSlideMedium.png")));
		SquareLabel4.setBounds(0, 97, 26, 23);
		SquareLabel4.setBorder(border1);
		JLayeredPane.add(SquareLabel4);
		
		JLabel SquareLabel5 = new JLabel("");
		SquareLabel5.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/greenSlideMedium.png")));
		SquareLabel5.setBounds(0, 119, 26, 23);
		SquareLabel5.setBorder(border1);
		JLayeredPane.add(SquareLabel5);
		
		JLabel SquareLabel6 = new JLabel("");
		SquareLabel6.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/greenSlideMedium.png")));
		SquareLabel6.setBounds(0, 140, 26, 23);
		SquareLabel6.setBorder(border1);
		JLayeredPane.add(SquareLabel6);
		
		JLabel SquareLabel7 = new JLabel("");
		SquareLabel7.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/greenSlideStart.png")));
		SquareLabel7.setBounds(0, 163, 26, 23);
		SquareLabel7.setBorder(border1);
		JLayeredPane.add(SquareLabel7);
		
		JLabel SquareLabel8 = new JLabel("");
		SquareLabel8.setBounds(0, 188, 26, 23);
		SquareLabel8.setBorder(border1);
		JLayeredPane.add(SquareLabel8);
		
		JLabel SquareLabel9 = new JLabel("");
		SquareLabel9.setBounds(0, 210, 26, 23);
		SquareLabel9.setBorder(border1);
		JLayeredPane.add(SquareLabel9);
		
		JLabel SquareLabel10 = new JLabel("");
		SquareLabel10.setBounds(0, 233, 26, 23);
		SquareLabel10.setBorder(border1);
		JLayeredPane.add(SquareLabel10);
		
		JLabel SquareLabel11 = new JLabel("");
		SquareLabel11.setBounds(0, 255, 26, 23);
		SquareLabel11.setBorder(border1);
		JLayeredPane.add(SquareLabel11);
		
		JLabel SquareLabel12 = new JLabel("");
		SquareLabel12.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/greenSlideEnd.png")));
		SquareLabel12.setBounds(0, 274, 26, 23);
		SquareLabel12.setBorder(border1);
		JLayeredPane.add(SquareLabel12);
		
		JLabel SquareLabel13 = new JLabel("");
		SquareLabel13.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/greenSlideMedium.png")));
		SquareLabel13.setBounds(0, 297, 26, 23);
		SquareLabel13.setBorder(border1);
		JLayeredPane.add(SquareLabel13);
		
		JLabel SquareLabel14 = new JLabel("");
		SquareLabel14.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/greenSlideMedium.png")));
		SquareLabel14.setBounds(0, 323, 26, 23);
		SquareLabel14.setBorder(border1);
		JLayeredPane.add(SquareLabel14);
		
		JLabel SquareLabel15 = new JLabel("");
		SquareLabel15.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/greenSlideStart.png")));
		SquareLabel15.setBounds(0, 349, 26, 23);
		SquareLabel15.setBorder(border1);
		JLayeredPane.add(SquareLabel15);
		
		JLabel SquareLabel16 = new JLabel("");
		SquareLabel16.setBounds(0, 374, 26, 23);
		SquareLabel16.setBorder(border1);
		JLayeredPane.add(SquareLabel16);
		
		JLabel SquareLabel17 = new JLabel("");
		SquareLabel17.setBounds(23, 374, 26, 23);
		SquareLabel17.setBorder(border1);
		JLayeredPane.add(SquareLabel17);
		
		JLabel SquareLabel18 = new JLabel("");
		SquareLabel18.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/yellowSlideEnd.png")));
		SquareLabel18.setBounds(49, 374, 26, 23);
		SquareLabel18.setBorder(border1);
		JLayeredPane.add(SquareLabel18);
		
		JLabel SquareLabel19 = new JLabel("");
		SquareLabel19.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/yellowSlideMedium.png")));
		SquareLabel19.setBounds(73, 374, 26, 23);
		SquareLabel19.setBackground(Color.BLACK);
		SquareLabel19.setFont(new Font("Arial", Font.PLAIN, 11));
		SquareLabel19.setForeground(Color.RED);
		SquareLabel19.setToolTipText("");
		SquareLabel19.setBorder(border1);
		JLayeredPane.add(SquareLabel19);
		
		JLabel SquareLabel20 = new JLabel("");
		SquareLabel20.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/yellowSlideMedium.png")));
		SquareLabel20.setBounds(99, 374, 26, 23);
		SquareLabel20.setBorder(border1);
		JLayeredPane.add(SquareLabel20);
		
		JLabel SquareLabel21 = new JLabel("");
		SquareLabel21.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/yellowSlideMedium.png")));
		SquareLabel21.setBounds(124, 374, 26, 23);
		SquareLabel21.setBorder(border1);
		JLayeredPane.add(SquareLabel21);
		
		JLabel SquareLabel22 = new JLabel("");
		SquareLabel22.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/yellowSlideStart.png")));
		SquareLabel22.setBounds(148, 374, 26, 23);
		SquareLabel22.setBorder(border1);
		JLayeredPane.add(SquareLabel22);
		
		JLabel SquareLabel23 = new JLabel("");
		SquareLabel23.setBounds(171, 374, 26, 23);
		SquareLabel23.setBorder(border1);
		JLayeredPane.add(SquareLabel23);
		
		JLabel SquareLabel24 = new JLabel("");
		SquareLabel24.setBounds(195, 374, 26, 23);
		SquareLabel24.setBorder(border1);
		JLayeredPane.add(SquareLabel24);
		
		JLabel SquareLabel25 = new JLabel("");
		SquareLabel25.setBounds(220, 374, 26, 23);
		SquareLabel25.setBorder(border1);
		JLayeredPane.add(SquareLabel25);
		
		JLabel SquareLabel26 = new JLabel("");
		SquareLabel26.setBounds(245, 374, 26, 23);
		SquareLabel26.setBorder(border1);
		JLayeredPane.add(SquareLabel26);
		
		JLabel SquareLabel27 = new JLabel("");
		SquareLabel27.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/yellowSlideEnd.png")));
		SquareLabel27.setBounds(270, 374, 26, 23);
		SquareLabel27.setBorder(border1);
		JLayeredPane.add(SquareLabel27);
		
		JLabel SquareLabel28 = new JLabel("");
		SquareLabel28.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/yellowSlideMedium.png")));
		SquareLabel28.setBounds(295, 374, 26, 23);
		SquareLabel28.setBorder(border1);
		JLayeredPane.add(SquareLabel28);
		
		JLabel SquareLabel29 = new JLabel("");
		SquareLabel29.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/yellowSlideMedium.png")));
		SquareLabel29.setBounds(321, 374, 26, 23);
		SquareLabel29.setBorder(border1);
		JLayeredPane.add(SquareLabel29);
		
		JLabel SquareLabel30 = new JLabel("");
		SquareLabel30.setBounds(370, 349, 26, 23);
		SquareLabel30.setBorder(border1);
		JLayeredPane.add(SquareLabel30);
		
		JLabel SquareLabel31 = new JLabel("");
		SquareLabel31.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/blueSlideEnd.png")));
		SquareLabel31.setBounds(370, 323, 26, 23);
		SquareLabel31.setBorder(border1);
		JLayeredPane.add(SquareLabel31);
		
		JLabel SquareLabel33 = new JLabel("");
		SquareLabel33.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/blueSlideMedium.png")));
		SquareLabel33.setBounds(370, 274, 26, 23);
		SquareLabel33.setBorder(border1);
		JLayeredPane.add(SquareLabel33);
		
		JLabel SquareLabel34 = new JLabel("");
		SquareLabel34.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/yellowSlideStart.png")));
		SquareLabel34.setBounds(345, 374, 26, 23);
		SquareLabel34.setBorder(border1);
		JLayeredPane.add(SquareLabel34);
		
		JLabel SquareLabel35 = new JLabel("");
		SquareLabel35.setBounds(370, 374, 26, 23);
		SquareLabel35.setBorder(border1);
		JLayeredPane.add(SquareLabel35);
		
		JLabel SquareLabel36 = new JLabel("");
		SquareLabel36.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/blueSlideMedium.png")));
		SquareLabel36.setBounds(370, 255, 26, 23);
		SquareLabel36.setBorder(border1);
		JLayeredPane.add(SquareLabel36);
		
		JLabel SquareLabel37 = new JLabel("");
		SquareLabel37.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/blueSlideStart.png")));
		SquareLabel37.setBounds(370, 233, 26, 23);
		SquareLabel37.setBorder(border1);
		JLayeredPane.add(SquareLabel37);
		
		JLabel SquareLabel38 = new JLabel("");
		SquareLabel38.setBounds(370, 210, 26, 23);
		SquareLabel38.setBorder(border1);
		JLayeredPane.add(SquareLabel38);
		
		JLabel SquareLabel39 = new JLabel("");
		SquareLabel39.setBounds(370, 188, 26, 23);
		SquareLabel39.setBorder(border1);
		JLayeredPane.add(SquareLabel39);
		
		JLabel SquareLabel40 = new JLabel("");
		SquareLabel40.setBounds(370, 163, 26, 23);
		SquareLabel40.setBorder(border1);
		JLayeredPane.add(SquareLabel40);
		
		JLabel SquareLabel41 = new JLabel("");
		SquareLabel41.setBounds(370, 140, 26, 23);
		SquareLabel41.setBorder(border1);
		JLayeredPane.add(SquareLabel41);
		
		JLabel SquareLabel42 = new JLabel("");
		SquareLabel42.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/blueSlideEnd.png")));
		SquareLabel42.setBounds(370, 119, 26, 23);
		SquareLabel42.setBorder(border1);
		JLayeredPane.add(SquareLabel42);
		
		JLabel SquareLabel43 = new JLabel("");
		SquareLabel43.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/blueSlideMedium.png")));
		SquareLabel43.setBounds(370, 97, 26, 23);
		SquareLabel43.setBorder(border1);
		JLayeredPane.add(SquareLabel43);
		
		JLabel SquareLabel44 = new JLabel("");
		SquareLabel44.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/blueSlideMedium.png")));
		SquareLabel44.setBounds(370, 74, 26, 23);
		SquareLabel44.setBorder(border1);
		JLayeredPane.add(SquareLabel44);
		
		JLabel SquareLabel45 = new JLabel("");
		SquareLabel45.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/blueSlideStart.png")));
		SquareLabel45.setBounds(370, 51, 26, 23);
		SquareLabel45.setBorder(border1);
		JLayeredPane.add(SquareLabel45);
		
		JLabel SquareLabel46 = new JLabel("");
		SquareLabel46.setBounds(345, 27, 26, 23);
		SquareLabel46.setBorder(border1);
		JLayeredPane.add(SquareLabel46);
		
		JLabel SquareLabel47 = new JLabel("");
		SquareLabel47.setBounds(370, 27, 26, 23);
		SquareLabel47.setBorder(border1);
		JLayeredPane.add(SquareLabel47);
		
		JLabel SquareLabel48 = new JLabel("");
		SquareLabel48.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/redSlideEnd.png")));
		SquareLabel48.setBounds(321, 27, 26, 23);
		SquareLabel48.setBorder(border1);
		JLayeredPane.add(SquareLabel48);
		
		JLabel SquareLabel49 = new JLabel("");
		SquareLabel49.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/redSlideMedium.png")));
		SquareLabel49.setBounds(295, 27, 26, 23);
		SquareLabel49.setBorder(border1);
		JLayeredPane.add(SquareLabel49);
		
		JLabel SquareLabel50 = new JLabel("");
		SquareLabel50.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/redSlideMedium.png")));
		SquareLabel50.setBounds(270, 27, 26, 23);
		SquareLabel50.setBorder(border1);
		JLayeredPane.add(SquareLabel50);
		
		JLabel SquareLabel51 = new JLabel("");
		SquareLabel51.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/redSlideMedium.png")));
		SquareLabel51.setBounds(245, 27, 26, 23);
		SquareLabel51.setBorder(border1);
		JLayeredPane.add(SquareLabel51);
		
		JLabel SquareLabel52 = new JLabel("");
		SquareLabel52.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/redSlideStart.png")));
		SquareLabel52.setBounds(220, 27, 26, 23);
		SquareLabel52.setBorder(border1);
		JLayeredPane.add(SquareLabel52);
		
		JLabel SquareLabel53 = new JLabel("");
		SquareLabel53.setBounds(195, 27, 26, 23);
		SquareLabel53.setBorder(border1);
		JLayeredPane.add(SquareLabel53);
		
		
		
		
		JLabel BackgroundLabel = new JLabel("");
		BackgroundLabel.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/background.png")));
		BackgroundLabel.setOpaque(true);
		BackgroundLabel.setBounds(0, 0, 399, 486);
		panel.add(BackgroundLabel);
		
		
		
		
		
		
		
		JLabel BackgroundLabel2 = new JLabel("");
		BackgroundLabel2.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/background.png")));
		BackgroundLabel2.setBounds(0, 398, 396, 115);
		JLayeredPane.add(BackgroundLabel2);
		
		
		JLayeredPane.add(panel);
		
		
		
	
	
		
		
		JLabel SquareLabel54 = new JLabel("");
		SquareLabel54.setBounds(171, 27, 26, 23);
		SquareLabel54.setBorder(border1);
		JLayeredPane.add(SquareLabel54);
		
		
		JLabel SquareLabel55 = new JLabel("");
		SquareLabel55.setBounds(148, 27, 26, 23);
		SquareLabel55.setBorder(border1);
		JLayeredPane.add(SquareLabel55);
		
		JLabel SquareLabel56 = new JLabel("");
		SquareLabel56.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/redSlideEnd.png")));
		SquareLabel56.setBounds(99, 27, 26, 23);
		SquareLabel56.setBorder(border1);
		JLayeredPane.add(SquareLabel56);
		
		JLabel SquareLabel57 = new JLabel("");
		SquareLabel57.setBounds(125, 27, 26, 23);
		SquareLabel57.setBorder(border1);
		JLayeredPane.add(SquareLabel57);
		

		
		JLabel SquareLabel58 = new JLabel("");
		SquareLabel58.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/redSlideMedium.png")));
		SquareLabel58.setBounds(73, 27, 26, 23);
		SquareLabel58.setBorder(border1);
		JLayeredPane.add(SquareLabel58);
		
		JLabel SquareLabel59 = new JLabel("");
		SquareLabel59.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/redSlideMedium.png")));
		SquareLabel59.setBounds(49, 27, 26, 23);
		SquareLabel59.setBorder(border1);
		JLayeredPane.add(SquareLabel59);
		
		JLabel SquareLabel60 = new JLabel("");
		SquareLabel60.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/redSlideStart.png")));
		SquareLabel60.setBounds(23, 27, 26, 23);
		SquareLabel60.setBorder(border1);
		JLayeredPane.add(SquareLabel60);
		
		JLabel SquareLabel65 = new JLabel("");
		SquareLabel65.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/blueSlideMedium.png")));
		SquareLabel65.setBounds(370, 297, 26, 23);
		SquareLabel65.setBorder(border1);
		JLayeredPane.add(SquareLabel65);
		 
		JLabel SquareLabel61 = new JLabel("");
		SquareLabel61.setBackground(Color.YELLOW);
		SquareLabel61.setBounds(321, 351, 26, 23);
		SquareLabel61.setOpaque(true);
		JLayeredPane.add(SquareLabel61);
		SquareLabel61.setBorder(border1);
		
		JLabel SquareLabel62 = new JLabel("");
		SquareLabel62.setBackground(Color.YELLOW);
		SquareLabel62.setOpaque(true);
		SquareLabel62.setBounds(321, 327, 26, 23);
		JLayeredPane.add(SquareLabel62);
		SquareLabel62.setBorder(border1);
		
		JLabel SquareLabel63 = new JLabel("");
		SquareLabel63.setBackground(Color.YELLOW);
		SquareLabel63.setOpaque(true);
		SquareLabel63.setBounds(321, 301, 26, 23);
		JLayeredPane.add(SquareLabel63);
		SquareLabel63.setBorder(border1);
		
		JLabel SquareLabel64 = new JLabel("");
		SquareLabel64.setBackground(Color.YELLOW);
		SquareLabel64.setOpaque(true);
		SquareLabel64.setBounds(321, 278, 26, 23);
		JLayeredPane.add(SquareLabel64);
		SquareLabel64.setBorder(border1);
		
		JLabel SquareLabel32 = new JLabel("");
		SquareLabel32.setBackground(Color.YELLOW);
		SquareLabel32.setOpaque(true);
		SquareLabel32.setBounds(321, 259, 26, 23);
		JLayeredPane.add(SquareLabel32);
		SquareLabel32.setBorder(border1);
		
		JLabel SquareLabel71 = new JLabel("   Home");
		SquareLabel71.setBackground(Color.WHITE);
		SquareLabel71.setOpaque(true);
		SquareLabel71.setBounds(312, 216, 46, 42);
		JLayeredPane.add(SquareLabel71);
		SquareLabel71.setFont(new Font("Tahoma", Font.BOLD, 8));
		SquareLabel71.setVerticalAlignment(SwingConstants.TOP);
		SquareLabel71.setBorder(border3);
		
		JLabel SquareLabel66 = new JLabel("");
		SquareLabel66.setBackground(Color.RED);
		SquareLabel66.setOpaque(true);
		SquareLabel66.setBounds(49, 51, 26, 23);
		JLayeredPane.add(SquareLabel66);
		SquareLabel66.setBorder(border1);
		
		JLabel SquareLabel67 = new JLabel("");
		SquareLabel67.setBackground(Color.RED);
		SquareLabel67.setOpaque(true);
		SquareLabel67.setBounds(49, 74, 26, 23);
		JLayeredPane.add(SquareLabel67);
		SquareLabel67.setBorder(border1);
		
		JLabel SquareLabel68 = new JLabel("");
		SquareLabel68.setBackground(Color.RED);
		SquareLabel68.setOpaque(true);
		SquareLabel68.setBounds(49, 97, 26, 23);
		JLayeredPane.add(SquareLabel68);
		SquareLabel68.setBorder(border1);
		
		JLabel SquareLabel21_8 = new JLabel("");
		SquareLabel21_8.setBackground(Color.RED);
		SquareLabel21_8.setOpaque(true);
		SquareLabel21_8.setBounds(49, 119, 26, 23);
		JLayeredPane.add(SquareLabel21_8);
		SquareLabel21_8.setBorder(border1);
		
		JLabel SquareLabel21_9 = new JLabel("");
		SquareLabel21_9.setBackground(Color.RED);
		SquareLabel21_9.setOpaque(true);
		SquareLabel21_9.setBounds(49, 140, 26, 23);
		JLayeredPane.add(SquareLabel21_9);
		SquareLabel21_9.setBorder(border1);
		
		JLabel SquareLabel69 = new JLabel("   Home");
		SquareLabel69.setBackground(Color.WHITE);
		SquareLabel69.setOpaque(true);
		SquareLabel69.setBounds(39, 162, 46, 42);
		JLayeredPane.add(SquareLabel69);
		SquareLabel69.setFont(new Font("Tahoma", Font.BOLD, 8));
		SquareLabel69.setForeground(Color.BLACK);
		SquareLabel69.setVerticalAlignment(SwingConstants.BOTTOM);
		SquareLabel69.setBorder(border2);
		
		JLabel SquareLabel72 = new JLabel("  Start");
		SquareLabel72.setBackground(Color.WHITE);
		SquareLabel72.setOpaque(true);
		SquareLabel72.setBounds(83, 51, 46, 42);
		JLayeredPane.add(SquareLabel72);
		SquareLabel72.setFont(new Font("Tahoma", Font.BOLD, 11));
		SquareLabel72.setVerticalAlignment(SwingConstants.BOTTOM);
		SquareLabel72.setBorder(border2);
		
		JLabel SquareLabel70 = new JLabel("   Start");
		SquareLabel70.setBackground(Color.WHITE);
		SquareLabel70.setOpaque(true);
		SquareLabel70.setBounds(255, 325, 51, 49);
		JLayeredPane.add(SquareLabel70);
		SquareLabel70.setFont(new Font("Tahoma", Font.BOLD, 11));
		SquareLabel70.setVerticalAlignment(SwingConstants.TOP);
		SquareLabel70.setBorder(border3);
		
		
		JLabel lblNewLabel = new JLabel("SorryLabel");
		lblNewLabel.setBounds(157, 190, 96, 29);
		JLayeredPane.add(lblNewLabel);
		lblNewLabel.setIcon(new ImageIcon(SorryViewPanel.class.getResource("/SorryView/sorryImage2.png")));
		
		
		
		Squares[0][0] = Squarelabel; 
		Squares[0][1] = SquareLabel60;
		Squares[0][2] = SquareLabel59;
		Squares[0][3] = SquareLabel58;
		Squares[0][4] = SquareLabel56;
		Squares[0][5] = SquareLabel57;
		Squares[0][6] = SquareLabel55;
		Squares[0][7] = SquareLabel54;
		Squares[0][8] = SquareLabel53;
		Squares[0][9] = SquareLabel52;
		Squares[0][10] = SquareLabel51;
		Squares[0][11] = SquareLabel50;
		Squares[0][12] = SquareLabel49;
		Squares[0][13] = SquareLabel48;
		Squares[0][14] = SquareLabel46;
		
		
		
		
		
		Squares[1][0] = SquareLabel47; 
		Squares[1][1] = SquareLabel45;
		Squares[1][2] = SquareLabel44;
		Squares[1][3] = SquareLabel43;
		Squares[1][4] = SquareLabel42;
		Squares[1][5] = SquareLabel41;
		Squares[1][6] = SquareLabel40;
		Squares[1][7] = SquareLabel39;
		Squares[1][8] = SquareLabel38;
		Squares[1][9] = SquareLabel37;
		Squares[1][10] = SquareLabel36;
		Squares[1][11] = SquareLabel33;
		Squares[1][12] = SquareLabel65;
		Squares[1][13] = SquareLabel31;
		Squares[1][14] = SquareLabel30;
		
		Squares[2][0] = SquareLabel35; 
		Squares[2][1] = SquareLabel34;
		Squares[2][2] = SquareLabel29;
		Squares[2][3] = SquareLabel28;
		Squares[2][4] = SquareLabel27;
		Squares[2][5] = SquareLabel26;
		Squares[2][6] = SquareLabel25;
		Squares[2][7] = SquareLabel24;
		Squares[2][8] = SquareLabel23;
		Squares[2][9] = SquareLabel22;
		Squares[2][10] = SquareLabel21;
		Squares[2][11] = SquareLabel20;
		Squares[2][12] = SquareLabel19;
		Squares[2][13] = SquareLabel18;
		Squares[2][14] = SquareLabel17;
		
		Squares[3][0] = SquareLabel16; 
		Squares[3][1] = SquareLabel15;
		Squares[3][2] = SquareLabel14;
		Squares[3][3] = SquareLabel13;
		Squares[3][4] = SquareLabel12;
		Squares[3][5] = SquareLabel11;
		Squares[3][6] = SquareLabel10;
		Squares[3][7] = SquareLabel9;
		Squares[3][8] = SquareLabel8;
		Squares[3][9] = SquareLabel7;
		Squares[3][10] = SquareLabel6;
		Squares[3][11] = SquareLabel5;
		Squares[3][12] = SquareLabel4;
		Squares[3][13] = SquareLabel3;
		Squares[3][14] = SquareLabel2;
		
		
		
		Squares[3][15] = SquareLabel70;//yellow start
		Squares[3][16] = SquareLabel72;//red start
		
		
		
		
	}
}
