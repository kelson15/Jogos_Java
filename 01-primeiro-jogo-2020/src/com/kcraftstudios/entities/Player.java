package com.kcraftstudios.entities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import com.kcraftstudios.main.Game;

public class Player extends Entity {
	
	public boolean right,up,left,down;
	public int right_dir = 0,left_dir = 1;
	public int dir = right_dir;
	public double speed = 1.2;
 
	private int frames = 0, maxFrames = 7, index = 0, maxIndex = 4; // corrigido: 5 frames por linha (índices 0 a 4)
	private boolean moved = false;
	private BufferedImage[] rightPlayer;
	private BufferedImage[] leftPlayer;
	
	public Player(int x, int y, int widht, int height, BufferedImage sprite) {
		super(x, y, widht, height, sprite);
		
		rightPlayer = new BufferedImage[5];
		leftPlayer = new BufferedImage[5];
		for(int i = 0; i < 5; i++) { // corrigido: o array tem 5 posições (antes i < 6 rebentava o jogo)
			rightPlayer[i] = Game.spritesheet.getSprite(0 + (i*32), 0, 31, 32);
			//rightPlayer[i] = Game.spritesheet.getSprite(0, 32, 31, 32);
		}
		for(int i = 0; i < 5; i++) {
			leftPlayer[i] = Game.spritesheet.getSprite(0 + (i*32), 32, 31, 32); // corrigido: a 2.ª linha começa em x = 0
			//leftPlayer[i] = Game.spritesheet.getSprite(0 + (i*32), 64, 31, 32);
		}
		
		
	}

public void tick() {
	moved = false;
	if(right) {
		moved = true;
		dir = right_dir;
		x+=speed;
	}
	 if(left) {
		 moved = true;
		dir = left_dir;
		x-=speed;
	 }
		
	if(up) {
		moved = true;
		y-=speed;
	}
	else if(down) {
		moved = true;
		y+=speed;
	}
	
	if(moved) {
		frames++;
		if(frames == maxFrames) {
			frames = 0;
			index++;
			if(index > maxIndex)
				index = 0;
		}
	}
}
	public void render (Graphics g) {
		if(dir == right_dir) {
			g.drawImage(rightPlayer[index], this.getX(), this.getY(), null);
		}else if(dir == left_dir) {
			g.drawImage(leftPlayer[index], this.getX(), this.getY(), null);
		}
	}
}
