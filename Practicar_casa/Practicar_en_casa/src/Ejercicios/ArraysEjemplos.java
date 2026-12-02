package src.ud3.examen;

import java.util.Arrays;


//Excepción propia
class LimitesException extends Exception {
public LimitesException(String mensaje) {
 super(mensaje); 
}}

public class ArraysEjemplos {
	public static void main(String[] args) {
		
		//edades();
		//naturales();
		 //nombres();
		 //colores();
		// notas();
		//caracteres();
		}	
	
	static void naturales() {	
		int [] naturales= {4,2,6,8};//Array de enteros, con posiciones de [0] a [3]. Ojo, naturales.length=4
		int suma=0;
		
		for (int i=0;i<naturales.length;i++) {
			System.out.println("i="+i+":"+naturales[i]);
			suma+=naturales[i];
		}
		System.out.println("la suma de todos los elementos del array es: "+suma);
		
		try {
			int posicionArray=2;
			valorNegativo(naturales,posicionArray); //Multiplica por -1 el valor de la posición del array indicada
		}catch (LimitesException e) {
		         System.out.println(e.getMessage());
		} 
		//Comprobamos que el método ha modificado nuestro array naturales
		System.out.println(Arrays.toString(naturales));
	
		Arrays.sort(naturales); 
		System.out.println("Después de ordenar: "+Arrays.toString(naturales));
		
	}
		
	static void valorNegativo(int [] numeros, int pos) throws LimitesException {
		if (pos>=numeros.length)
			throw new LimitesException("Error: Indice fuera de rango");
		else
			numeros[pos]*=-1; // equivalente a numeros[0]=numeros[0]*(-1);
	}
		
	static void nombres() {
		// Declaración del array (sin valores aún)
		String[] nombres= new String[4];
		
		String[] chicas= {"Berta","Ana"}; //Otra forma de inicializar el array.

		// Asignación de valores
		nombres[0] = "Berta";
		nombres[1] = "Ana";
		nombres[2] = "Carlos";
		nombres[3] = "Paco";


		System.out.println("Primer elemento:"+nombres[0]);
		Arrays.sort(nombres); //Ahora Ana pasa a la primera posición
		
		System.out.println("Primer elemento tras sort():"+nombres[0]);	
		
		//¿Funcionaría sort si cambiamos el tamaño del array nombres a 100?

	}
	
	static void colores() {
		// Array con valores definidos directamente
		String[] colores = {"Rojo", "Verde", "Azul"};
		
		System.out.println("Referencia al array en memoria: "+colores);
		System.out.println("Sin ordenar: "+Arrays.toString(colores));
		
		Arrays.sort(colores);
		System.out.println("Ordenado: "+Arrays.toString(colores));
		
		//Recorremos los elementos del array uno a uno
		for (int i = 0; i < colores.length; i++) {
		    System.out.println("Color [" + i + "]: " + colores[i]);
		}
		
		//Copiar un array en otro más grande
		String[] colores2 =Arrays.copyOf(colores, 6);
		colores2[3]="Naranja"; //Ahora sí puedo añadir un nuevo elemento
		
		//Comprobar si son iguales
		System.out.println("\n¿Son iguales los arrays:? "+Arrays.equals(colores,colores2));
		
		System.out.println("\n -----");
		
		//Otra forma de recorrer los elementos del array
		for (String color:colores2) {
			System.out.println("Color "+color);
		}
	}
	
	static void edades() {
		//Array de enteros
		
		int[] edades= {12,23,34};
		
		for (int i = 0; i < edades.length; i++) {
		    System.out.println("Edad " + i + ": " + edades[i]);
		}
	}
	
	static void notas() {
		//Array de Doubles (wrapper)
		Double[] notas= {3.7,6.2,9.25};
		Double[] aprobados= new Double[notas.length];
		
		System.out.println("\n -----");
		
		//Filtramos a un nuevo array los aprobados: Observa j
		int j=0;
		for (int i = 0; i < notas.length; i++) {
			if (notas[i]>=5.0) {
		        aprobados[j]=notas[i];
				j++;
			} 
			
		}
		System.out.println(Arrays.toString(aprobados));
		
		for (Double elemento:aprobados) {
			System.out.println("Aprobado: "+elemento);
		}

		//Observar qué sucede si fuese double en lugar de Double
		
		System.out.println("\n -----");}
	
	static void caracteres() {
		//Array de caracteres

		char [] vocales= {'a','e','i','o','u'};
		char [] letras= new char[30];
		
		letras[0]='a';
		letras[1]='b';
		
		System.out.println(Arrays.toString(letras)); 
		
		Arrays.fill(letras,'c'); //Rellena el array con el carácter indicado
		System.out.println(Arrays.toString(letras)); 
		
		for (char elemento:vocales) {
			System.out.println(elemento);
		}
	}
	
}
