package third_attempt_at_doing_this_invaders_I_hope_this_actually_succeeds;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.*;
public class GamePanel extends JPanel implements ActionListener, KeyListener{
	Font titleFont = new Font("Papyrus", Font.ITALIC, 10);
	Timer frameDraw = new Timer(1000/60, this);
	final int MENU = 0;
	final int GAME = 1;
	final int END = 2;

	int currentState = MENU;
	@Override
	public void paintComponent(Graphics g){
		Timer FrameDraw = new Timer(1000/60, this);
		FrameDraw.start();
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
		g.setColor(Color.blue);
		g.fillRect(0, 0, 800, 800);
		g.setFont(titleFont);
		g.setColor(Color.YELLOW);	
		g.setFont(new Font("Papyrus", 0, 60));
		g.drawString("LEAGUE INVADERS", 120, 160);
		g.setFont(new Font("Papyrus", 0, 40));
		g.drawString("START YOUR GAME", 210, 350);
		g.drawString("SETTINGS", 300, 450);
		System.out.print("According to all known laws of aviation, lorem ipsum");
	}
	void drawGameState(Graphics g) {
		
	}
	void drawEndState(Graphics g) {
		g.setColor(Color.black);
		g.setFont(new Font("Comic Sans",0 ,60));
	}
	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		repaint();
		System.out.println("Qubit+");
		if(currentState == MENU){
		    updateMenuState();
		}else if(currentState == GAME){
		    updateGameState();
		}else if(currentState == END){
		    updateEndState();
		}
	}
	void start() {
		frameDraw.start();
	}
	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		if (e.getKeyCode()==KeyEvent.VK_ENTER) {
		    if (currentState == END) {
		        currentState = MENU;
		    } else {
		        currentState++;
		    }
		}
		if (e.getKeyCode()==KeyEvent.VK_UP) {
		    System.out.println("UP");
		}
		if (e.getKeyCode()==KeyEvent.VK_UP) {
		    System.out.println("DOWN");
		}
		if (e.getKeyCode()==KeyEvent.VK_UP) {
		    System.out.println("LEFT");
		}
		if (e.getKeyCode()==KeyEvent.VK_UP) {
		    System.out.println("RIGHT");
		}
	}
	@Override
	public void keyReleased(KeyEvent arg0) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void keyTyped(KeyEvent arg0) {
		// TODO Auto-generated method stub
		
	}
	
}