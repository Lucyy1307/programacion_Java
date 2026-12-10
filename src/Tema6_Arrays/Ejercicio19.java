package Tema6_Arrays;

import java.util.Collections;
import java.util.Scanner;
import java.util.Arrays;

public class Ejercicio19 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] puntuacion = new int[8];
        int[] orden = new int[8];
        for (int i = 0; i < puntuacion.length; i++) {
            System.out.println("Escribe tu puntuación");
            puntuacion[i] = sc.nextInt();
        }
        Arrays.sort(puntuacion);

        for (int i = 0; i < puntuacion.length; i++) {
            orden[((puntuacion.length - 1) - i)] = puntuacion[i];
        }
        System.out.println(Arrays.toString(orden));
    }
}