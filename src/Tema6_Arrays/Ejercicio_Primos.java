package Tema6_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio_Primos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] lista;
        int[] primo = new int[0];
        int[] marcado = new int[0];
        int numEspacios;
        boolean comprobante = false;

        System.out.println("¿Como de largo quieres el array?");
        numEspacios = sc.nextInt();
        lista = new int[numEspacios];
        numEspacios = 0;

        for (int i = 2; i < lista.length + 2; i++) {
            lista[i - 2] = i;
        }

        for (int i = 0; i < lista.length; i++) {

            for(int j = 1; j <= marcado.length; j++){
                if (lista[i] % marcado[j-1] == 0) {
                    comprobante = true;
                    break;
                }
            }

            marcado = Arrays.copyOf(marcado, i + 1);
            marcado[i] = lista[i];

            if (!comprobante) {
                numEspacios++;
                primo = Arrays.copyOf(primo, numEspacios);
                primo[numEspacios - 1] = lista[i];
            }
            comprobante = false;
        }
        System.out.println("Los números primos son = " + Arrays.toString(primo));
    }
}
