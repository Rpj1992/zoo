package es.zoo.logica;

public class Mamifero extends Animal implements Alimentable{
	
	// ==============
	// Atributos
	// ==============
	private double temperaturaCorporal;
	private boolean actividadNocturna;
	
	// ==============
	// Constructores
	// ==============
	
	public Mamifero() {
		super();
	}

	public Mamifero(String nombre, int edad, double peso, String estadoSalud, boolean requiereRefugio,
			double temperaturaCorporal, boolean actividadNocturna) {
		super(nombre, edad, peso, estadoSalud, requiereRefugio);
		validarTemperaturaCorporal(temperaturaCorporal);
		this.actividadNocturna = actividadNocturna;
	}
	
	
	
	// ==============
	// Getters
	// ==============
	
	public double getTemperaturaCorporal() {
		return temperaturaCorporal;
	}

	public boolean isActividadNocturna() {
		return actividadNocturna;
	}
	
	
	// ==============
	// Setters
	// ==============


	public void setTemperaturaCorporal(double temperaturaCorporal) {
		validarTemperaturaCorporal(temperaturaCorporal);
	}

	public void setActividadNocturna(boolean actividadNocturna) {
		this.actividadNocturna = actividadNocturna;
	}
	
	// ==============
	// Validaciones
	// ==============

	private void validarTemperaturaCorporal(double temperaturaCorporal) {
		if (temperaturaCorporal > 0) {
			this.temperaturaCorporal = temperaturaCorporal;
		} else {
			System.out.println("La temperatura no puede ser inferior a 0");
			this.temperaturaCorporal = 30;
		}
	}
	
	// ==============
	// Metodos
	// ==============
	
	@Override
	public double nivelActividad() {
		double nivel = temperaturaCorporal * 0.5;
		if (actividadNocturna) {
			nivel += 10;
		}
		
		return nivel -= edad * 0.3;
	}
	

	@Override
	public double costeAlimento() {
		return peso * 0.8;
	}

	@Override
	public String tipoDieta() {
		if (nombre.equalsIgnoreCase("leon") || nombre.equalsIgnoreCase("tigre")) {
			return "Carnivoro";
		}
		return "Herbivoro";
	}

	@Override
	public boolean necesitaVitaminas() {
		return edad < 2 || estadoSalud.equalsIgnoreCase("malo");
	}
	
	// ==============
	// Comparable
	// ==============

	@Override
	public int compareTo(Animal o) {
		if (o.getClass() == Mamifero.class) {
			Mamifero m = (Mamifero) o;
			if (Double.compare(m.nivelActividad(), nivelActividad()) == 0) {
				if (Integer.compare(edad, m.edad) == 0) {
					return this.nombre.compareToIgnoreCase(m.nombre);
				} else {
					return Integer.compare(edad, m.edad);
				}
			} else {
				return Double.compare(m.nivelActividad(), nivelActividad());
			}
		}
		return super.compareTo(o);
	}
	
	// ==============
	// toString
	// ==============

	@Override
	public String toString() {
		return super.toString() + 
				"Temperatura Corporal: " + temperaturaCorporal + "\n"
				+ "Actividad Nocturna: " + actividadNocturna + "\n"
				+ "======================";
	}
	
	
	

}
