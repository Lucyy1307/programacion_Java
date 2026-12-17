package Tema6_Arrays.A;

import java.util.Scanner;

public class Ejercicio13 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] vector;
        double paso, valor;
        int tamanio;

        System.out.println("¿Qué valor inicial quieres?");
        valor = sc.nextDouble();
        System.out.println("¿Que paso tiene que tener?");
        paso = sc.nextDouble();
        System.out.println("¿Cuantos valores quieres?");
        tamanio = sc.nextInt();
        vector = new double[tamanio];

        for (int i = 0; i < vector.length; i++) {
            vector[i] = valor;
            valor = valor + paso;
        }

        System.out.print("Los valores son [");
        for (double valores : vector) {
            System.out.print(valores + ", ");
        }
        System.out.println("]");
    }
}
