package es.zoo.app;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import es.zoo.logica.*;
import es.zoo.externos.*;

public class MainZoo {
	
	public static void inicializarEjercicio(int numero) {
		
		System.out.println("===============");
		System.out.println("Ejercicio nº B"+numero);
		System.out.println("===============");
		
	}

	public static void main(String[] args) {

		// EMPLEADOS
		Cuidador cuidador1 = new Cuidador("Luis", 28, "12345678A", LocalDate.of(2018, 5, 10), 8, true, "mañana");
		Cuidador cuidador2 = new Cuidador("Marta", 45, "87654321B",LocalDate.of(2000, 3, 14), 5, false, "tarde");
		Veterinario vet1 = new Veterinario("Raul", 52, "11223344C",LocalDate.of(1995, 1, 20), "Mamíferos", true, "noche");
		
		// ANIMALES (Mamíferos)
		Mamifero leon= new Mamifero("Leon", 12, 190, "bueno",false, 120, true);
		Mamifero tigre = new Mamifero("Tigre", 7,220, "regular", false, 90, false);
		Mamifero panda = new Mamifero("Panda", 5,100, "malo",true, 101, false);
		
		// ANIMALES (Aves)
		Ave aguila = new Ave("Águila", 5, 6,"bueno", false, 2.1, true);
		Ave loro= new Ave("Loro", 1, 0.8,"regular", false, 0.5, false);
		Ave buho= new Ave("Búho",9, 1.4,"bueno",false, 0.9, true);
		
		// ANIMALES (Reptiles)
		Reptil iguana= new Reptil("Iguana",3,4,"regular", false, 30, false);
		Reptil cobra= new Reptil("Cobra",11,3,"malo",true, 27, true);
		Reptil serpiente = new Reptil("Serpiente", 6, 2.2, "bueno",false, 22, false);
		
		// HÁBITATS (listas iniciales)
		List<Animal> listaSelva = new ArrayList<>(Arrays.asList(leon,tigre, aguila, panda));
		List<Animal> listaDesierto = new ArrayList<>(Arrays.asList(cobra, iguana, loro));
		Habitat selva = new Habitat("Selva Tropical", 65, true, listaSelva,cuidador1);
		Habitat desierto = new Habitat("Zona Desértica", 25, false, listaDesierto, cuidador2);
		
		// CERTIFICABLES (JAR externo y proyecto principal)
		InformeVeterinario iv1 = new InformeVeterinario("Revisión Mamíferos", 2020, true, "CITES");
		InformeVeterinario iv2 = new InformeVeterinario("Control Aves", 2015, false, "UNEP");
		InformeHabitat ih1 = new InformeHabitat("Inspección OK", true, selva, "UNEP");
		
		// COLECCIONES DE APOYO
		List<Animal> todos = new ArrayList<>(Arrays.asList(leon, tigre, panda, aguila, loro, buho, iguana, cobra, serpiente));
		List<Animal> adultos = new ArrayList<>();
		List<Ave> avesCantoras = new ArrayList<>();
		List<Animal> seleccionados = new ArrayList<>(); // para eliminarPorRangos
		Comparator<Animal> cmpActividad = new AnimalActividadComparator();
		
		inicializarEjercicio(1);
		List<Ave> aves = new ArrayList<Ave>(Arrays.asList(aguila, loro, buho));
		
		Iterator<Ave> iterador = aves.iterator();
		while (iterador.hasNext()) {
			Ave ave = (Ave) iterador.next();
			if (ave.isCanta()) {
				avesCantoras.add(ave);
			}
		}
		
		if (!avesCantoras.isEmpty()) {
			for (Ave ave : avesCantoras) {
				System.out.println(ave);
			}
		} else {
			System.out.println("Ninguna");
		}
		
		inicializarEjercicio(2);
		System.out.println(cuidador1.toString());
		System.out.println(aguila.toString());
		
		inicializarEjercicio(3);
		System.out.println("Leon vs Tigre: "+leon.compareTo(tigre));
		System.out.println("Leon vs Aguila: "+leon.compareTo(aguila));
		System.out.println("leon vs cobra: "+leon.compareTo(cobra));
		
		inicializarEjercicio(4);
		System.out.println("Leon ========");
		System.out.println(leon.costeAlimento());
		System.out.println(leon.tipoDieta());
		System.out.println(leon.necesitaVitaminas());
		
		System.out.println("Loro ========");
		System.out.println(loro.costeAlimento());
		System.out.println(loro.tipoDieta());
		System.out.println(loro.necesitaVitaminas());
		
		System.out.println("Cobra ========");
		System.out.println(cobra.costeAlimento());
		System.out.println(cobra.tipoDieta());
		System.out.println(cobra.necesitaVitaminas());
		
		inicializarEjercicio(5);
		System.out.println("Listar selva antes de intentar añadir animales:");
		System.out.println(selva.listarAnimales());
		System.out.println("Añadir panda a selva");
		selva.anadirAnimal(panda);
		System.out.println("Listar selva despues de añadir panda:");
		System.out.println(selva.listarAnimales());

		inicializarEjercicio(6);
		System.out.println("Mostrar animales de desierto antes: "+ desierto.listarAnimales());
		desierto.eliminarAnimalesFragiles();
		System.out.println("Mostrar animales de desierto despues: "+ desierto.listarAnimales());
		
		inicializarEjercicio(7);
		selva.anadirAnimal(loro);
		selva.anadirAnimal(iguana);
		System.out.println("Mostrar animales de selva antes: "+ selva.listarAnimales());
		selva.eliminarPorRangos(1, 5, 1, 10, seleccionados);
		System.out.println("Mostrar animales de selva despues: "+ selva.listarAnimales());
		
		System.out.println("Elimina a iguana que es el unico que cumple con los rangos");
		for (Animal a : seleccionados) {
			System.out.println(a);
		}
		
		
		inicializarEjercicio(8);
		System.out.println("Mostrar lista antes de ordenar");
		for (Animal a : todos) {
			System.out.println(a);
		}
		
		todos.sort(cmpActividad);
		System.out.println("Mostrar lista despues de ordenar");
		for (Animal a : todos) {
			System.out.println(a);
		}
		
		
		inicializarEjercicio(9);
		System.out.println("iv1: ");
		System.out.println(iv1.getOrganismo()+" "+iv1.esValido()+" "+iv1.nivelControl());
		System.out.println("iv2: ");
		System.out.println(iv2.getOrganismo()+" "+iv2.esValido()+" "+iv2.nivelControl());
		
		inicializarEjercicio(10);
		System.out.println("ih1: ");
		System.out.println(ih1.getOrganismo()+" "+ih1.esValido()+" "+ih1.nivelControl());
		List<Certificable> listaCertificables = new ArrayList<Certificable>(Arrays.asList(iv1, ih1));
		System.out.println("Antes de ordenar: ");
		System.out.println(listaCertificables);
		listaCertificables.sort(new ComparadorCertificables());
		System.out.println("Despues ordenar:");
		System.out.println(listaCertificables);
		
		inicializarEjercicio(11);
		System.out.println("Animales desierto antes de eliminar:");
		System.out.println(desierto.listarAnimales());
		Iterator<Animal> iterador2 = desierto.getAnimales().iterator();
		while (iterador2.hasNext()) {
			Animal animal = (Animal) iterador2.next();
			if (animal instanceof Reptil) {
				iterador2.remove();
			}
			
		}
		
		System.out.println("Animales desierto despues de eliminar");
		System.out.println(desierto.listarAnimales());
		
		inicializarEjercicio(12);
		Iterator<Animal> iterador3 = todos.iterator();
		while (iterador3.hasNext()) {
			Animal animal = (Animal) iterador3.next();
			if (animal.getEdad() >= 5) {
				adultos.add(animal);
			}
		}
		
		System.out.println("Lista de adultos");
		for (Animal animal : adultos) {
			System.out.println(animal);
		}
		
		inicializarEjercicio(14);
		System.out.println("Aguila vs Iguana: "+ aguila.compareTo(iguana));
		System.out.println("Cobra vs leon: "+ cobra.compareTo(leon));
		
		inicializarEjercicio(15);
		System.out.println("Habitat Selva:");
		System.out.println("nombre: "+selva.getNombre());
		System.out.println("Animales: "+selva.listarAnimales());
		System.out.println("Responsable: "+ selva.getResponsable().getNombre());
		
		System.out.println("Habitat Desierto:");
		System.out.println("nombre: "+desierto.getNombre());
		System.out.println("Animales: "+desierto.listarAnimales());
		System.out.println("Responsable: "+ desierto.getResponsable().getNombre());
		
	}

}
