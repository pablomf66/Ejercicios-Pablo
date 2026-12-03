package unidad4_POO.Libro_4;

import java.util.ArrayList;
import java.util.Iterator;

import unidad4_POO.Autor_3.Autor;

public class Main {

	public static void main(String[] args) {
		Autor a1 = new Autor("pepe");
		Autor a2 = new Autor("jose", "joselin@yahoo.es", 1985);
		ArrayList<Autor> autores = new ArrayList<>();
		autores.add(a1);
		autores.add(a2);
		Libro l = new Libro("Cenicienta", autores, 40, 26);
		
		System.out.println(l);
//		System.out.println(autores);
//		IO.println(autores.stream().map(Autor::toString).collect(Collectors.joining(", ")));
		Iterator<Autor> i = autores.iterator();
		while (i.hasNext()) {
			IO.print(i.next());
			if (i.hasNext())
				IO.print(", ");
		}
	}

}
