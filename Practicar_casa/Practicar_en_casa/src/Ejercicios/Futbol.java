package src.ud3.examen;

import java.util.Scanner;

public class Futbol {
	//String nombrePichichi=pichichi(jugadores,goles);
	  //Syso(nombre)
		static String pichichi(String[] jugadores, int[] goles) {  //["pedri","juan"]  [1,2] 
			String nombre="";
			int max_goles=0;
			
			for(int i=0; i<goles.length; i++) { //recorre el array
				if(goles[i]>max_goles) {    // 1>0 ? si 
					nombre=jugadores[i];
					max_goles=goles[i];
				}
			}
			return nombre;
		}

 	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		final int Max_Jugadores=3;
		
		String[] jugadores=new String[Max_Jugadores];
		int[] goles= new int[Max_Jugadores];
		
		for(int i=0; i<jugadores.length;i++) {
			
			System.out.println("Jugadores: ");
			jugadores[i]=sc.next();
			
			System.out.println("Goles: ");
			goles[i]=sc.nextInt();
		}
		for(int i=0; i<jugadores.length;i++) {
			
			System.out.printf("Jugador: %s goles: %d%n",jugadores[i],goles[i]);
		}
		System.out.println("Pichichi: "+pichichi(jugadores,goles));
		}
	}
