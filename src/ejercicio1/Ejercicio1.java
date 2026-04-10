package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
	
		Scanner entrada = new Scanner (System.in);
		
		System.out.println("Ingrese su nombre: ");
		String nombre = entrada.next();
		
		System.out.println("ingrese la cantidad de misiones completadas: ");
		int misionesCompletadas = entrada.nextInt();
		
		String Nivel;
		if (misionesCompletadas == 0) {
			// Novato
			Nivel = "Jugador Novato";
		 } else if (misionesCompletadas >= 1 && misionesCompletadas<=5) {
			// principiante
			Nivel = "Jugador Principiante";
		} else if (misionesCompletadas >= 6 && misionesCompletadas <=15) {
			// Experimentado
			Nivel = "Jugador Experimentado";
		} else if (misionesCompletadas >= 15) { 
			// Veterano
			Nivel = "Jugador Veterano";
		} else {
			Nivel = "VALOR INCORRECTO";
		}
		
		System.out.println("Jugador: " + nombre);
		System.out.println("Misiones completadas: " + misionesCompletadas);
		System.out.println("Tu nivel es: " + Nivel);
		
	} 

}
