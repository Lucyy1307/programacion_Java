package Tema6_Arrays.A;

import java.util.Scanner;

public class Ejercicio20 {
    static void main(String[] args) {
        int[] vector = new int[1000];
        Scanner sc = new Scanner(System.in);

        for (int i = 0 ; i < vector.length; i++){
            vector[i] = (int)(Math.random()*100);
        }
    }
}
