package unidad4_POO.Hucha_2;

import java.util.Objects;

public class Hucha {

	private int monedas;
	private int billetes;
	private String password;
	private String pEntrada;

	public Hucha(int monedas, int billetes, String password, String pEntrada) {
		this.monedas = monedas;
		this.billetes = billetes;
		this.password = password;
		this.pEntrada = pEntrada;
	}
	
	public boolean comprobar(String password, String pEntrada) {
		boolean check;
		if (pEntrada == password)
			check = true;
		else
			check = false;
		return check;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(billetes), Integer.valueOf(monedas), pEntrada, password);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Hucha other = (Hucha) obj;
		return billetes == other.billetes && monedas == other.monedas && Objects.equals(pEntrada, other.pEntrada)
				&& Objects.equals(password, other.password);
	}



	
	
}
