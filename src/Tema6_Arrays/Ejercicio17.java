package Tema6_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio17 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] alpha = new int[10], beta = new int[10];
        int equalities = 0;
        boolean equal = false;

        System.out.println("Escribe la primera cadena de números");
        for (int i = 0; i < alpha.length; i++) {
            System.out.print("= ");
            alpha[i] = sc.nextInt();
        }

        System.out.println("Escribe la segunda cadena de números");
        for (int i = 0; i < beta.length; i++) {
            System.out.print("= ");
            beta[i] = sc.nextInt();
        }

        if (Arrays.equals(alpha, beta)) {
            System.out.println("Ambas cadenas son iguales");
        }
    }
}
