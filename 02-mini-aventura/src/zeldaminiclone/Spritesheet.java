package zeldaminiclone;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Spritesheet {

	// Sprites originais desenhados no Piskel (frames de 32x32)
	public static BufferedImage playerSheet, enemySheet;

	public static BufferedImage[] player_front;

	public static BufferedImage[] enemie_front;

	public static BufferedImage tileWall, tileGrass;

	public Spritesheet() {
		try {
			playerSheet = ImageIO.read(getClass().getResource("/Male.png"));
			enemySheet = ImageIO.read(getClass().getResource("/MaleEnime.png"));
			tileWall = ImageIO.read(getClass().getResource("/stone.png"));
			tileGrass = ImageIO.read(getClass().getResource("/green.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}

		// Primeira linha de cada folha: animação a andar de frente
		player_front = new BufferedImage[4];
		enemie_front = new BufferedImage[4];
		for (int i = 0; i < 4; i++) {
			player_front[i] = getSprite(playerSheet, i * 32, 0, 32, 32);
			enemie_front[i] = getSprite(enemySheet, i * 32, 0, 32, 32);
		}
	}

	public static BufferedImage getSprite(BufferedImage sheet, int x, int y, int width, int height) {
		return sheet.getSubimage(x, y, width, height);
	}

}
