package Tema6_Arrays.A;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio15 {
    static void main(String[] args) {
        int[] number;
        Scanner sc = new Scanner(System.in);
        int m, n;

        System.out.println("Introduce el numero de veces que quieres que se repita");
        n = sc.nextInt();
        number = new int[n];

        System.out.println("Introduce el número que quieres repetir");
        m = sc.nextInt();
        Arrays.fill(number, m);

        System.out.println(Arrays.toString(number));
    }
}
