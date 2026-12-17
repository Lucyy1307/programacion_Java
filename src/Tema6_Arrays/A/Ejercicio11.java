package Tema6_Arrays.A;

import java.util.Scanner;

public class Ejercicio11 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] normal = new int[101];
        int[] inverso = new int[101];

        for (int i = 0; i < normal.length; i++) {
            normal[i] = i;
            inverso[(inverso.length - 1) - i] = normal[i];
        }
        for (int normals : normal) {
            System.out.println(normals);
        }
        for (int inversos : inverso) {
            System.out.println(inversos);
        }
    }
}
