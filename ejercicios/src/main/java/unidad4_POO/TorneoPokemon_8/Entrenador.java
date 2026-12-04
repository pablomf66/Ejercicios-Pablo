package unidad4_POO.TorneoPokemon_8;

import java.util.ArrayList;
import java.util.Iterator;

public class Entrenador {
	
	private final String nombre;
	private int insignias;
	private ArrayList<Pokemon> coleccionPokemons;
	
	public Entrenador(String nombre, int insignias, ArrayList<Pokemon> coleccionPokemons) {
		this.nombre = nombre;
		coleccionPokemons = new ArrayList<>();
	}

	public int getInsignias() {
		return insignias;
	}

	public void setInsignias(int insignias) {
		this.insignias = insignias;
	}

	public ArrayList<Pokemon> getColeccionPokemons() {
		return coleccionPokemons;
	}

	public String getNombre() {
		return nombre;
	}
	
	public void ganarInsignia() {
		insignias++;
	}
	
	public void capturarPokemon(Pokemon p) {
		coleccionPokemons.add(p);
	}
	
	public int getNumPokemons() {
		return coleccionPokemons.size();
	}
	
	public void ejecutarTurno(Pokemon.Tipos t) {
		boolean ganarTurno = false;
		
		for (Pokemon p : coleccionPokemons) {
			if (p.getTipo() == t) {
				ganarTurno = true;
				break;
			}
		}
		if (ganarTurno) {
			ganarInsignia();
		} else {
			Iterator<Pokemon> i = coleccionPokemons.iterator();
			while(i.hasNext() ) {
				if(i.next().perderSalud(10)) {
					i.remove();
				}
			}
		}
	}
}
