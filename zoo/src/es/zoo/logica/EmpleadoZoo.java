package es.zoo.logica;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmpleadoZoo {
	
	// ==============
	//Constante de posibles turnos
	// ==============
	
	public static final List<String> TURNOS_VALIDOS = new ArrayList<>(Arrays.asList("Mañana",
																					"Tarde",
																					"Noche"));
	// ==============
	//Variables de cada instancia
	// ==============
	
	private String nombre;
	private int edad;
	private String dni;
	private LocalDate fechaAlta;
	private String turno;
	
	// ==============
	// Constructores
	// ==============
	
	public EmpleadoZoo() {
	}

	public EmpleadoZoo(String nombre, int edad, String dni, LocalDate fechaAlta, String turno) {
		validarNombre(nombre);
		validarEdad(edad);
		validarDni(dni);
		validarFechaAlta(fechaAlta);
		validarTurno(turno);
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

	public String getTurno() {
		return turno;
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

	public void setDni(String dni) {
		validarDni(dni);
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		validarFechaAlta(fechaAlta);
	}

	public void setTurno(String turno) {
		validarTurno(turno);
	}
	
	// ==============
	// Validadores
	// ==============
	
	private void validarNombre(String nombre) {
		if (nombre != null && !nombre.isEmpty()) {
			this.nombre = nombre;
		} else {
			System.out.println("El nombre no puede estar vacío. Nombre por defecto Paco");
			this.nombre = "Paco";
		}
	}
	
	private void validarEdad (int edad) {
		if (edad >= 18 && edad <= 65) {
			this.edad = edad;
		} else {
			System.out.println("La edad tiene que estar comprendida entre 18 y 65. Edad por defecto: 18");
			this.edad = 18;
		}
	}
	
	private void validarDni (String dni) {
		if (dni != null && dni.matches("\\d{8}`[A-Z]")) {
			this.dni = dni;
		} else {
			System.out.println("El DNI debe contener 8 digitos y una letra mayúscula");
			this.dni = "12345678A";
		}
	}
	
	private void validarFechaAlta (LocalDate fechaAlta) {
		
		if (fechaAlta != null) {
			if (fechaAlta.compareTo(LocalDate.now()) <= 0) {
				this.fechaAlta = fechaAlta;
			} else {
				System.out.println("La fecha no puede ser futura");
				this.fechaAlta = LocalDate.now();
			}
		} else {
			System.out.println("La fecha no puede ser null");
			this.fechaAlta = LocalDate.now();
		}
			
	}
	
	private void validarTurno (String turno) {
		
		if (turno != null && !turno.isEmpty()) {
			boolean esta = false;
			for (int i = 0; i < TURNOS_VALIDOS.size(); i++) {
				if (turno.equalsIgnoreCase(TURNOS_VALIDOS.get(i))) {
					esta = true;
					break;
				}
			}
			if (esta) {
				this.turno = turno;
			} else {
				System.out.println("El EmpleadoZoo ("+nombre+") no ha introducido un turno valido");
				this.turno = "";
			}
		} else {
			System.out.println("El EmpleadoZoo ("+nombre+") no ha introducido un turno valido");
			this.turno = "";
		}
		 
		
		
	}
	
	public boolean esAntiguo() {
		if (fechaAlta != null) {
			return Period.between(fechaAlta, LocalDate.now()).getYears() > 15 || edad > 55;
		} else {
			return edad > 65;
		}
		
	}

	@Override
	public String toString() {
		return "--------------\n"
				+ "EmpleadoZoo  "+ nombre.toUpperCase() + "\n"
				+ "DNI: " + dni+ "\n"
				+ "Edad: " + edad + "\n"
				+ "FechaAlta: " + fechaAlta + "\n"
				+ "Turno: " + turno + "\n";
	}
	
	

}
