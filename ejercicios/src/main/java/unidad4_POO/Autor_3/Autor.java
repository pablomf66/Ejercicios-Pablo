package unidad4_POO.Autor_3;

public class Autor {

	private String nombre;
	private String email;
	private int año;
	
	public Autor() {}

	public Autor(String nombre, String email, int año) {
		this.nombre = nombre;
		this.email = email;
		this.año = año;
	}
	
	public Autor(String nombre, int año) {
		this.nombre = nombre;
		this.año = año;
	}
	
	public Autor(String nombre, String email) {
		this.nombre = nombre;
		this.email = email;
	}
	
	public Autor(String nombre) {
		this.nombre = nombre;

	}

	public String getNombre() {
		return nombre;
	}

	public String getEmail() {
		return email;
	}

	public int getAño() {
		return año;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return getNombre() + " (" + getAño() + ") " + getEmail();
	}
	
	
	
	
}
