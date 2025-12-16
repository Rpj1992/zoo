package es.zoo.logica;

import java.util.Comparator;

public class AnimalActividadComparator implements Comparator<Animal>{

	@Override
	public int compare(Animal o1, Animal o2) {
		
		return Double.compare(o1.nivelActividad(), o2.nivelActividad());
	}
	
	

}
