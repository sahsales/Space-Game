package projetoSpace;

import java.io.Serializable;

public class Registro implements Serializable, Comparable<Registro>{
	private static final long serialVersionUID = 1L;
	
	private final String nome;
	private final int placar;
	
	public Registro (String nome, int placar) {
		this.nome = nome;
		this.placar = placar;
	}
	
	public String getNome() {
		return nome;
	}
	public int getPlacar() {
		return placar;
	}
	
	public int compareTo(Registro outro) {
		return Integer.compare(outro.placar, this.placar);
	}
}
