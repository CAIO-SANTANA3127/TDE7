// Nome: Caio Santana

package model;

public class Curso {
	//
	// ATRIBUTOS
	//
	private int codigo;
	private String nome;
	private int cargaHoraria;
	
	//
	// MÉTODOS
	//
	static {
		System.out.println("Classe Curso Carregada!");
	}
	
	public Curso() {
		super();
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getCargaHoraria() {
		return cargaHoraria;
	}

	public void setCargaHoraria(int cargaHoraria) {
		this.cargaHoraria = cargaHoraria;
	}

	@Override
	public String toString() {
		return "Curso [codigo=" + codigo + ", nome=" + nome + ", cargaHoraria=" + cargaHoraria + "]";
	}
}
