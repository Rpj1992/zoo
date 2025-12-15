package es.zoo.logica;

import java.time.LocalDate;

public class Veterinario  extends EmpleadoZoo{

	// ==============
	// Variables
	// ==============
	private String especialidadPrincipal;
	private boolean puedeRealizarCirugias;
	
	// ==============
	// Constructores
	// ==============
	
	public Veterinario() {
	}

	public Veterinario(String nombre, int edad, String dni, LocalDate fechaAlta, String turno,
			String especialidadPrincipal, boolean puedeRealizarCirugias) {
		super(nombre, edad, dni, fechaAlta, turno);
		this.especialidadPrincipal = especialidadPrincipal;
		this.puedeRealizarCirugias = puedeRealizarCirugias;
	}
	
	// ==============
	// Getters
	// ==============

	public String getEspecialidadPrincipal() {
		return especialidadPrincipal;
	}

	public boolean isPuedeRealizarCirugias() {
		return puedeRealizarCirugias;
	}
	
	// ==============
	// Setters
	// ==============

	public void setEspecialidadPrincipal(String especialidadPrincipal) {
		this.especialidadPrincipal = especialidadPrincipal;
	}

	public void setPuedeRealizarCirugias(boolean puedeRealizarCirugias) {
		this.puedeRealizarCirugias = puedeRealizarCirugias;
	}
	
	// ==============
	// Metodos
	// ==============
	
	public String evaluarOperacion (Animal a) {
		if (puedeRealizarCirugias && a.getEdad() < 12) {
			return "Operacion posible";
		}
		
		if (a.getPeso() > 200) {
			return "Revisión con limitaciones";
		}
		
		return "Revision general";
	}
	
	// ==============
	// toString
	// ==============

	@Override
	public String toString() {
		return  super.toString()
				+"Especialidad Principal: " + especialidadPrincipal + "\n"
				+"Puede Realizar Cirugias: " + puedeRealizarCirugias + "\n"
				+"-------------------------";
	}
	

	
	
	
}
