// Nome: Caio Santana

package model;

public class Estudante {
	
	private String ra;       // registro acadêmico
	private String nome;
	private int periodo;     // período atual
	private double ira;      // índice de rendimento acumulado

	static {
		System.out.println("Classe Estudante Carregada!");
	}

	public Estudante() {
		super();
		this.periodo = 1;
		this.ira = 0.0;
	}

	public String getRa() {
		return ra;
	}

	public void setRa(String ra) {
		this.ra = ra;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getPeriodo() {
		return periodo;
	}

	public void setPeriodo(int periodo) {
		this.periodo = periodo;
	}

	public double getIra() {
		return ira;
	}

	public void setIra(double ira) {
		this.ira = ira;
	}

	@Override
	public String toString() {
		return "Estudante [ra=" + ra + ", nome=" + nome + ", periodo=" + periodo + ", ira=" + ira + "]";
	}
}
