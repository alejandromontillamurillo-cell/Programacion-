package src.ud3.examen;
import java.util.Arrays;
import java.util.Scanner;

public class Aorcado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        char[] palabraAorcado = {'a', 'z', 'a', 'f', 'a', 't', 'a'};
        char[] huecos = new char[palabraAorcado.length];
        Arrays.fill(huecos, '_'); 
        
        int intentos = 10; 
        boolean palabraAdivinada = false;

        while (intentos > 0 && !palabraAdivinada) {
            
            for (int i = 0; i < huecos.length; i++) {
                System.out.print(huecos[i] + " ");
            }
            System.out.println("\nIntentos restantes: " + intentos);
            System.out.print("Introduce una letra: ");
            char letra = sc.nextLine().toLowerCase().charAt(0);
            
            boolean acierto = false;

            for (int i = 0; i < palabraAorcado.length; i++) {
                if (letra == palabraAorcado[i]) {
                    huecos[i] = letra;
                    acierto = true;
                }
            }  //Respuesta del programa dependiendo de si esta o no esta la letra.          
            if (acierto) {
                System.out.println("¡La letra está en la palabra!");
            } else {
                System.out.println("No está la letra.");
            }
            intentos--; //Siempre se le resta un intento.
            
            if (Arrays.equals(palabraAorcado, huecos)) {
                palabraAdivinada = true;                
            }
        }//El resultado final que ve el usuario.
         if (palabraAdivinada) {
            System.out.println("¡Felicidades! Has ganado. ");
        } else {
            System.out.println("Te has quedado sin intentos. Fin del juego. La palabra era: " + String.valueOf(palabraAdivinada));
        }
    }
}