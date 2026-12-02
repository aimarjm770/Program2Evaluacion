package principal;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado=new Scanner(System.in);
		
		char opcion;


		do {
			System.out.println("Eliga su opcion del menu");
			System.out.println("Opcion A");			
			System.out.println("Opcion B");
			System.out.println("Opcion C");
			System.out.println("Opcion D");
			System.out.println("Opcion E");
			System.out.println("Opcion F");
			System.out.println("G=salir");
			opcion=teclado.nextLine().charAt(0);

			switch(opcion) {
			case 'A':
				MenuA(teclado);
			case 'B':
				MenuB(teclado);
			case 'C':
				MenuC(teclado);
			case 'D':
				MenuC(teclado);
			case 'E':
				MenuC(teclado);
			case 'F':
				MenuC(teclado);
			case 'G':
				MenuC(teclado);
			}

		}while(opcion!='G' && opcion!='g');
		System.out.println("Saliendo...");

		teclado.close();	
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

