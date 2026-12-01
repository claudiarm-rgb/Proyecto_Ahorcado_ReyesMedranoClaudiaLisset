import java.util.Scanner;

public class PruebaJuegoAhorcado {

	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		Archivo a=new Archivo();
		JuegoAhorcado ja=new JuegoAhorcado();
		
		System.out.println("============== Reglas del juego =============");
		System.out.println("1. Solo se podrá intentar adivinar 8 veces");
		System.out.println("2. Solo se puede ingresar una letra a la vez (A-Z)");
		System.out.println("3. Pierdes la oportunidad si la letra no esta en la palabra");
		System.out.println("4. El juego terminara cuando se adivine la palabra completa");
		System.out.println("5. Si se acaban las oportunidades sin adivinar la palabra pierdes");
		String opcion;
		System.out.println();
		
		do {
			System.out.println("////////////////// MENU DE OPERACIONES ///////////////////");
			System.out.println("1) Verificar archivo");
			System.out.println("2) Llenar Archivo con Palabras");
			System.out.println("3) Borrar Archivo");
			System.out.println("4) Jugar");
			System.out.println("5) Salir");
			System.out.println("Elige una opcion: ");
			opcion=sc.nextLine();
			
			switch(opcion) {
			case "1":
				if (a.verificarArchivo()) {
			        System.out.println("El archivo está vacío o no existe.");
			    } else {
			        System.out.println("El archivo ya tiene palabras guardadas.");
			    }
			    
				
			break;
			case "2":
				if(!a.verificarArchivo()) {
					System.out.println("el archivo ya tiene palabras cargadas");
					break;
				}
				String[]espanol;
				String[]ingles;
				System.out.println("------ Idiomas ------");
				System.out.println("* Ingles");
				System.out.println("* Español");
	
					System.out.println("Cantidad de palabras en Ingles: ");
					String num=sc.nextLine();
					System.out.println("Cantidad de palabras en Español");
					String num2=sc.nextLine();
					try {
						int cantidad=Integer.parseInt(num);
						int cantidad2=Integer.parseInt(num2);
						ingles=new String[cantidad];
						espanol=new String[cantidad2];
						
						System.out.println("\n--------------------- Palabras en Ingles ---------------------\n");
						for(int i=0; i<ingles.length; i++) {
							System.out.println("Palabra"+(i+1)+": ");
							ingles[i]=sc.nextLine();
						}
						System.out.println("\n--------------------- Palabras en Español --------------------\n");
						for(int i=0; i<espanol.length; i++) {
							System.out.println("Palabra"+(i+1)+": ");
							espanol[i]=sc.nextLine();
						}
						a.llenarArchivo(espanol, ingles);
					}catch(NumberFormatException e) {
						System.out.println("Error: el numero no es valido");
					}
				
			break;
			case "3":
				if(!a.verificarArchivo()) {
					a.vaciarArchivo();
					break;
				}
				System.out.println("no hay archivo para vaciar");
				
				
			break;
			case "4":
				if(a.verificarArchivo()) {
					System.out.println("primero debes llenar el archivo con palabras");
					break;
				}
				String palabra;
				System.out.println("Elige un idioma: ");
				String idioma=sc.nextLine();
				if(idioma.equalsIgnoreCase("Ingles") || idioma.equalsIgnoreCase("Español")) {
					palabra=ja.elegirPalabra(idioma);
					ja.inicioAhorcado(palabra, sc);
				}else {
					System.out.println("Idioma no disponible");
				}
				
			break;
			case "5":
				System.out.println("Saliendo ...");
			break;
			default: 
				
				System.out.println("Esa opcion no existe"+"\n");
			
			}
			
		}while(!opcion.equals("5"));
		
	}

}
