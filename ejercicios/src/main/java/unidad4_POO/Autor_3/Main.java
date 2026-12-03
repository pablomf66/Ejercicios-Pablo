package unidad4_POO.Autor_3;

public class Main {
 public static void main(String[] args) {
	Autor a = new Autor("pepe", "pepe@hotmail.es", 2004);
	System.out.println(a);
	a.setEmail("ramon@gmail.com");
	System.out.println(a);
}
}
