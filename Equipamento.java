// Nome: Caio Santana

package model;

public class Equipamento {

	private String serial;
	private String modelo;
	private int garantiaMeses;
	private double pesoKg;

	static {
		System.out.println("Classe Equipamento Carregada!");
	}

	public Equipamento() {
		super();
		this.garantiaMeses = 12;
		this.pesoKg = 0.0;
	}

	public String getSerial() {
		return serial;
	}

	public void setSerial(String serial) {
		this.serial = serial;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getGarantiaMeses() {
		return garantiaMeses;
	}

	public void setGarantiaMeses(int garantiaMeses) {
		this.garantiaMeses = garantiaMeses;
	}

	public double getPesoKg() {
		return pesoKg;
	}

	public void setPesoKg(double pesoKg) {
		this.pesoKg = pesoKg;
	}

	@Override
	public String toString() {
		return "Equipamento [serial=" + serial + ", modelo=" + modelo + ", garantiaMeses=" + garantiaMeses
				+ ", pesoKg=" + pesoKg + "]";
	}
}
