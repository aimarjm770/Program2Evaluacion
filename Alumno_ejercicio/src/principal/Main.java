package principal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Scanner;

import modelo.Alumno;
import modelo.Ciclo;


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		ArrayList<Alumno> alumnos= new ArrayList <Alumno>();
		Scanner teclado=new Scanner(System.in);
		alumnos.add(new Alumno("nif1","nombre1",null,Ciclo.DAW,true));
		alumnos.add(new Alumno("nif1","nombre1",null,Ciclo.DAM,false));
		alumnos.add(new Alumno("nif1","nombre1",null,Ciclo.DAW,false));
		
		for(Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
		}
		ModificarDatos( alumnos, teclado) ;
		
		int opcion;

		
		do {
			System.out.println("Eliga su opcion del menu");
			System.out.println("Opcion A");			
			System.out.println("Opcion B");
			System.out.println("Opcion C");
			System.out.println("Opcion D");
			System.out.println("Opcion E");
			System.out.println("Opcion F - dar de baja");
			System.out.println("G=salir");
			opcion=teclado.nextLine().charAt(0);
			teclado.nextLine();			
			switch(opcion) {
			
			case 'A':
				MenuA(teclado);
			case 'B':
				MenuB(teclado);
			case 'C':
				MenuC(teclado);
			case 'D':
				ModificarDatos( alumnos, teclado) ;
			case 'E':
				MenuC(teclado);
			case 'F':
				for(Alumno alumno : alumnos) {
					System.out.println(alumno.toString());
				}
				dardeBaja( alumnos, teclado) ;
			case 'G':
				MenuC(teclado);
			}

		}while(opcion!='G' && opcion!='g');
		System.out.println("Saliendo...");

		teclado.close();	
	}

	public static void ModificarDatos(ArrayList<Alumno> alumnos, Scanner sc) {
		
		
		System.out.println("Introduce el NIF del alumno: ");
		String nif = sc.nextLine();
		boolean encontrado = false;
		
		if(alumnos.isEmpty()) {
			System.out.println("AVISO: No hay un alumno con ese NIF registrado");
			return;
		}
		else {
			System.out.println("Existe un alumno con ese NIF");
		}
		
		for (Alumno alumno : alumnos) {
            if (alumno.getNif().equalsIgnoreCase(nif)) {
                encontrado = true;

                System.out.println("Introduce el nuevo NIF del alumno:");
                String nuevoNIF = sc.nextLine();
                alumno.setNif(nuevoNIF);
                
                System.out.println("Introduce el nuevo nombre del alumno:");
                String nuevoNombre = sc.nextLine();
                alumno.setNombre(nuevoNombre);

                System.out.println("Introduce la nueva fecha de nacimiento (AAAA-MM-DD):");
                LocalDate nuevaFechaN = LocalDate.parse(sc.nextLine());
                alumno.setFechanac(nuevaFechaN);

                System.out.println("Alumno modificado correctamente.");
                
            }
        }
		
		if(encontrado==false) {
			System.out.println("ERROR: No existe ningun alumno con ese NIF");
			return;
		}
		System.out.println("Borrado finalizado");
		for(Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
		}
	}
public static void dardeBaja(ArrayList<Alumno> alumnos, Scanner sc) {
		
		if(alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		}
		
		
		System.out.println("Introduce el NIF del alumno: ");
		String nif = sc.nextLine();
		boolean encontrado = false;
		
		ListIterator<Alumno> itAlumno = alumnos.listIterator();
		while(itAlumno.hasNext()) {
			Alumno alumno = itAlumno.next();
			
			if(alumno.getNif().equalsIgnoreCase(nif)) {
				encontrado=true;
				itAlumno.remove();
			}
		}
		
		if(encontrado==false) {
			System.out.println("ERROR: No existe ningun alumno con ese NIF");
			return;
		}
		System.out.println("Borrado finalizado");
		for(Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
		}
	}
	public static void MenuA(Scanner teclado) {
	teclado.nextLine();
	System.out.println("Introduce el DNI");
	String dni=teclado.nextLine();
	
	
	

	}public static void MenuB(Scanner teclado) {
		
	}
	public static void MenuC(Scanner teclado) {
		
	}

}

