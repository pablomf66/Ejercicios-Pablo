package unidad4_POO.Libro_4;

import java.util.ArrayList;

import unidad4_POO.Autor_3.Autor;

public class Libro {
	
	private String titulo;
	private ArrayList<Autor> autores;
	private float precio;
	private int stock;
	
	public Libro(String titulo, ArrayList<Autor> autores, float precio, int stock) {
		this.titulo = titulo;
		this.autores = autores;
		this.precio = precio;
		this.stock = stock;
	}

	public Libro(String titulo, ArrayList<Autor> autores, float precio) {
		this.titulo = titulo;
		this.autores = autores;
		this.precio = precio;
		this.stock = 1;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public ArrayList<Autor> getAutores() {
		return autores;
	}

	public void setAutores(ArrayList<Autor> autores) {
		this.autores = autores;
	}

	public float getPrecio() {
		return precio;
	}

	public void setPrecio(float precio) {
		this.precio = precio;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	@Override
	public String toString() {
		return getTitulo() + " (" + getAutores() + ") "  + getPrecio() + "€ " + "- " +  getStock() + " unidades en stock" ;
	}
	
	
	
	
	
	
	
	
}
