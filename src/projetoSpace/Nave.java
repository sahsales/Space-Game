package projetoSpace;

import java.awt.image.BufferedImage;

public class Nave extends Sprite {
	
	public Nave (BufferedImage imagem) {
		super (377, 555, 45, 45, imagem);	
	}
	
	@Override 
	public void mover(int dx, int dy) {
		x = Math.max(0, Math.min(755, x + dx ));
	}
	
	public int getCentroX() {
		return x + largura/2;
	}
	
	public int getTopo() {
		return y;
		
	}
}
