package juegodesafiosfinaljava;

import java.util.Scanner;
import java.util.Random;

public class JuegoDesafiosFinal {

    static Scanner sc = new Scanner(System.in);
    static Random rnd = new Random();

    // Variables principales (equivalen a las del Algoritmo principal en PSeInt)
    static int nivel, puntaje, totalPreguntas;
    static boolean continuar;
    static boolean[] historialCorrecto = new boolean[50];
    static int[] historialTema = new int[50];
    static int[][] matriz = new int[5][3]; // matriz[tema][0]=correctas, matriz[tema][1]=incorrectas
    static String[] nombres = new String[10];
    static int[] puntajes = new int[10];
    static int totalJugadores = 0;

    // "Salidas" de generarPregunta (equivalen a los parámetros Por Referencia a,b,respuestaCorrecta,tema)
    static int aTemp;
    static double bTemp;
    static double respuestaCorrectaTemp;
    static int temaTemp;

    public static void main(String[] args) {

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 2; j++) {
                matriz[i][j] = 0;
            }
        }
        for (int i = 0; i < 10; i++) {
            puntajes[i] = 0;
        }
        totalJugadores = 0;

        continuar = true;
        while (continuar) {
            // Reinicio de partida
            nivel = 1;
            puntaje = 0;
            totalPreguntas = 0;

            while (continuar) {
                System.out.println("====== SCAPE MATH ======");
                System.out.println("Nivel: " + nivel);
                System.out.println("Puntaje: " + puntaje);
                System.out.println("1. Jugar");
                System.out.println("2. Salir");
                int opcion = sc.nextInt();

                if (opcion == 1) {
                    resolverNivel();
                } else {
                    continuar = false;
                }

                if (nivel > 25) {
                    continuar = false;
                }
            }

            mostrarEstadisticas();
            analizarRendimiento();

            System.out.println("Ingresa tu nombre:");
            String nombreJugador = sc.next();
            guardarRecord(nombreJugador, puntaje);
            mostrarRanking();

            System.out.println("¿Deseas jugar otra vez?");
            System.out.println("1. Si");
            System.out.println("2. No");
            int nuevoJuego = sc.nextInt();
            if (nuevoJuego == 1) {
                continuar = true;
            } else {
                continuar = false;
                System.out.println("Gracias por jugar");
            }
        }
        sc.close();
    }

    // Subproceso resolverNivel(nivel, puntaje, continuar, matriz, historialCorrecto, historialTema, totalPreguntas)
    static void resolverNivel() {
        double respuestaUsuario;
        int intentos = 3;
        boolean exito = false;
        int tema = (nivel - 1) / 5 + 1;

        while (intentos > 0 && !exito) {
            generarPregunta(nivel);
            respuestaUsuario = sc.nextDouble();

            if (respuestaUsuario == respuestaCorrectaTemp) {
                switch (intentos) {
                    case 3 -> puntaje += 10;
                    case 2 -> puntaje += 7;
                    default -> puntaje += 5;
                }
                exito = true;
                matriz[temaTemp - 1][0] += 1;
            } else {
                intentos--;
                matriz[temaTemp - 1][1] += 1;
                System.out.println("Incorrecto");
            }
        }

        totalPreguntas++;
        historialCorrecto[totalPreguntas - 1] = exito;
        historialTema[totalPreguntas - 1] = tema;

        if (exito) {
            nivel++;
        } else {
            continuar = false;
        }
    }

    // SubProceso generarPregunta(nivel, a, b, respuestaCorrecta, tema)
    static void generarPregunta(int nivelActual) {
        int preAle;
        temaTemp = (nivelActual - 1) / 5 + 1;
        System.out.println("1= verdadero y 0= falso");

        switch (temaTemp) {
            case 1 -> {
                preAle = rnd.nextInt(5) + 1;
                switch (preAle) {
                    case 1 -> {
                        System.out.println("p=V, q=F, p Y q"); respuestaCorrectaTemp = 0;
                }
                    case 2 -> {
                        System.out.println("p=V, q=F, p O q"); respuestaCorrectaTemp = 1;
                }
                    case 3 -> {
                        System.out.println("p=F, NO p");       respuestaCorrectaTemp = 1;
                }
                    case 4 -> {
                        System.out.println("p=V, q=V, p Y q"); respuestaCorrectaTemp = 1;
                }
                    case 5 -> {
                        System.out.println("p=F, q=F, p O q"); respuestaCorrectaTemp = 0;
                }
                }
            }

            case 2 -> {
                aTemp = rnd.nextInt(20) + 1;
                preAle = rnd.nextInt(2) + 1;
                if (preAle == 1) {
                    System.out.println(aTemp + " es par? (1/0)");
                    respuestaCorrectaTemp = (aTemp % 2 == 0) ? 1 : 0;
                } else {
                    System.out.println(aTemp + " es mayor que 5? (1/0)");
                    respuestaCorrectaTemp = (aTemp > 5) ? 1 : 0;
                }
            }

            case 3 -> {
                System.out.println("La respuesta en decimal");
                aTemp = rnd.nextInt(5) + 1;
                int bEntero3 = rnd.nextInt(10) + 1;
                bTemp = bEntero3;
                System.out.println(aTemp + "x = " + bEntero3);
                respuestaCorrectaTemp = bTemp / aTemp;
            }

            case 4 -> {
                aTemp = rnd.nextInt(10) + 1;
                int bEntero4 = rnd.nextInt(10) + 1;
                bTemp = bEntero4;
                System.out.println(aTemp + "x + " + bEntero4 + "x");
                respuestaCorrectaTemp = aTemp + bEntero4;
            }

            case 5 -> {
                aTemp = rnd.nextInt(5) + 1;
                int bEntero5 = rnd.nextInt(5) + 1;
                bTemp = bEntero5;
                System.out.println(aTemp + "/1 + " + bEntero5 + "/1");
                respuestaCorrectaTemp = aTemp + bEntero5;
            }
        }
    }

    // SubProceso guardarRecord(nombre, puntaje, nombres, puntajes, totalJugadores)
    static void guardarRecord(String nombre, int puntajeFinal) {
        if (totalJugadores < 10) {
            nombres[totalJugadores] = nombre;
            puntajes[totalJugadores] = puntajeFinal;
            totalJugadores++;
        }
        ordenarRanking();
    }

    // SubProceso ordenarRanking(nombres, puntajes, totalJugadores)
    static void ordenarRanking() {
        for (int i = 0; i < totalJugadores; i++) {
            for (int j = i + 1; j < totalJugadores; j++) {
                if (puntajes[i] < puntajes[j]) {
                    int auxP = puntajes[i];
                    puntajes[i] = puntajes[j];
                    puntajes[j] = auxP;

                    String auxN = nombres[i];
                    nombres[i] = nombres[j];
                    nombres[j] = auxN;
                }
            }
        }
    }

    // SubProceso mostrarRanking(nombres, puntajes, totalJugadores)
    static void mostrarRanking() {
        System.out.println("===== TOP JUGADORES =====");
        for (int i = 0; i < totalJugadores; i++) {
            System.out.println((i + 1) + ". " + nombres[i] + " - " + puntajes[i]);
        }
    }

    // SubProceso mostrarEstadisticas(puntaje, totalPreguntas, nivel, matriz)
    static void mostrarEstadisticas() {
        double porcentaje = 0;
        if (totalPreguntas > 0) {
            porcentaje = ((double) puntaje / (totalPreguntas * 10)) * 100;
        }
        System.out.println("===== RESULTADOS =====");
        System.out.println("Puntaje: " + puntaje);
        System.out.println("Nivel: " + (nivel - 1));
        System.out.println("Acierto: " + porcentaje + "%");
    }

    // SubProceso analizarRendimiento(matriz)
    static void analizarRendimiento() {
        System.out.println("===== ANALISIS =====");
        if (matriz[1][1] > matriz[0][1] && matriz[1][1] > matriz[2][1]) {
            System.out.println("Refuerza sistemas numericos");
        }
        if (matriz[0][0] > 3 && matriz[0][1] < 2) {
            System.out.println("Dominas logica");
        }
    }
}