package Tema6_Arrays.A;

import java.util.Scanner;

public class Ejercicio14 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] number = new int[11];

        for (int i = 0; i < number.length; i++) {
            number[i] = i;
            for (int j = 0; j < i; j++) {
                System.out.println(number[i]);
            }
        }
    }
}