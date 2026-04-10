package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		int opcionElegida;
		do {
			Scanner entrada = new Scanner(System.in);
			System.out.println("Elija una opción:");
			System.out.println("---Menu---");
			System.out.println("1: Registrar puntaje");
			System.out.println("2: Mostrar mejor puntaje");
			System.out.println("3: Salir");
			opcionElegida = entrada.nextInt();
			int puntajeMax = 0;

			switch (opcionElegida) {
			case 1:
				System.out.println("Registrar puntaje");
				int puntaje = entrada.nextInt();

				if (puntaje > puntajeMax) {
					puntajeMax = puntaje;
				}
				break;

			case 2:
				System.out.println("El récord actual es: " + puntajeMax + " puntos");
				break;

			case 3:
				System.out.println("salir");
				break;

			default:
				System.out.println("nada que ver tu número");
				break;
			}

		} while (opcionElegida != 3);
		

	}

}
