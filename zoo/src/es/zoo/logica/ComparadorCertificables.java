package es.zoo.logica;

import java.util.Comparator;

import es.zoo.externos.Certificable;
import es.zoo.externos.InformeVeterinario;

public class ComparadorCertificables implements Comparator<Certificable>{

	@Override
	public int compare(Certificable o1, Certificable o2) {
		
		if (o1 instanceof InformeHabitat && o2 instanceof InformeVeterinario) {
			InformeHabitat ih = (InformeHabitat) o1;
			InformeVeterinario iv = (InformeVeterinario) o2;
			return ih.getTitulo().compareToIgnoreCase(iv.getTitulo());
		} 
		
		if (o2 instanceof InformeHabitat && o1 instanceof InformeVeterinario) {
			InformeHabitat ih = (InformeHabitat) o2;
			InformeVeterinario iv = (InformeVeterinario) o1;
			return ih.getTitulo().compareToIgnoreCase(iv.getTitulo());
		} 
		
		if (o1 instanceof InformeHabitat && o2 instanceof InformeHabitat) {
			InformeHabitat ih = (InformeHabitat) o1;
			InformeHabitat iv = (InformeHabitat) o2;
			return ih.getTitulo().compareToIgnoreCase(iv.getTitulo());
		} 
		
		if (o1 instanceof InformeVeterinario&& o2 instanceof InformeVeterinario) {
			InformeVeterinario ih = (InformeVeterinario) o1;
			InformeVeterinario iv = (InformeVeterinario) o2;
			return ih.getTitulo().compareToIgnoreCase(iv.getTitulo());
		}
		
		return 0;
	}

}
