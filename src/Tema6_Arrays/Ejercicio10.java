package Tema6_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio10 {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double[] medidas = new double[0];
        double max = -1, min = 9999, med = 0, introduc;
        int personas_Plus, personas_Minus, j = 0;

        System.out.println("Escribe -1 para acabar de introducir los datos");

        do {
            System.out.print("Medida = ");
            introduc = sc.nextDouble();

            if (introduc >= 0) {
                medidas = Arrays.copyOf(medidas, j + 1);
                medidas[j] = introduc;
                j++;
            }

            if (introduc <= 0 && introduc != -1) {
                System.out.println("Dato invalido");
            }

        } while (introduc != -1);

        for (int i = 0; i < medidas.length; i++) {
            max = Math.max(max, medidas[i]);
            min = Math.min(min, medidas[i]);
            med = med + medidas[i];
        }

        med = med / medidas.length;

        System.out.println("La altura máxima es = " + max);
        System.out.println("La altura mínima es = " + min);
        System.out.printf("La media de altura es = %.2f", med);
    }
}