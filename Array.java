package src.ud3.examen;

import java.util.Arrays;

public class Array {
	static void colores() {
		String[] colores= {"Rojo","Verde","Azul"};
		System.out.println("Referencia: "+colores);
		System.out.println("Sin ordenar: "+Arrays.toString(colores));
		Arrays.sort(colores);
		System.out.println("Ordenado: "+Arrays.toString(colores));
	
for(int i=0;i<colores.length;i++) {
	  
	}
}
	static void nombres() {

		String [] nombres=new String[4];
		String [] chicas= {"Berta","Ana"};
		
		nombres[0]="Berta";
		nombres[0]="Manuel";
		nombres[0]="Ana";
		nombres[0]="Paco";
		
		System.out.println("Primer elemento:"+nombres[0]);
		Arrays.sort(nombres);
		
		System.out.println("Primer elemento tras sort():"+nombres[0]);
	}
	public static void main(String[] args) {
	
		int[] naturales= {2,4,6,8};
		int suma=0;
			for(int i=0;i<naturales.length;i++) {
				System.out.println("i="+i+":"+naturales[i]);
				suma+=naturales[i];
			}
			System.out.println("La suma es: "+suma);
			
			nombres();
	}
	
}
