package Ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner entrada = new Scanner(System.in);

		System.out.println("¿Cuántos partidos jugó el goleador?: ");
		int partidosJugados = entrada.nextInt();
		int golesTotales = 0;

		for (int i = 0; i < partidosJugados; i++) {

			System.out.println("ingrese la catidad de goles en el partido "+ (i+1 )  +": ");
			int cantidadGoles = entrada.nextInt();

			golesTotales += cantidadGoles;
		}

		System.out.println("cantidad de goles totales: " + golesTotales);

		double Promedio = (double) golesTotales / (double) partidosJugados;

		System.out.println("Promedio de gol:" + Promedio);

	}

}
