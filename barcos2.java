package src.ud3.examen;
import java.util.Scanner;
import java.util.Random;

public class barcos2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Random random = new Random();
        char[] mar = new char[15];
        
        for (int i = 0; i < mar.length; i++) {
            mar[i] = '_';
        }
        int barcosPorColocar = 5;
        int colocados = 0;

        while (colocados < barcosPorColocar) {
            int casilla = random.nextInt(mar.length); 

            if (mar[casilla] == '_') {
               
            	mar[casilla] = 'X';
                colocados++; 
            }
        }
        System.out.println("Dime una pocicion entre 0-14 y te digo si has undido un barco o no: ");
        char pocicion=sc.next().toLowerCase().charAt(0);
        for (int i = 0; i < mar.length; i++) {
            
        }
    }
}
