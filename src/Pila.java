import java.util.Arrays;

public class Pila {
	private String letrasUsadas;
	private char letras[];
	private int cima;
	
	
	
	public Pila(int tam) {
		letras=new char[tam];
		cima=-1;
	}
	
	
	public String getLetrasUsadas() {
		return letrasUsadas;
	}
	public char[] getLetras() {
		return letras;
	}


	public void insertar(char dato) {
		if(!verificarPilaLlena()) {
			cima++;        
			letras[cima]=dato;
		}
	}
	
	public boolean verificarPilaLlena() {
		return cima==letras.length-1;
	}
	
	
	public boolean eliminar(char letra) {   
		boolean repetida=false;                                     ///Se llama en el main para pasar la letra
		if(!verificarPilaVacia()) {
			
			for(int i=0; i<=cima; i++) {
				if(letras[i]==letra) {
					repetida=true;
					letrasUsadas+=""+letras[i]+",";
					letras[i]=' ';
				
				
				for(int j=i; j<cima; j++) {
					letras[j]=letras[j+1];
				}
				cima--;
				break;
				}
			}
			
		}else {
			
		
		}
		return repetida;
	}
	
	public boolean verificarPilaVacia(){
		return cima==-1;
	}
	
	public void mostrarDatos() {                          ///este se llama en el juegoAhorcado
		System.out.println(Arrays.toString(letras));
	}

}
