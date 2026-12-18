package projetoSpace;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

public class JanelaJogo extends JFrame {
	private static final long serialVersionUID = 1L;

	public JanelaJogo() {
		
		super("Space Game");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		SpaceComponent jogo = new SpaceComponent ();
		add(jogo);
		pack();
	    setResizable(false);
	    setLocationRelativeTo(null);
		setVisible(true);
		jogo.requestFocusInWindow();
	}	
	
	public static void main (String[] args) {
		JanelaJogo janela = new JanelaJogo();
		
		try {
			BufferedImage imagem = ImageIO.read(JanelaJogo.class.getResourceAsStream("/imagens/nave1.png"));
			janela.setIconImage(imagem);
		
		}catch (IOException e) {
			e.printStackTrace();
		}
	}		

}
