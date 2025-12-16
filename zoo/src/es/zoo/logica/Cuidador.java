package es.zoo.logica;

import java.time.LocalDate;

public class Cuidador extends EmpleadoZoo{
	
	// ==============
	//Variables de cada instancia
	// ==============
	
	private double nivelCondicionFisica;
	private boolean tieneFormacionPeligrosos;
	
	// ==============
	// Constructores
	// ==============
	
	public Cuidador() {
		super();
	}


	public Cuidador(String nombre, int edad, String dni, LocalDate fechaAlta, double nivelCondicionFisica, boolean tieneFormacionPeligrosos,
			 String turno) {
		super(nombre, edad, dni, fechaAlta, turno);
		validarNivelCondicionFisica(nivelCondicionFisica);
		this.tieneFormacionPeligrosos = tieneFormacionPeligrosos;
	}

	// ==============
	//Getters
	// ==============

	public double getNivelCondicionFisica() {
		return nivelCondicionFisica;
	}


	public boolean isTieneFormacionPeligrosos() {
		return tieneFormacionPeligrosos;
	}

	// ==============
	// Setters
	// ==============

	public void setNivelCondicionFisica(double nivelCondicionFisica) {
		validarNivelCondicionFisica(nivelCondicionFisica);
	}


	public void setTieneFormacionPeligrosos(boolean tieneFormacionPeligrosos) {
		this.tieneFormacionPeligrosos = tieneFormacionPeligrosos;
	}
	
	// ==============
	//Validaciones
	// ==============
	
	private void validarNivelCondicionFisica(double nivelCondicionFisica) {
		if (nivelCondicionFisica >= 0 && nivelCondicionFisica <= 10) {
			this.nivelCondicionFisica = nivelCondicionFisica;
		} else {
			System.out.println("El nivel de condicion fisica ha de estar entre 0 y 10");
			this.nivelCondicionFisica = 0;
		}
	}
	
	// ==============
	// Metodos
	// ==============
	public String categoriaCuidador () {
		if (nivelCondicionFisica >= 8 && tieneFormacionPeligrosos) {
			return "Alta capacidad";
		} else if (nivelCondicionFisica < 4) {
			return "Capacidad Limitada";
		} else if (getTurno().equalsIgnoreCase("noche") && getEdad() < 30) {
			return "Potencial nocturno";
		} else {
			return "Capacidad estandar";
		}
		
	}

	// ==============
	// toString
	// ==============
	
	@Override
	public String toString() {
		return  super.toString() 
				+ "Nivel condición física: " + nivelCondicionFisica + "\n"
				+ "Tiene formación peligrosos: " + tieneFormacionPeligrosos + "\n"
				+ "-------------------";
	}
	

	

}
