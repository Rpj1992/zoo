package es.zoo.logica;

public class Reptil extends Animal implements Alimentable {
	
	// ==============
	// Atributos
	// ==============
	private double velocidad;
	private boolean necesitaCalorExtra;
	
	// ==============
	// Constructore
	// ==============
	
	public Reptil() {
		super();
	}

	public Reptil(String nombre, int edad, double peso, String estadoSalud, boolean requiereRefugio, double velocidad,
			boolean necesitaCalorExtra) {
		super(nombre, edad, peso, estadoSalud, requiereRefugio);
		this.velocidad = velocidad;
		this.necesitaCalorExtra = necesitaCalorExtra;
	}
	
	// ==============
	// Getters
	// ==============

	public double getVelocidad() {
		return velocidad;
	}

	public boolean isNecesitaCalorExtra() {
		return necesitaCalorExtra;
	}

	// ==============
	// Setters
	// ==============
	
	public void setVelocidad(double velocidad) {
		this.velocidad = velocidad;
	}

	public void setNecesitaCalorExtra(boolean necesitaCalorExtra) {
		this.necesitaCalorExtra = necesitaCalorExtra;
	}
	
	// ==============
	// Metodos
	// ==============

	@Override
	public double nivelActividad() {
		double nivel = velocidad * 0.8;
		if (necesitaCalorExtra) {
			nivel += 11;
		}
		
		return nivel += peso * 0.1;
	}
	

	@Override
	public double costeAlimento() {
		return peso *0.03;
	}

	@Override
	public String tipoDieta() {
		return "insectivoro";
	}

	@Override
	public boolean necesitaVitaminas() {
		return necesitaCalorExtra || estadoSalud.equalsIgnoreCase("Regular");
	}
	
	// ==============
	// Comparable
	// ==============


	@Override
	public int compareTo(Animal o) {

		if (o instanceof Reptil) {
			Reptil r = (Reptil) o;
			
			int cmp = Double.compare(r.velocidad, this.velocidad);
			if (cmp != 0) {
				return cmp;
			}
			
			cmp = Boolean.compare(this.necesitaCalorExtra, r.necesitaCalorExtra);
			if (cmp != 0) {
				return cmp;
			}
			
			return Double.compare(this.peso, r.peso);
		}
		
		return super.compareTo(o);
	}
	
	// ==============
	// toString
	// ==============

	@Override
	public String toString() {
		return super.toString()
				+ "Velocidad: " + velocidad + "\n"
				+"Necesita Calor Extra: " + necesitaCalorExtra + "\n"
				+ "====================";
	}
	

}
