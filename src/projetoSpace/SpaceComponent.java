package projetoSpace;

import java.awt.Color;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class SpaceComponent extends JComponent {
	private static final long serialVersionUID = 1L;
	
	public static final int ALTURA_CABECALHO = 60;
	public static final int ALTURA_TELA = 570;
	
	public static final int NIVEL_MAXIMO = 10;
	
	public static final int PASSO_NAVE = 30;
	public static final int INTERVALO_CICLO = 100;
	public static final int VELOCIDADE_MISSIL = 10;
	public static final int VELOCIDADE_BOMBA = 10;
	
	public static final int LINHAS_ET = 4;
	public static final int COLUNAS_ET = 12;
	public static final int PASSO_ET = 50;
	public static final int X_INICIAL_ET = 100;
	public static final int Y_INICIAL_ET = ALTURA_CABECALHO + 30;
	
	
	private int placar = 0;
	private int nivel = 1;
	private Nave nave;
	private BufferedImage imagemNave;
	private BufferedImage imagemMissil;
	private BufferedImage imagemDisco;
	private BufferedImage imagemBomba;
	private Timer timer;
	private ArrayList<Missil> misseis = new ArrayList<>();
	private ArrayList<ET> ets = new ArrayList<>();
	private ArrayList<Bomba> bombas = new ArrayList<>();
	private BufferedImage [] imagensET = new BufferedImage [5];
	private Random sorteio = new Random ();
	private int direcao = 1; // -1 é esquerda
	private int contadorCiclos = 0;
	private PlacarBoard placarBoard = PlacarBoard.carregar();

	public SpaceComponent() {
			setPreferredSize(new Dimension (800, 600));
			
			try {
				// importar imagem disco
				imagemDisco = ImageIO.read(getClass().getResource("/imagens/nave_alienigena.png"));
				
				// importar imagem nave e criar o objeto
				imagemNave = ImageIO.read(JanelaJogo.class.getResourceAsStream("/imagens/nave1.png"));
				nave = new Nave (imagemNave);
				
				// importar imagem missil
				imagemMissil = ImageIO.read(getClass().getResource("/imagens/missil1.png"));
				
				// importar imagem bomba
				imagemBomba = ImageIO.read(getClass().getResource("/imagens/bomba.png"));

				
				// colocar imagens dos ets no vetor
				
				for (int i = 0; i<5; i++) {
						imagensET[i] = ImageIO.read(getClass().getResource("/imagens/extra" + (i+1) + ".png"));

				}
		
			}catch (IOException e) {
				e.printStackTrace();
			} 
			
			criarETs();
		
			// classe anonima para o KeyAdapter
			
			setFocusable(true);
			addKeyListener(new KeyAdapter() {
			    @Override
			    public void keyPressed(KeyEvent e) {
			        switch (e.getKeyCode()) {
			            case KeyEvent.VK_LEFT:
			                nave.mover(-PASSO_NAVE, 0);
			                break;
			            case KeyEvent.VK_RIGHT:
			                nave.mover(PASSO_NAVE, 0);
			                break;
			            case KeyEvent.VK_SPACE:
			            		misseis.add( new Missil (nave.getCentroX(), nave.getTopo(), imagemMissil));
			                break;
			        }
			        repaint();
			    }
			});
		
			// classe anônima para o timer, thread
					timer = new Timer(INTERVALO_CICLO, new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent e) {
							cicloDeJogo();
						}
					});
					timer.start();
	}
	
	// colocar grade de ET's	
	public void criarETs() {
		ets.clear();
		for(int i = 0; i<LINHAS_ET; i++) {
			for(int j = 0; j < COLUNAS_ET; j++) {
				int x = X_INICIAL_ET + j*PASSO_ET;
				int y = Y_INICIAL_ET + i*PASSO_ET;
					
				BufferedImage imagemET = imagensET[sorteio.nextInt(4)];
				ets.add(new ET(x, y, imagemET));
				}	
			}
	}
		
	private void cicloDeJogo() {
		moverMissil(); 
		moverBomba();
		colisaoMissilET();
		
		if(ets.isEmpty()) {
			passarDeNivel();
			return;
			
		}
		
		if (bombaAtingiuNave()) {
			fimDeJogo();
			return;
		}
		
		contadorCiclos++;
		if (contadorCiclos >= ciclosPorNivel()) {
			contadorCiclos = 0;
			moverETs();
			soltarBomba();
			
			if (algumETChegouNaTerra()) {
				fimDeJogo();
				return;
			}
		}
		repaint();
	}
	
	private void desenharCabecalho(Graphics g) {
		g.setColor(Color.WHITE);
		g.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
		
		g.drawString("Placar: " + placar, 20, 35);
		g.drawString("Nível: " + nivel, 665, 35);
		
		for (int i = 0; i <3; i++) {
			g.drawImage(imagemDisco, 280 + i*80, 5, 80, 50, null);
		}	
	}
	
	// definir ciclos por nível
	private int ciclosPorNivel() {
		return 11 - nivel;
	}
	
	// mover ets
	private void moverETs() {
		boolean bateuNaBorda = false;
		
		for (ET et: ets) {
			if (direcao == 1 && et.tocaBordaDireita()) {
				bateuNaBorda = true;	
			}
			if (direcao == -1 && et.tocaBordaEsquerda()) {
				bateuNaBorda = true;
			}
		}
		
		if (bateuNaBorda) {
			for (ET et: ets) {
				et.mover(0, PASSO_ET);
			}
			direcao = -direcao;
		}
		else {
			for (ET et: ets) {
				et.mover(direcao*PASSO_ET, 0);
			}	
		}
	}
	
	// verificar se Et chegou na Terra ou tocou na Nave
	private boolean algumETChegouNaTerra() {
	    for (ET et : ets) {
	        if (et.getBase() >= ALTURA_TELA) {
	        		System.out.println("Tocou na Terra");
	            return true;
	        }
	        if (et.getBase() >= nave.getTopo()) {
	        		System.out.println("Tocou na nave");
	            return true;
	        }
	    }
	    return false;
	}
	
	// verifica se existe outro ET abaixo
	public boolean temETAbaixo(ET et) {
	    for (ET outro : ets) {
	        if (outro != et && outro.x == et.x && outro.y > et.y) {
	            return true;
	        }
	    }
	    return false;
	}
	
	// método para soltar bomba
		public void soltarBomba() {
			for (ET et: ets) {
				if (!temETAbaixo(et) && sorteio.nextDouble() < 0.1) {
					bombas.add(new Bomba (et.getCentroX(), et.getBase(), imagemBomba));
				}
			}
		}
		
	// método para mover bomba
		public void moverBomba() {
			for (Bomba bomba : bombas) {
				bomba.mover(0, VELOCIDADE_BOMBA);
			}
			for (int i = bombas.size() - 1; i >= 0; i--) {
				if (bombas.get(i).saiuDaTela()) {
					bombas.remove(i);      
					}
				}
			}
	// método para mover misseis
		public void moverMissil() {
			for (Missil missil : misseis) {
				missil.mover(0, -VELOCIDADE_MISSIL);
			}

			for (int i = misseis.size() - 1; i >= 0; i--) {
			     if (misseis.get(i).saiuDaTela()) {
			         misseis.remove(i);      
			     }
			}
		}
		
	// método para verificar se bomba atingiu a nave
		public boolean bombaAtingiuNave() {
			for (Bomba bomba: bombas) {
				if (bomba.getLimites().intersects(nave.getLimites())) {
				return true;
				}
			}
			return false;
		}
		
	// método para remover ets eliminados
		public void colisaoMissilET() {
		    for (int i = misseis.size() - 1; i >= 0; i--) {
		        for (int j = ets.size() - 1; j >= 0; j--) {
		            if (misseis.get(i).getLimites().intersects(ets.get(j).getLimites())) {
		                ets.remove(j);
		                misseis.remove(i);
		                	placar += nivel; 
		                
		                break;   // esse míssil já foi usado
		            }
		        }
		    }
		}
		
	@Override
	protected void paintComponent(Graphics g) {
		// fundo
		g.setColor(Color.BLACK);
		g.fillRect(0, 0, 800, 600);
		desenharCabecalho(g);
		nave.desenhar(g);
		
		for (ET et: ets) {
			et.desenhar(g);
		}
		
		for (Missil missil: misseis) {
		missil.desenhar(g);
		}
		
		for (Bomba bomba: bombas) {
			bomba.desenhar(g);
			}
		
	}
	
	private void fimDeJogo() {
	    timer.stop();
	    repaint();
	    JOptionPane.showMessageDialog(this, "Game Over! Placar: " + placar,
	            "Fim de jogo", JOptionPane.INFORMATION_MESSAGE);
	    
	 // só pede o nome se a pontuação entrar no ranking
		if (placar > 0 && placarBoard.entraNoRanking(placar)) {
			String nome = JOptionPane.showInputDialog(this,
					"Novo recorde! Digite seu nome:", "Ranking",
					JOptionPane.PLAIN_MESSAGE);

			if (nome == null || nome.trim().isEmpty()) {
				nome = "Anônimo";
			}
			nome = nome.trim();
			if (nome.length() > 12) {
				nome = nome.substring(0, 12);
			}

			placarBoard.adicionar(nome, placar);
			placarBoard.salvarRegistro();
		}

		new PlacarDialog(SwingUtilities.getWindowAncestor(this), placarBoard).setVisible(true);

		int opcao = JOptionPane.showConfirmDialog(this, "Jogar novamente?",
				"Fim de jogo", JOptionPane.YES_NO_OPTION);
		if (opcao == JOptionPane.YES_OPTION) {
			reiniciarJogo();
		} else {
			System.exit(0);
		}
	}

	private void reiniciarJogo() {
		placar = 0;
		nivel = 1;
		direcao = 1;
		contadorCiclos = 0;
		misseis.clear();
		bombas.clear();
		criarETs();
		nave = new Nave(imagemNave);   // ver observação abaixo
		repaint();
		timer.start();
	}
	
	private void passarDeNivel() {
		timer.stop();
		
		if (nivel < NIVEL_MAXIMO) {
			nivel++;
		}
		
		misseis.clear();
		bombas.clear();
		direcao = 1;
		contadorCiclos = 0;
		criarETs();
		repaint();
		
		JOptionPane.showMessageDialog(this, "Você chegou ao nível " + nivel + "!",
	            "Novo nível", JOptionPane.INFORMATION_MESSAGE);

	    timer.start();   	
	}  
}
