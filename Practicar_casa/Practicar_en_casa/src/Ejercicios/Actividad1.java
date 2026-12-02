package Ejercicios;

import java.util.Locale;

import java.util.Scanner;

public class Actividad1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Opcional: descomenta la siguiente línea si prefieres usar punto (.) en lugar de coma (,)
        // sc.useLocale(Locale.US);

        double[] numeros = new double[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Introduce el número decimal " + (i + 1) + ": ");
            numeros[i] = sc.nextDouble();
        }

        System.out.println("\nNúmeros introducidos en el mismo orden:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }

        sc.close();
    }
}

