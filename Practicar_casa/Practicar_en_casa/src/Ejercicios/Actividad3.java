package Ejercicios;

import java.util.Scanner;

public class Actividad3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números vas a introducir?: ");
        int n = sc.nextInt();

        int[] numeros = new int[n];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número: ");
            numeros[i]=sc.nextInt();
        }

        int sumaPos = 0, contPos = 0;
        int sumaNeg = 0, contNeg = 0;
        int ceros = 0;

        for (int i = 0; i < numeros.length; i++) {
        	if(numeros[i]>0) {
        		sumaPos+=numeros[i];
        		contPos++;
        	}else if(numeros[i]<0) {
        		sumaNeg+=numeros[i];
        		contNeg++;
        	}else {
        		ceros++;
        	}
        }
        if (contPos > 0) {
            double mediaPos = (double) sumaPos / contPos;
            System.out.println("Media de positivos: " + mediaPos);
        } else {
            System.out.println("No hay positivos.");
        }
        if (contNeg > 0) {
            double mediaNeg = (double) sumaNeg / contNeg;
            System.out.println("Media de negativos: " + mediaNeg);
        } else {
            System.out.println("No hay negativos.");
        }
        if(ceros> 0) {
        	System.out.println("Hay " +ceros+ " ceros.");
        }
    }
}