package zeldaminiclone;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.List;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Random;

public class Enemie extends Rectangle{

	public int spd = 2;
	public int right = 1, up =0,down = 0,left = 0;
	
	public int curAnimation = 0;
	
	public int curFrames = 0, targetFrames = 15;
	
	public static ArrayList<Bullet> bullets = new ArrayList<Bullet>();
	
	public boolean shoot = false;
	
	public int dir = 1;
	
	public Enemie(int x, int y) {
		super(x,y,32,32);
	}
	
	public void perseguirPlayer() {
			Player p = Game.player;
			if (x < p.x && World.isFree(x+spd, y)) {
				if(new Random().nextInt(100) < 50)
				x+=spd;
			}else if(x > p.x && World.isFree(x-spd, y)) {
				if(new Random().nextInt(100) < 50)
				x-=spd;
			}
			
			if (y < p.y && World.isFree(x, y+spd)) {
				if(new Random().nextInt(100) < 50)
				y+=spd;
			}else if(y > p.y && World.isFree(x, y-spd)) {
				if(new Random().nextInt(100) < 50)
				y-=spd;
			}
		}
	public void tick() {
		boolean moved = true;
		if(right == 1 && World.isFree(x + 1,  y)) {
			x++;
		}
		
		perseguirPlayer();
		
		if(moved) {
			curFrames++;
			
			if(curFrames == targetFrames) {
				curFrames = 0;
				curAnimation++;
				if(curAnimation == Spritesheet.enemie_front.length) {
					curAnimation = 0;
				}
			}
		
		}
		
		if(shoot) {
			shoot = false;
			bullets.add(new Bullet(x, y, dir));
		}
		
		for(int i = 0; i < bullets.size(); i++) {
			bullets.get(i).tick();
		}
	}
	
	

	public void render(Graphics g) {
		//g.setColor(Color.blue);
		//g.fillRect(x, y, width, height);
		g.drawImage(Spritesheet.enemie_front[curAnimation], x, y, 32, 32, null);
	
		for(int i = 0; i < bullets.size(); i++) {
			bullets.get(i).render(g);
		}
	
	}
	

}
