package third_attempt_at_doing_this_invaders_I_hope_this_actually_succeeds;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.*;
public class GamePanel extends JPanel implements ActionListener{ 
	Font titleFont = new Font("Papyrus", Font.ITALIC, 10);
	Timer frameDraw = new Timer(1000/60, this);
	final int MENU = 0;
	final int GAME = 1;
	final int END = 2;

	int currentState = MENU;
	@Override
	public void paintComponent(Graphics g){
		if(currentState == MENU){
		    drawMenuState(g);
		}else if(currentState == GAME){
		    drawGameState(g);
		}else if(currentState == END){
		    drawEndState(g);
		}
	}
	void updateMenuState() {
		
	}
	void updateGameState() {
		
	}
	void updateEndState() {
		
	}
	void drawMenuState(Graphics g) {
		g.setColor(Color.black);
		g.fillRect(0, 0, 800, 800);
		g.setFont(titleFont);
		g.setColor(Color.YELLOW);	
		g.setFont(new Font("Papyrus", 0, 60));
		g.drawString("LEAGUE INVADERS", 120, 160);
		g.setFont(new Font("Papyrus", 0, 40));
		g.drawString("START YOUR GAME", 210, 350);
		g.drawString("SETTINGS", 300, 450);

	}
	void drawGameState(Graphics g) {
		
	}
	void drawEndState(Graphics g) {
		
	}
	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		repaint();
	}
	void start() {
		frameDraw.start();
	}
	
}