package ejercicio1;

import java.util.Scanner;

public class EjemploEj1 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner (System.in);
				
		System.out.println("Escriba el nombbre de la experiencia: "); 
		String nombreExperiencia = entrada.next();
		

		System.out.println("Escriba la cantidad de visitas: "); 
         int cantidadDeVisitas  =  entrada.nextInt();
		
		   
		System.out.println("Escriba el precio de la entrada: "); 
         int  precioDeEntrada   =  entrada.nextInt(); 
		
		   
		System.out.println("El juego esta en la lista de destacados?"
				+ "Ingrese s para si y N para No"); 
		
		char decision = entrada.next().charAt(0);
		
		boolean esDestacado;
		if  ( decision == 's'  || decision == 'S')   {
			esDestacado = true;
		}else {
			esDestacado = false;
		}
		int ganancia = cantidadDeVisitas *  precioDeEntrada; 
		 

		String rangoDesarrollador;
		if (cantidadDeVisitas >= 0 && cantidadDeVisitas <=1000) {
			// Novato
			rangoDesarrollador = "Novato";
		 } else if (cantidadDeVisitas >= 1001 && cantidadDeVisitas <=50000) {
			// Promesa
			rangoDesarrollador = "Promesa";
		} else if (cantidadDeVisitas >= 50001 && cantidadDeVisitas <=500000) {
			// Desarrollador Pro
			rangoDesarrollador = "Desarrollador Pro";
		} else if (cantidadDeVisitas >= 500001) { 
			// Dueño de Estudio
			rangoDesarrollador = "Dueño de Estudio";
		} else {
			rangoDesarrollador = "VALOR INCORRECTO";
		}
		
		
		System.out.println("Experiencia: " + nombreExperiencia);
		System.out.println("Cantidad de visitas: " + cantidadDeVisitas);
		System.out.println("Precio de entrada: " + precioDeEntrada + "Robux");
		System.out.println("Estado en Front Page: " + esDestacado);
		System.out.println("Ganancia: " + ganancia + "Robux");
		System.out.println("Rango del desarrollador: " + rangoDesarrollador);
		
		
	}

}
		
		
		
