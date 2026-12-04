package Ejercicios;

import java.util.Scanner;

import java.util.Arrays;
public class Actividad4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduzca longitud de la clave: ");
        int n = sc.nextInt();

        int[] secreta = new int [n];   // un array de n casillas
        boolean acertado = false;
        int[] intento = new int[n];
        
        for (int i = 0; i < secreta.length; i++) {
        	secreta[i] = (int) (Math.random() * 5) + 1;   // guarda un aleatorio del 1 al 5 en la casilla
        }
        while (!acertado) {
        System.out.println("Intente acertarla (un número y Enter):");
        // Solo para probar (luego se borra)

        for (int i = 0; i < intento.length; i++) {
        	intento[i] = sc.nextInt();   // guarda en el intento lo que teclee el jugador
        }
        for (int i = 0; i < secreta.length; i++) {
            if ( intento[i] > secreta[i] ) {
                System.out.println(intento[i] + " -Tu numero es mayor");
            } else if (  intento[i] < secreta[i] ) {
                System.out.println(intento[i] + " -Tu numero es menor");
            } else {
                System.out.println(intento[i] + " -Tu numero es igual");
            }
        }
        if (Arrays.equals(secreta, intento)) {
            acertado=true;
            
    }
}
        System.out.println("¡Has abierto la cámara secreta!");
    }
}