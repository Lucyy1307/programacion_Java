package Tema6_Arrays.Ejercicio_Randoms;


import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio_ClinicaDental {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int LARGO_LISTA = 4;
        String[] listaEspera = new String[LARGO_LISTA];
        String menu =
                """
                        \s
                         ======== Clínica Ontodológica // Daniel Moreno ========\s
                         1-Nuevo paciente\s
                         2-Ver lista de pacientes\s
                         3-Recibir nuevo paciente\s
                         4-Nueva urgencia\s
                         0-Salir""";

        String nombre;
        String nombreUrgencia;
        String consulta = null;
        int opcion = 7;
        int urgencia = 0;
        boolean relleno = false;


        while (opcion != 0) {
            do {
                System.out.print(menu);
                System.out.printf("%n %30s", "Introduzca su opción : ");
                opcion = sc.nextInt();

                if (opcion < 0 || opcion > 4) {
                    System.out.println("Opción no válida");
                }
            } while (opcion < 0 || opcion > 4);

            switch (opcion) {
                case 1:
                    System.out.print("Introduce tu nombre : ");
                    sc.nextLine();
                    nombre = sc.nextLine();

                    for (int i = 0; i < listaEspera.length; i++) {
                        if (listaEspera[i] == null) {
                            listaEspera[i] = nombre;
                            break;
                        } else {
                            if (i == listaEspera.length - 1) {
                                System.out.printf("%nNo hay espacio en la lista de espera, si es urgente seleccione 4, si no espere a que la lista disminuya");
                            }
                        }
                    }
                    break;

                case 2:
                    if (consulta == null) {
                        System.out.println("No hay pacientes en consulta");
                    } else {
                        System.out.println("En consulta : " + consulta);
                    }

                    if (listaEspera[0] == null) {
                        System.out.println("No existen pacientes en la lista de espera");
                    } else {
                        System.out.println("En lista de espera : " + Arrays.toString(listaEspera));
                    }

                    break;

                case 3:
                    if (listaEspera[0] != null) {
                        consulta = listaEspera[0];
                        for (int i = 0; i < listaEspera.length; i++) {
                            if (i == 0) {
                                continue;
                            }
                            listaEspera[i - 1] = listaEspera[i];
                            listaEspera[i] = null;
                        }
                    } else {
                        System.out.println("La lista de espera esta vacía, no hay pacientes");
                    }
                    for (String espera : listaEspera) {
                        if (espera != null) {
                            relleno = true;
                        } else {
                            relleno = false;
                        }
                    }
                    if (!relleno) {
                        listaEspera = Arrays.copyOf(listaEspera, (listaEspera.length - 1));
                    }
                    urgencia--;
                    break;

                case 4:
                    System.out.print("\nIntroduce tu nombre : ");
                    sc.nextLine();
                    nombre = sc.nextLine();

                    for (String espera : listaEspera) {
                        if (espera != null) {
                            relleno = true;
                        } else {
                            relleno = false;
                        }
                    }
                    if (relleno) {
                        listaEspera = Arrays.copyOf(listaEspera, (listaEspera.length + 1));
                        relleno = false;
                    }

                    for (int i = 0; i < listaEspera.length; i++) {
                        if (i == 0) {
                            continue;
                        }
                        if (i < listaEspera.length - urgencia) {
                            listaEspera[listaEspera.length - i] = listaEspera[listaEspera.length - i - 1];
                        }
                    }
                    listaEspera[urgencia] = nombre;
                    urgencia++;
                    break;
            }
        }
        System.out.println("Saliendo del programa, buenas tardes");
    }
}
