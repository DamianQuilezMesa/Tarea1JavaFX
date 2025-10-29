package modelo;

public class Monitor {

	private String electrodomestico;
	private double consumo;
	
	
	public Monitor() {
	}

	public Monitor(String electrodomestico, double consumo) {
		this.electrodomestico = electrodomestico;
		this.consumo = consumo;
	}

	public String getElectrodomestico() {
		return electrodomestico;
	}


	public void setElectrodomestico(String electrodomestico) {
		this.electrodomestico = electrodomestico;
	}


	public double getConsumo() {
		return consumo;
	}


	public void setConsumo(double consumo) {
		this.consumo = consumo;
	}

	@Override
	public String toString() {
		return "Monitor [electrodomestico=" + electrodomestico + ", consumo=" + consumo + "]";
	}
	
	
	
	
}
