package com.hotmail.achozas9;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class NumerosLoterias {

    static Random aleatoriosLot = new Random();
    static Integer[] arrPrimitiva = new Integer[6];
    static int reintegro = aleatoriosLot.nextInt(0, 9);
    static int numeroClave = aleatoriosLot.nextInt(0, 10);
    static Integer[] arrElGordo = new Integer[5];
    static Integer[] arrEuromillones = new Integer[5];
    static Integer[] arrEstrellasEuromillones = new Integer[2];
    static Integer[] arrBonoloto = new Integer[6];

    public static void main(String[] args) {

        pintarInicio();
        numsPrimitiva();
        numsEuromillones();
        numsEstrellasEuromillones();
        numsElGordoDeLaPrimitiva();
        numsBonoloto();
        pintarFinal();
        nuevosNumeros();

    }

    public static void pintarInicio() {
        System.out.print("\n");
        String letrero = "  NÚMEROS PARA LA PRIMITIVA, EUROMILLONES Y OTRAS APUESTAS  ";
        int fila = 3;
        int columna = letrero.length() + 2;

        for (int f = 0; f < fila; f++) {
            for (int c = 0; c < columna; c++) {
                // Esquinas
                if (f == 0 && c == 0) {
                    System.out.print('\u250C'); // Esquina superior izquierda
                } else if (f == 0 && c == columna - 1) {
                    System.out.print('\u2510'); // Esquina superior derecha
                } else if (f == fila - 1 && c == 0) {
                    System.out.print('\u2514'); // Esquina inferior izquierda
                } else if (f == fila - 1 && c == columna - 1) {
                    System.out.print('\u2518'); // Esquina inferior derecha
                }
                // Bordes horizontales
                else if (f == 0 || f == fila - 1) {
                    System.out.print('\u2500'); // Borde horizontal
                }
                // Bordes verticales
                else if (c == 0 || c == columna - 1) {
                    System.out.print('\u2502'); // Borde vertical
                }
                // Mensaje centrado
                else if (f == 1 && c == 1) {
                    System.out.print(letrero); // Imprimir el mensaje
                }
            }
            System.out.println(); // Salto de línea al final de cada fila
        }
        System.out.println();

    }

    public static void pintarFinal() {
        System.out.println("Bienvenido/a,\nAquí tienes un pequeño generador de números automático para La Primitiva, El Gordo de la Primitiva, Euromillones y Bonoloto.\nEspero que tengas mucha suerte: " + "\n\n" +
                " - Los números de la BONOLOTO son: \t" + Arrays.toString(arrBonoloto) + "\n" +
                " - Los números de los EUROMILLONES son: " + Arrays.toString(arrEuromillones) + "  --------> Las Estrellas: " + Arrays.toString(arrEstrellasEuromillones) + "\n" +
                " - Los números de LA PRIMITIVA son: \t" + Arrays.toString(arrPrimitiva) + " -----> El Reintegro: " + reintegro + "\n" +
                " - Los números de EL GORDO DE LA PRIMITIVA SON son: \t" + Arrays.toString(arrElGordo) + " -----> El número clave: " + numeroClave + "\n\n");
    }

    public static boolean numRepetido(Integer[] arr, int numero) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].equals(numero)) return true;
        }
        return false;
    }

    public static Integer[] numsPrimitiva() {
        for (int i = 0; i < arrPrimitiva.length; i++) {
            int numeroAleatorio;
            do {
                numeroAleatorio = aleatoriosLot.nextInt(1, 50);
            } while (numRepetido(arrPrimitiva, numeroAleatorio));
            arrPrimitiva[i] = numeroAleatorio;
        }
        Arrays.sort(arrPrimitiva);
        return arrPrimitiva;
    }

    public static Integer[] numsEuromillones() {
        for (int i = 0; i < arrEuromillones.length; i++) {
            int numeroAleatorio;
            do {
                numeroAleatorio = aleatoriosLot.nextInt(1, 51);
            } while (numRepetido(arrEuromillones, numeroAleatorio));
            arrEuromillones[i] = numeroAleatorio;
        }
        Arrays.sort(arrEuromillones);
        return arrEuromillones;
    }

    public static Integer[] numsEstrellasEuromillones() {
        for (int i = 0; i < arrEstrellasEuromillones.length; i++) {
            int numeroAleatorio;
            do {
                numeroAleatorio = aleatoriosLot.nextInt(1, 13);
            } while (numRepetido(arrEstrellasEuromillones, numeroAleatorio));
            arrEstrellasEuromillones[i] = numeroAleatorio;
        }
        Arrays.sort(arrEuromillones);
        return arrEstrellasEuromillones;
    }

    public static Integer[] numsElGordoDeLaPrimitiva() {
        for (int i = 0; i < arrElGordo.length; i++) {
            int numeroAleatorio;
            do {
                numeroAleatorio = aleatoriosLot.nextInt(1, 55);
            } while (numRepetido(arrElGordo, numeroAleatorio));
            arrElGordo[i] = numeroAleatorio;
        }
        Arrays.sort(arrElGordo);
        return arrElGordo;
    }

    public static Integer[] numsBonoloto() {
        for (int i = 0; i < arrBonoloto.length; i++) {
            int numeroAleatorio;
            do {
                numeroAleatorio = aleatoriosLot.nextInt(1, 50);
            } while (numRepetido(arrBonoloto, numeroAleatorio));
            arrBonoloto[i] = numeroAleatorio;
        }
        Arrays.sort(arrBonoloto);
        return arrBonoloto;
    }

    public static void nuevosNumeros() {
        Scanner sc = new Scanner(System.in);
        String opcion;
        do {
            System.out.print("Los números asignados te gustan? (S/N): ");

            opcion = sc.nextLine().toUpperCase();
            opcion.charAt(0);
            System.out.println();

            do {
                if (!opcion.contains("S") && !opcion.contains("N")) {
                    System.out.print("Por favor, introduce una opción válida (S/N): ");
                    opcion = sc.nextLine().toUpperCase();
                    opcion.toUpperCase().charAt(0);
                }
            } while (!opcion.equals("S") && !opcion.equals("N"));


            if (opcion.equals("N")) {
                numsPrimitiva();
                numsEuromillones();
                numsEstrellasEuromillones();
                numsElGordoDeLaPrimitiva();
                numsBonoloto();
                reintegro = aleatoriosLot.nextInt(0, 9);
                numeroClave = aleatoriosLot.nextInt(0, 10);
                System.out.println("No te preocupes, tus nuevos números asignados son: \n");
                System.out.println(" - Los números de la BONOLOTO son: \t" + Arrays.toString(arrBonoloto) + "\n" +
                        " - Los números de los EUROMILLONES son: " + Arrays.toString(arrEuromillones) + "  --------> Las Estrellas: " + Arrays.toString(arrEstrellasEuromillones) + "\n" +
                        " - Los números de LA PRIMITIVA son: \t" + Arrays.toString(arrPrimitiva) + " -----> El Reintegro: " + reintegro + "\n" +
                        " - Los números de EL GORDO DE LA PRIMITIVA SON son: \t" + Arrays.toString(arrElGordo) + " -----> El número clave: " + numeroClave + "\n\n");
            } else System.out.println("""
                    Estupendo, te deseo toda la suerte del mundo =)
                    Espero que si te toca algo gracias a mi programa me lo hagas saber.
                    Un abrazo,\n\nAdrián Chozas.""");
        } while (opcion.equals("N"));
        sc.close();
    }
}

