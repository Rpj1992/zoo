package es.zoo.logica;

import es.zoo.externos.Certificable;

public class InformeHabitat implements Certificable{
	
		// ==============
		// Atributos
		// ==============
		
		private String titulo;
		private boolean valido;
		private Habitat habitat;
		private String organismo;
		
		// ==============
		// Constructores
		// ==============
		
		public InformeHabitat() {
		}

		public InformeHabitat(String titulo, boolean valido, Habitat habitat,String organismo) {
			this.titulo = titulo;
			this.valido = valido;
			this.habitat = habitat;
			this.organismo = organismo;
		}

		// ==============
		// Getters
		// ==============
		
		public String getTitulo() {
			return titulo;
		}

		public boolean isValido() {
			return valido;
		}
		
		public Habitat getHabitat() {
			return habitat;
		}

		public String getOrganismo() {
			return organismo;
		}
		
		// ==============
		// Setters
		// ==============

		public void setTitulo(String titulo) {
			this.titulo = titulo;
		}

		public void setValido(boolean valido) {
			this.valido = valido;
		}
		
		public void setHabitat(Habitat habitat) {
			this.habitat = habitat;
		}

		public void setOrganismo(String organismo) {
			this.organismo = organismo;
		}
		
		// ==============
		// Metodos
		// ==============

		@Override
		public String organismo() {
			if (habitat.isEsInterior()) {
				return "MUNICIPAL";
			} else {
				return organismo.toUpperCase();
			}
		}

		@Override
		public boolean esValido() {
			return valido && habitat.getNivelSeguridad() >= 50 && habitat.getResponsable().esAntiguo();
		}

		@Override
		public String nivelControl() {
			if (habitat.isEsInterior() && habitat.getNivelSeguridad() >= 70) {
				return "ALTO";
			}
			if (habitat.getNivelSeguridad() >= 40 && habitat.getNivelSeguridad() <= 69) {
				return "MEDIO";
			}
			return "BAJO";
		}

		// ==============
		// toString
		// ==============
		
		@Override
		public String toString() {
			return "InformeHabitat [titulo=" + titulo + ", valido=" + valido + ", habitat=" + habitat + ", organismo="
					+ organismo + "]";
		}
		
		

}
