package es.zoo.logica;

import java.util.Iterator;
import java.util.List;

public class Habitat {

	// ==============
	// Atributos
	// ==============
	
	private String nombre;
	private double nivelSeguridad;
	private boolean esInterior;
	private List<Animal> animales;
	private EmpleadoZoo responsable;
	
	// ==============
	// Constructores
	// ==============
	
	public Habitat() {
	}


	public Habitat(String nombre, double nivelSeguridad, boolean esInterior, List<Animal> animales,
			EmpleadoZoo responsable) {
		this.nombre = nombre;
		validarNivelSeguridad(nivelSeguridad);
		this.esInterior = esInterior;
		this.animales = animales;
		this.responsable = responsable;
	}

	// ==============
	// Getters
	// ==============

	public String getNombre() {
		return nombre;
	}


	public double getNivelSeguridad() {
		return nivelSeguridad;
	}


	public boolean isEsInterior() {
		return esInterior;
	}


	public List<Animal> getAnimales() {
		return animales;
	}


	public EmpleadoZoo getResponsable() {
		return responsable;
	}
	
	// ==============
	// Setters
	// ==============


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public void setNivelSeguridad(double nivelSeguridad) {
		validarNivelSeguridad(nivelSeguridad);
	}


	public void setEsInterior(boolean esInterior) {
		this.esInterior = esInterior;
	}


	public void setAnimales(List<Animal> animales) {
		this.animales = animales;
	}


	public void setResponsable(EmpleadoZoo responsable) {
		this.responsable = responsable;
	}
	
	// ==============
	// Validaciones
	// ==============
	
	private void validarNivelSeguridad (double nivelSeguridad) {
		if (nivelSeguridad > 0 && nivelSeguridad <= 100) {
			this.nivelSeguridad = nivelSeguridad;
		} else {
			System.out.println("El nivel de seguridad ha de estar entre 0 y 100");
			this.nivelSeguridad = 1;
		}
	}
	
	// ==============
	// Metodos
	// ==============
	
	public boolean anadirAnimal (Animal a) {
		if ((a.estadoSalud.equalsIgnoreCase("malo") && nivelSeguridad < 3) ||
				(a.peso > 300 && !esInterior)) {
			System.out.println("No se puede añadir el animal");
			return false;
		} else {
			System.out.println("Animal añadido");
			animales.add(a);
			return true;
		}
	}
	
	public String listarAnimales() {
		String descripcion = "";
		if (!animales.isEmpty()) {
			for (int i = 0; i < animales.size(); i++) {
				descripcion += animales.get(i).nombre;
				if (i < animales.size()-2) {
					descripcion += ", ";
				} else if (i== animales.size()-2) {
					descripcion += " y ";
				}
			}
		}
		return descripcion;
	}
	
	public void eliminarAnimalesFragiles () {
		Iterator<Animal> iterador = animales.iterator();
		while (iterador.hasNext()) {
			Animal animal = (Animal) iterador.next();
			if (animal.estadoSalud.equalsIgnoreCase("malo") ||
				animal.peso < 1	) {
				iterador.remove();
				continue;
			}
			if (animal instanceof Reptil) {
				Reptil r = (Reptil) animal;
				if (r.isNecesitaCalorExtra() && nivelSeguridad < 4) {
					iterador.remove();
				}
				
			}
		}
	}
	
	public void eliminarPorRangos (double pesoMin, double pesoMax, int edadMin, int edadMax, List<Animal> seleccionados) {
		if (pesoMin >= 0 && pesoMin <= pesoMax && edadMin >= 0 && edadMin <= edadMax && edadMax <= 120) {
			Iterator<Animal> iterador = animales.iterator();
			while (iterador.hasNext()) {
				Animal animal = (Animal) iterador.next();
				if (animal.peso >= pesoMin && animal.peso <= pesoMax &&
					animal.edad >= edadMin && animal.edad <= edadMax) {
					seleccionados.add(animal);
					iterador.remove();
				}
			}
		}
	}

	// ==============
	// toString
	// ==============
	
	@Override
	public String toString() {
		return "Habitat [nombre=" + nombre + ", nivelSeguridad=" + nivelSeguridad + ", esInterior=" + esInterior
				+ ", animales=" + animales + ", responsable=" + responsable + "]";
	}
	
	
}
