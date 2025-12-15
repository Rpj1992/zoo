package es.zoo.logica;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class Animal implements Comparable<Animal>{
	
	// ==============
	// Constantes
	// ==============
	public static final List<String> ESTADOS_VALIDOS = new ArrayList<>(Arrays.asList("bueno",
																					"regular",
																					"malo"));
	// ==============
	// Atributos
	// ==============
	protected String nombre;
	protected int edad;
	protected double peso;
	protected String estadoSalud;
	protected boolean requiereRefugio;
	
	// ==============
	// Constructores
	// ==============
	public Animal() {
		super();
	}

	public Animal(String nombre, int edad, double peso, String estadoSalud, boolean requiereRefugio) {
		validarNombre(nombre);
		validarEdad(edad);
		validarPeso(peso);
		validarEstadoSalud(estadoSalud);
		validarRequiereRefugio (requiereRefugio);
	}

	// ==============
	// Getters
	// ==============

	public String getNombre() {
		return nombre;
	}

	public int getEdad() {
		return edad;
	}

	public double getPeso() {
		return peso;
	}

	public String getEstadoSalud() {
		return estadoSalud;
	}

	public boolean isRequiereRefugio() {
		return requiereRefugio;
	}
	
	// ==============
	// Setters
	// ==============

	public void setNombre(String nombre) {
		validarNombre(nombre);
	}

	public void setEdad(int edad) {
		validarEdad(edad);
	}

	public void setPeso(double peso) {
		validarPeso(peso);
	}

	public void setEstadoSalud(String estadoSalud) {
		validarEstadoSalud(estadoSalud);
	}

	public void setRequiereRefugio(boolean requiereRefugio) {
		validarRequiereRefugio (requiereRefugio);
	}
	
	// ==============
	// Validaciones
	// ==============
	
	private void validarNombre(String nombre) {
		if (nombre != null && !nombre.isEmpty()) {
			this.nombre = nombre;
		} else {
			System.out.println("El nombre no puede estar vacío");
			this.nombre = "Pepe";
		}
	}
	
	private void validarEdad(int edad) {
		if (edad >= 0 && edad <= 120) {
			this.edad = edad;
		} else {
			System.out.println("La edad tiene que estar entre 0 y 120");
			this.edad = 0;
		}
	}
	
	private void validarPeso (double peso) {
		if (peso > 0) {
			this.peso = peso;
		} else {
			System.out.println("El peso debe ser mayor de 0");
			this.peso = 0.5;
		}
	}
	
	private void validarEstadoSalud (String estadoSalud) {
		if (estadoSalud != null) {
			boolean esta = false;
			for (int i = 0; i < ESTADOS_VALIDOS.size(); i++) {
				if (estadoSalud.equalsIgnoreCase(ESTADOS_VALIDOS.get(i))) {
					esta = true;
					break;
				}
			}
			if (esta) {
				this.estadoSalud = estadoSalud;
			} else {
				System.out.println("No se ha introducido un estado de salud valido al "
						+ nombre);
				this.estadoSalud = "";
			}
		} else {
			System.out.println("No se ha introducido un estado de salud valido al "
					+ nombre);
			this.estadoSalud = "";
		}
	}
		
	private void validarRequiereRefugio (boolean requiereRefugio) {
		if (estadoSalud.equalsIgnoreCase("malo") && peso < 2) {
			this.requiereRefugio = true;
		} else {
			this.requiereRefugio = requiereRefugio;
		}
		

	}
	
	// ==============
	// Metodos
	// ==============
	
	public abstract double nivelActividad();
	
	public boolean vigilanciaPrioritaria() {
		return estadoSalud.equalsIgnoreCase("malo") || requiereRefugio || (edad > 20 && peso < 5);
	}
	
	// ==============
	// tpString
	// ==============

	@Override
	public String toString() {
		return "===================\n"
				+ "Animal  "+ nombre.toUpperCase() + "\n"
				+ "Edad: " + edad+ "\n"
				+ "Peso: " + peso + "\n"
				+ "Estado salud: " + estadoSalud + "\n"
				+ "Requiere refugio: " + requiereRefugio + "\n";
	}
	
	// ==============
	// Comparable
	// ==============

	@Override
	public int compareTo(Animal o) {
		//Si el peso es igual compara por nombre
		if (Double.compare(peso, o.peso) == 0) {
			return this.nombre.compareToIgnoreCase(o.nombre);
		}
		//Si el peso es distinto compara por peso.
		return Double.compare(peso, o.peso);
	}
	
}
