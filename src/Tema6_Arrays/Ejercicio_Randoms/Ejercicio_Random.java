package Tema6_Arrays.Ejercicio_Randoms;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio_Random {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] lista = new int[100];
        int[] iguales = new int[0];
        int buscador;

        do {
            System.out.print("¿Qué número quieres buscar? : ");
            buscador = sc.nextInt();
            if (buscador <= 0 || buscador >= 10) {
                System.out.println("Numero invalido prueba de nuevo");
            }
        } while (buscador <= 0 || buscador >= 10);

        for (int i = 0, j = 0; i < lista.length; i++) {
            lista[i] = (int) (Math.random() * 10);

            if (lista[i] == buscador) {
                iguales = Arrays.copyOf(iguales, j + 1);
                iguales[j] = i;
                j++;
            }
        }
        if (iguales.length == 0) {
            System.out.println("No se ha encontrado ningún número igual");
            System.exit(0);
        }

        System.out.print("Las posiciones son : ");
        for (int i = 0; i < iguales.length; i++) {
            System.out.print(iguales[i]);
            if (i + 1 != iguales.length) {
                if (i < iguales.length - 2) {
                    System.out.print(", ");
                } else {
                    System.out.print(" y ");
                }
            }
        }
    }
}
