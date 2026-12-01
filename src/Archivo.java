import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class Archivo {
	String ruta;
	
	public boolean verificarArchivo() {
	
		boolean vacio=true;
		ruta="src/Palabras.txt";
		File archivo=new File(ruta);
		String linea;
		
		try(BufferedReader br=new BufferedReader(new FileReader(archivo))){
			
			if ((linea = br.readLine()) != null && linea.replace(" ", "").length() > 0) {
			    vacio = false;
			}
			
		}catch(FileNotFoundException e){
			System.out.println("No se encontro el archivo");
		}catch(IOException e){
			System.out.println("Ocurrio un error con el archivo");
		}
		return vacio;
	}
	
	public void Ordenar(String[]Palabras) {
		
		for(int i=1; i<Palabras.length; i++) {
			String clave=Palabras[i];
			int j=i-1;
			
			while(j>=0 && Palabras[j].compareToIgnoreCase(clave)>0) {
				
				Palabras[j+1]=Palabras[j];
				j=j-1;
			}
			Palabras[j+1]=clave;
		}
	}
	public void llenarArchivo(String[]espanol, String[]ingles) {
		Ordenar(espanol); Ordenar(ingles);
		
		try(BufferedWriter bw=new BufferedWriter(new FileWriter(ruta))){
			
			for (int i = 0; i < espanol.length; i++) {
	            bw.write(espanol[i].toUpperCase()+",");
	        }
			
			bw.write("INGLES,");
			
			
			for (int i = 0; i < ingles.length; i++) {
	            bw.write(ingles[i].toUpperCase().replace(" ", "")+",");
	        }
			
			System.out.println("Archivo guardado correctamente");
			
		}catch(IOException e) {
			System.out.println("Error: "+ e.getMessage());
		}
	}
	
	public void vaciarArchivo() {
		
		File f=new File(ruta);
		
		if(f.exists()) {
			try(FileWriter fw=new FileWriter(ruta) ) {
				System.out.println("Se limpio el archivo");
			}catch(IOException e) {
				System.out.println("¡ERROR! al intentar vaciar el archivo");
			}
			
		}else {
			System.out.println("El archivo no existe");
		}
	}
	

		
		
	
}
