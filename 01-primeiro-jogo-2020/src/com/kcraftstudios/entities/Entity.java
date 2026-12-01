package com.kcraftstudios.entities;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;

public class Entity {

	protected int x;
	protected int y;
	protected int width;
	protected int height;
	
	private BufferedImage sprite;
	
	public Entity(int x, int y, int width, int height,BufferedImage sprite) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.sprite = sprite;
	}

	public void setX(int newX) {
		this.x = newX;
	}
	
	public void setY(int newY) {
		this.y = newY;
	}

	public int getX() {
		return this.x;
	}
	
	public int getY() {
		return this.y;
	}
	
	public int getWIDTH() {
		return this.width;
	}
	
	public int getHEIGHT() {
		return this.height;
	}
	
	public void render(Graphics g) {
		g.drawImage((Image) sprite,this.getX(),this.getY(),null);
	}


	public void tick() {
		// TODO Auto-generated method stub
		
	}
	
	

}
