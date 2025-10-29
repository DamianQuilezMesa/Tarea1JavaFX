package modelo;

import java.time.LocalDate;

public class Consumo {
	private LocalDate fecha;
	private int kwh;
	
	public Consumo() {
	}

	public Consumo(LocalDate fecha, int kwh) {
		this.fecha = fecha;
		this.kwh = kwh;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public int getKwh() {
		return kwh;
	}

	public void setKwh(int kwh) {
		this.kwh = kwh;
	}

	@Override
	public String toString() {
		return "Consumo [fecha=" + fecha + ", kwh=" + kwh + "]";
	}
	
	
	
	
	
	
	

}
