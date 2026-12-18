package projetoSpace;

import java.awt.image.BufferedImage;

public class Missil extends Sprite {
	
	public Missil(int centroX, int topoNave, BufferedImage imagem) {
		super(centroX - 7, topoNave - 30, 15, 30, imagem);
	}

	public boolean saiuDaTela() {
	    return y < SpaceComponent.ALTURA_CABECALHO;
	}
}



