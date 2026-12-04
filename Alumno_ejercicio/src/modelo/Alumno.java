package modelo;

import java.time.LocalDate;

public class Alumno {

	private String nif;
	private String nombre;
	private LocalDate fechanac;
	private Ciclo ciclo;
	private boolean repetidor;

	
	@Override
	public String toString() {
		return "Alumno [nif=" + nif + ", nombre=" + nombre + ", fechanac=" + fechanac + ", ciclo=" + ciclo
				+ ", repetidor=" + repetidor + "]";
	}
	public Alumno(String nif, String nombre, LocalDate fechanac, Ciclo ciclo, boolean repetidor) {
		super();
		this.nif = nif;
		this.nombre = nombre;
		this.fechanac = fechanac;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}
	public String getNif() {
		return nif;
	}
	public void setNif(String nif) {
		this.nif = nif;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public boolean isRepetidor() {
		return repetidor;
	}
	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}
	public Ciclo getCiclo() {
		return ciclo;
	}
	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}
	public LocalDate getFechanac() {
		return fechanac;
	}
	public void setFechanac(LocalDate fechanac) {
		this.fechanac = fechanac;
	}
	
	
	
}
