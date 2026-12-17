package Tema6_Arrays.A;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio16 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] number;

        for (int i = 0; i < 10; i++) {
            number = new int[i + 1];
            Arrays.fill(number, i + 1);
            System.out.println(Arrays.toString(number));
        }
    }
}