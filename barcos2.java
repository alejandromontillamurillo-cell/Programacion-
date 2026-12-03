package src.ud3.examen;

import java.util.Scanner;
import java.util.Random;

public class barcos2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        char[] mar = new char[15];

        // 1. Inicializar el mar con agua ('_')
        for (int i = 0; i < mar.length; i++) {
            mar[i] = '_';
        }

        // 2. Colocar 5 barcos aleatorios ('X')
        int barcosPorColocar = 5;
        int colocados = 0;
        while (colocados < barcosPorColocar) {
            int casilla = random.nextInt(mar.length);
            if (mar[casilla] == '_') {
                mar[casilla] = 'X';
                colocados++;
            }
        }

        // 3. Bucle principal del juego
        int hundidos = 0;
        int intentos = 0;

        while (hundidos < barcosPorColocar) {
            System.out.print("Dime una posición entre 0 y 14: ");
            int posicion = sc.nextInt(); // Leemos un número entero, no un char

            // Validar que el número esté dentro del rango del array
            if (posicion < 0 || posicion >= mar.length) {
                System.out.println("Posición no válida. Debe ser entre 0 y 14.");
                continue;
            }

            intentos++;

            // Comprobar si hay barco, agua o ya se había disparado ahí
            if (mar[posicion] == 'X') {
                System.out.println("¡Tocado y hundido!");
                mar[posicion] = 'H'; // Marcamos como hundido para no repetir
                hundidos++;
            } else if (mar[posicion] == 'H' || mar[posicion] == 'O') {
                System.out.println("Ya habías disparado en esa posición.");
            } else {
                System.out.println("¡Agua!");
                mar[posicion] = 'O'; // Marcamos agua disparada
            }
            
            System.out.println("Barcos hundidos: " + hundidos + " de " + barcosPorColocar + "\n");
        }

        System.out.println("¡Felicidades! Has hundido todos los barcos en " + intentos + " intentos.");
        sc.close();
    }
}
