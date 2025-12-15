package es.zoo.logica;

public class Ave  extends Animal implements Alimentable{
	
	// ==============
	// Atributos
	// ==============
	private double alturaVuelo;
	private boolean canta;
	
	// ==============
	// Constructores
	// ==============
	
	public Ave() {
		super();
	}

	public Ave(String nombre, int edad, double peso, String estadoSalud, boolean requiereRefugio, double alturaVuelo,
			boolean canta) {
		super(nombre, edad, peso, estadoSalud, requiereRefugio);
		validarAlturaVuelo(alturaVuelo);
		this.canta = canta;
	}
	
	// ==============
	// Getters
	// ==============

	public double getAlturaVuelo() {
		return alturaVuelo;
	}

	public boolean isCanta() {
		return canta;
	}
	
	// ==============
	// Setters
	// ==============

	public void setAlturaVuelo(double alturaVuelo) {
		validarAlturaVuelo(alturaVuelo);
	}

	public void setCanta(boolean canta) {
		this.canta = canta;
	}
	
	// ==============
	// Validaciones
	// ==============
	
	private void validarAlturaVuelo(double altura) {
		if (altura >= 0) {
			this.alturaVuelo = altura;
		} else {
			System.out.println("La altura no puede ser inferior a 0");
			this.alturaVuelo = 0;
		}
		
	}

	
	// ==============
	// Metodos
	// ==============
	
	@Override
	public double nivelActividad() {
		double nivel = alturaVuelo * 1.2;
		if (canta) {
			nivel += 8;
		}
		
		return nivel -= edad * 0.2;
	}
	

	@Override
	public double costeAlimento() {
		return peso * 0.05;
	}

	@Override
	public String tipoDieta() {
		if (alturaVuelo < 1.5) {
			return "granivoro";
		} else {
			return "carnivoro";
		}
	}

	@Override
	public boolean necesitaVitaminas() {
		return canta && edad < 3;
	}
	
	// ==============
	// Comparable
	// ==============

	@Override
	public int compareTo(Animal o) {
		if (o instanceof Ave) {
			Ave a = (Ave) o;
			int cmp = Double.compare(a.alturaVuelo, this.alturaVuelo);
			if (cmp != 0) {
				return cmp;
			}
			cmp = Boolean.compare(this.canta, a.canta);
			if (cmp != 0) {
				return cmp;
			}
			
			return Integer.compare(this.edad, a.edad);
		}
		return super.compareTo(o);
	}
	
	// ==============
	// toString
	// ==============

	@Override
	public String toString() {
		return super.toString()
				+"Altura Vuelo: " + alturaVuelo + "\n"
				+"Canta: " + canta + "\n"
				+"========================";
	}
	
	
	

	
	

}
