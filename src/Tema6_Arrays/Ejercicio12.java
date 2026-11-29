package Tema6_Arrays;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio12 {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double[] value = new double[10];
        int position;
        double number;
        char selection = 'a';

        while (!(selection == 'c')) {
            System.out.println("a.Leer valores");
            System.out.println("b.Escribir valores");
            System.out.println("c.Salir del programa");
            System.out.print("Seleccione 1 de los siguientes = ");

            selection = sc.next().charAt(0);


            switch (selection) {
                    case 'a':
                        System.out.print("Los valores son los siguientes : [");
                        for (double values : value) {
                            System.out.print(values + ", ");
                        }
                        System.out.println("]");
                        break;

                    case 'b':
                        System.out.println("¿que valor quieres introducir?");
                        number = sc.nextDouble();
                        System.out.println("¿En que posicion lo quieres introducir? (0-9)");
                        position = sc.nextInt();
                        if (position < 0 || position > 10){
                            System.out.println("posicion inválida");
                            while (position < 0 || position > 10){
                                position = sc.nextInt();
                            }
                        }
                        value[position] = number;
                        break;

                    case 'c':
                        break;

                    default:
                        System.out.println("Valor inválido");
            }
        }
    }
}
