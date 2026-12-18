package projetoSpace;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public abstract class Sprite {
	
	protected int x, y;
	protected final int largura, altura;
	private final BufferedImage imagem;
	
	public Sprite (int x, int y, int largura, int altura, BufferedImage imagem) {
		this.x = x;
		this.y = y;
		this.largura = largura;
		this.altura = altura;
		this.imagem = imagem;
	}
	
	public void desenhar(Graphics g) {
		g.drawImage(imagem, x, y, largura, altura, null);
	}
	
	public Rectangle getLimites() {
		return new Rectangle(x, y, largura, altura);
	}
	
	// será implementado nas filhas (os demais componentes do jogo
	public void mover(int dx, int dy) {
		x = x + dx;
		y = y + dy;
	}
	
}
