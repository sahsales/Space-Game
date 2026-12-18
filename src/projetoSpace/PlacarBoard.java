package projetoSpace;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

public class PlacarBoard implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private static final int MAXIMO = 10;
	private static final String ARQUIVO = "placarBoard.dat";
	
	private ArrayList<Registro> registros = new ArrayList<>();
	
	
	public boolean entraNoRanking(int placar) {
		
		if (registros.size() < MAXIMO || placar > registros.get(registros.size()-1).getPlacar()) {
			return true;	
		}
		return false;	
	}
	
	public void adicionar(String nome, int placar) {
		registros.add(new Registro(nome, placar));
		Collections.sort(registros);
		
		while (registros.size() > MAXIMO) {
			registros.remove(registros.size() - 1);
		}
	}
	
	public ArrayList<Registro> getRegistros(){
		return registros;
	}
	
	public void salvarRegistro() {
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(new File (ARQUIVO)))) {
			out.writeObject(this);
		} catch (IOException e) {
			e.printStackTrace();
		}	
	}
	
	public static PlacarBoard carregar() {
		File arquivo = new File(ARQUIVO);
		if(!arquivo.exists()) {
			return new PlacarBoard();
		}
		try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(arquivo))){
			return (PlacarBoard) in.readObject();
			
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
			return new PlacarBoard();
		}
	}
	

}
