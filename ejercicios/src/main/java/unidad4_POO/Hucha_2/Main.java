package unidad4_POO.Hucha_2;

public class Main {
	public static void main(String[] args) {
		Hucha h = new Hucha(211);
		System.out.println(h);
		int retirado = h.retirar(105);
		IO.println(h);
		IO.println(retirado);
		IO.println(h.getTotalEuros());
	}
}
