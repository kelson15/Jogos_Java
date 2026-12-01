package zeldaminiclone;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
import java.util.ArrayList;

import javax.swing.JFrame;

public class Game extends Canvas implements Runnable, KeyListener{

	public static int WIDTH = 640, HEIGHT = 480;
	public static int SCALE = 3;
	public static Player player;
	
	public static World world;
	public static ArrayList<Enemie> enemies = new ArrayList<Enemie>();
	
	public Game() {
		this.addKeyListener(this);
		this.setPreferredSize(new Dimension(WIDTH,HEIGHT));
		this.setFocusable(true);
	    this.requestFocus();
	    new Spritesheet();
	    
	    world = new World();
		player = new Player(32, 32);
		
		enemies.add(new Enemie(32, 32));
	}
	
	public void tick() {
		player.tick();
		
		for( int i = 0; i < enemies.size(); i++) {
			enemies.get(i).tick();
		}
	}
		
	
	public void render() {
		BufferStrategy bs = this.getBufferStrategy();
		
		if(bs == null) {
			this.createBufferStrategy(3);
			return;
		}
		
		Graphics g = bs.getDrawGraphics();
		
		// chão com o tile de relva
		for (int xx = 0; xx < WIDTH; xx += 32) {
			for (int yy = 0; yy < HEIGHT; yy += 32) {
				g.drawImage(Spritesheet.tileGrass, xx, yy, 32, 32, null);
			}
		}
		
		player.render(g);
		for( int i = 0; i < enemies.size(); i++) {
			enemies.get(i).render(g);
		}
		world.render(g);
		
		bs.show();
	}
			
	
	
	public static void main(String[] args) {
		Game game = new Game();
		JFrame frame = new JFrame();
		
		frame.add(game);
		frame.setTitle("Mini Zelda");
		
		frame.pack();
		
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		frame.setVisible(true);
		
		
	new Thread(game).start();
	}
	
	@Override
	public void run() {
		
		while(true) {
			tick();
			render();
			try {
				Thread.sleep(1000/60);	
			} catch (InterruptedException e) {
				e.printStackTrace();

			}
		
		}
	

	}

	
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public void keyPressed(KeyEvent e) {
	    int code = e.getKeyCode();
	    if(code == KeyEvent.VK_RIGHT)  player.right = true;
	    if(code == KeyEvent.VK_LEFT)   player.left = true;
	    if(code == KeyEvent.VK_UP)     player.up = true;
	    if(code == KeyEvent.VK_DOWN)   player.down = true;
	    if(code == KeyEvent.VK_Z)      player.shoot = true;
	}

	@Override
	public void keyReleased(KeyEvent e) {
		int code = e.getKeyCode();
	    if(code == KeyEvent.VK_RIGHT)  player.right = false;
	    if(code == KeyEvent.VK_LEFT)   player.left = false;
	    if(code == KeyEvent.VK_UP)     player.up = false;
	    if(code == KeyEvent.VK_DOWN)   player.down = false;
	}
	
	
}
