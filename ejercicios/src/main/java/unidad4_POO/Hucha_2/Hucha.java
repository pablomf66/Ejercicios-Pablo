package unidad4_POO.Hucha_2;

import java.util.Arrays;
import java.util.Objects;

public class Hucha {

	private int [][] dinero = {{1, 2, 5, 10, 20, 50}, {0, 0, 0, 0, 0, 0}};
	private boolean abierta;
	private String contraseña;
	private int total;
	
	public Hucha() {}
	
	public Hucha(int unEuro, int dosEuros, int cincoEuros, int diezEuros, int veinteEuros, int cincuentaEuros) {
		dinero[1][0] = unEuro;
		dinero[1][1] = dosEuros;
		dinero[1][2] = cincoEuros;
		dinero[1][3] = diezEuros;
		dinero[1][4] = veinteEuros;
		dinero[1][5] = cincuentaEuros;
		
		for (int j=0; j<dinero[0].length; j++) {
			total += dinero[0][j] * dinero [1][j];
		}
	}
	
	public Hucha(int euros) {
		if (euros < 0)
			throw new IllegalArgumentException();
		total = euros;
		for (int j = dinero[0].length - 1; j>= 0; j--) {
			dinero[1][j] = euros / dinero[0][j];
			euros %= dinero[0][j];
		}
	}
	
//	public int [] getCantidadDeMonedasBilletes() {
//		return Arrays.copyOf(dinero[1], dinero[1].length);
//	}
	
	public int getCantidad(int i) {
		if (i < 0 || i > 5)
			throw new IllegalArgumentException();
		return dinero[1][i];
	}
	
//	public int getCantidadMonedasUnEuro() {
//		return dinero[1][0];
//	}
//	
//	public int getCantidadMonedasDosEuros() {
//		return dinero[1][0];
//	}
	
	public int getTotalEuros() {
//		int total = 0;
//		for (int j=0; j<dinero[0].length; j++) {
//			total += dinero[0][j] * dinero [1][j];
//		}
		return total;
	}
	
	@Override
	public String toString() {
		return Arrays.toString(dinero[1]);
	}
	
	public static void main(String[] args) {
		Hucha h = new Hucha(321);
		System.out.println(h);
	}
}


