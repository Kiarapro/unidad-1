package Ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		
	
	Scanner entrada = new Scanner(System.in);
	
	System.out.println("¿Cuántos días se van a registrar?");
	int diasRegistrados = entrada.nextInt();
	int temperaturaMax = 0; 
	int sumaTemp = 0;
	for (int i = 0; i < diasRegistrados; i++) {
		
		System.out.println("Ingrese la temperatura máxima de cada día" + (i+1)  + ":");
		int temperaturaIngresada = entrada.nextInt();
		
		
		if (temperaturaIngresada > temperaturaMax) {
			temperaturaMax = temperaturaIngresada;
		}
		 
		sumaTemp += temperaturaIngresada;
		
		  
	}
	
	 double promedio = (double) sumaTemp / (double) diasRegistrados;
		
		System.out.println("dias registrados: " +diasRegistrados);
		System.out.println("temperatura promedio: "+promedio+ "°");
		System.out.println("record de calor: "+temperaturaMax+ "°");
	
	
	
	
 }
}
