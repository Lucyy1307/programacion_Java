package Tema6_Arrays.A;

import java.util.Arrays;

public class Ejercicio18 {
    static void main(String[] args) {
        int[] vector = new int[30];

        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random() * 10);
        }
        System.out.println(Arrays.toString(vector));
        Arrays.sort(vector);
        System.out.println(Arrays.toString(vector));
    }

}
