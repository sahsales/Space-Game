package projetoSpace;

import java.awt.image.BufferedImage;

public class ET extends Sprite {
	public ET(int x, int y, BufferedImage imagem) {
        super(x, y, 45, 45, imagem);
    }

    public void mover(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public boolean tocaBordaEsquerda() {
        return x - 50 < 0;
    }

    public boolean tocaBordaDireita() {
        return x + 50 + largura > 800;
    }

    public int getCentroX() {
        return x + largura / 2;
    }

    public int getBase() {
        return y + altura;
    }

}
