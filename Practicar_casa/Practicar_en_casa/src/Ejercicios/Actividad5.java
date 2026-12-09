package Ejercicios;
import java.util.Arrays;
import java.util.Scanner;

public class Actividad5 {

    static int[] leerTabla(Scanner sc) {
        int[] tabla = new int[6];
        for (int i = 0; i < tabla.length; i++) {
            System.out.print("Número: ");
            tabla[i]=sc.nextInt();   // guarda en la casilla i lo que teclee el usuario
        }
        return tabla;
    }

    static void ordenar(int[] tabla) {
        Arrays.sort(tabla);
    }

    static void mostrar(int[] tabla) {
        for (int i = 0; i < tabla.length; i++) {
            System.out.print(tabla[i]+ " ");;   // imprime la casilla i seguida de un espacio
        }
        System.out.println();
    }
    
    static int[] fusionar(int[] t1, int[] t2) {
        int[] resultado = new int[t1.length + t2.length];
        int i = 0, j = 0;

        for (int k = 0; k < resultado.length; k++) {
            if (j >= t2.length || (i < t1.length && t1[i] < t2[j])) {
                resultado[k] = t1[i++];
            } else {
                resultado[k] = t2[j++];
            }
        }
        return resultado;
    }

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Primera serie:");
        int[] tabla1 = leerTabla(sc);
        ordenar(tabla1);
        mostrar(tabla1);

        System.out.println("Segunda serie:");
        int[] tabla2 = leerTabla(sc);   // igual que la de arriba
        ordenar(tabla2);
        mostrar(tabla2);
        
        int[] tabla3 = fusionar(tabla1, tabla2);
        System.out.println("Fusionada:");
        mostrar(tabla3);
    }
}