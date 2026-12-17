package Tema6_Arrays.Ejercicio_Randoms;

import java.util.Scanner;

//El usuario introduce una palabra y el programa dice si es polindroma (Igual leida de derecho que del revés)
//ARENERA  ||  ACURRUCA  ||  SOMETEMOS  ||  La Ruta Natural

public class Ejercicio_palabras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fraseR;
        char[] char_;
        char[] charReves;
        String[] cajaPalabra;
        int lengh_;
        int igual = 0;

        System.out.println("¿Cuantas palabras/frases vas a introducir?");
        do {
            System.out.print("= ");
            lengh_ = sc.nextInt();
            sc.nextLine();
            if (lengh_ <= 0) {
                System.out.println("Valor incorrecto, introduce nuevamente");
            }
        } while (lengh_ <= 0);
        cajaPalabra = new String[lengh_];

        for (int i = 0, j = 0; i < cajaPalabra.length; i++) {
            System.out.print("Introduce espacio " + (i + 1) + " = ");
            cajaPalabra[i] = sc.nextLine();
            fraseR = cajaPalabra[i].toLowerCase()
                    .replace(" ", "")
                    .replace("á", "a")
                    .replace("é", "e")
                    .replace("í", "i")
                    .replace("ó", "o")
                    .replace("ú", "u");

            lengh_ = fraseR.length();
            charReves = new char[lengh_];
            char_ = fraseR.toCharArray();

            for (int h = 0; h < char_.length; h++) {
                charReves[char_.length - h - 1] = char_[h];
            }

            for (int h = 0; h < char_.length; h++) {
                if (char_[h] == charReves[h]) {
                    igual++;
                }
            }

            if (igual == char_.length) {
                System.out.println(cajaPalabra[i] + " es palíndroma");
            } else {
                System.out.println(cajaPalabra[i] + " no es palíndroma");
            }
            igual = 0;
        }
    }
}