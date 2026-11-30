import java.io.IOException;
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
	



}
