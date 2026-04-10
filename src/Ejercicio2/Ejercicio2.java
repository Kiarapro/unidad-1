package Ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		double random = Math.random();
		int numeroSecreto = (int) (random * 50);

		int cantIntentos = 5;

		System.out.println("Ingrese un numero del 1 al 50");
		int numeroIngresado = entrada.nextInt();

		System.out.println("Numero secreto: " + numeroSecreto);

		while (cantIntentos <= 5 && cantIntentos >1 && numeroIngresado != numeroSecreto) {
			if (numeroIngresado < numeroSecreto) {
				System.out.println("El numero secreto es mayor");
				cantIntentos--;
				System.out.println("Quedan " + cantIntentos + " intentos");
				System.out.println("Ingrese un numero del 1 al 50");
				numeroIngresado = entrada.nextInt();

			} else if (numeroIngresado > numeroSecreto) {
				System.out.println("El numero secreto es menor");
				cantIntentos--;
				System.out.println("Quedan " + cantIntentos + " intentos");
				System.out.println("Ingrese un numero del 1 al 50");
				numeroIngresado = entrada.nextInt();
			}

		} // fin while

		if (cantIntentos > 0) {
			System.out.println("Sistema bloqueado. El código era: "+ numeroSecreto);

		} else {
			System.out.println("¡Hackeo exitoso! ");
		}

	}
}
