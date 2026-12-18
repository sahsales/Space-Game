package projetoSpace;

import java.awt.image.BufferedImage;

public class Bomba extends Sprite {
	
	public Bomba(int centroX, int baseET, BufferedImage imagem) {
        super(centroX - 7, baseET, 15, 30, imagem);
    }

    public void mover() {
        y += 10;
    }

    public boolean saiuDaTela() {
        return y > 600;
    }
}
