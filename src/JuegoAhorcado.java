import java.io.IOException;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
import java.io.FileReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class JuegoAhorcado {
	String ruta="src/Palabras.txt";
	
	public String[]cargarPalabras() {
		String ruta="./archivos/palabras.txt";
		String linea;
		String[]palabras=null;
		try {
			FileReader fr=new FileReader(ruta);
			BufferedReader br=new BufferedReader(fr);
			
			if((linea=br.readLine())!=null) {
				palabras=linea.split(",");
			}
		
		}catch(FileNotFoundException e) {
			System.out.println("No se encontro el archivo");	
		}catch(IOException e) {
			System.out.println("¡ERROR! En la salida ede datos");
		}
		
		
		return palabras;
	}
	
	public String elegirPalabra(String idioma) {
		Random r=new Random();
		
		String[]palabras=cargarPalabras();
		String palabra;
		int indiceIngles=0;
		int indicePalabra=0;
		
		for(int i=0; i<palabras.length; i++) {
			if(palabras[i].equalsIgnoreCase("INGLES")) {
				indiceIngles=i;
				break;
			}
		}
		
		if(idioma.equalsIgnoreCase("INGLES")) {
			
			indicePalabra=(indiceIngles+1)+r.nextInt(palabras.length-(indiceIngles+1));
			
		}else if(idioma.equalsIgnoreCase("ESPAÑOL")) {
			
			indicePalabra=r.nextInt(indiceIngles);
			
		}else {
			System.out.println("Ese idioma no se encuentra");
		}
		palabra=palabras[indicePalabra];
		
		return  (palabra);
	}
	
	public void inicioAhorcado(String palabra, Scanner sc) {
		String abecedario="ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
		Oportunidades op=new Oportunidades();
		Pila p=new Pila(abecedario.length());
		
		for(int i=0; i<abecedario.length(); i++) {
			p.insertar(abecedario.charAt(i));
		}
		
		System.out.println("\n=========== JUEGO AHORCADO ===========\n");
		System.out.println("Bienvenido--------!!");
		
		System.out.println("La palabra tiene ["+palabra.length()+"] letras");
		System.out.println("Tienes ["+op.getIntentos()+"] intentos");
		System.out.println("Letras disponibles: "+Arrays.toString(p.getLetras()));
		System.out.println(obtenerPalabraAdivinada(palabra, p.getLetrasUsadas()));
		
		while(op.getIntentos()>0 && !seAdivinoLaPalabra(palabra, p.getLetrasUsadas().toCharArray())) {
			
			boolean acerto=false;
			char letra;
			
			System.out.println("Ingresa una letra: ");
			letra=Character.toUpperCase(sc.next().charAt(0));
			
			for(int i=0; i<palabra.length(); i++) {
				
				if(letra==palabra.charAt(i)) {
					acerto=true;
					break;
				}
			}
			
			if(!acerto) {
				op.descontarIntentos();
			}
			
			p.eliminar(letra);
			
			
			
			System.out.println(obtenerPalabraAdivinada(palabra, p.getLetrasUsadas()));
			
		}
	}
	
	public boolean seAdivinoLaPalabra(String palabra, char[]letrasIngresadas) {
		
		for (int i = 0; i < palabra.length(); i++) {
	        char letra = palabra.charAt(i);
	        boolean letraEncontrada = false;

	       
	        for (int j = 0; j < letrasIngresadas.length; j++) {
	            if (letra == letrasIngresadas[j]) {
	                letraEncontrada = true;
	                break; 
	            }
	        }  
	        if (!letraEncontrada) {
	            return false; 
	        }
	    }
        return true;
	}
	
	
	public String obtenerPalabraAdivinada(String palabra, String letras) {
		String[]espacios=new String[palabra.length()];
		String palabraResult="";
		
		for(int i=0; i<espacios.length; i++) {
			espacios[i]="__ ";
		}
		
		for(int i=0; i<palabra.length(); i++) {
			
			for(int j=0; j<letras.length(); j++) {
				if(palabra.charAt(i)==letras.charAt(j)) {
					espacios[i]=palabra.charAt(i)+" ";
					break;
				}
			}
		}
		
		for(int i=0; i<espacios.length; i++) {
			palabraResult+=espacios[i];
		}
		return palabraResult;
	}
	



}
