//El método permite que se ingrese al código para empezar a ejecutarlo
//El objeto scanner permite que el usuario escriba en la consola de acuerdo a lo que se necesita
//Se ingresa una de las tres posibilidades del juego primero del primer jugador y despues del segundo
//la condicion del if permite evaluar si lo escrito por j1 y j2 es igual o diferente para determinar quien gana
//el switch permite evaluar las respuestas del jugador 1 y compararlas con las del jugador dos para determinar quien gana
//al final el Sysout permite imprimir que jugar ganópalp



package com.generation;

import java.util.Scanner;

public class Codigo4 {
	//Se agrega el metodo
	public static void main(String[] args) {
	//Se importo java util
	//Se agrega system.in
	 Scanner s = new Scanner(System.in);
	    
	 	System.out.println("Turno del jugador 1 (introduzca piedra, papel o tijeras): ");
	    String j1 = s.nextLine();
	    //se corrige a jugador 2
	    System.out.print("Turno del jugador 2 (introduzca piedra, papel o tijeras): " );
	    //Se agrega system.in
	    Scanner s2 = new Scanner(System.in);
	   //Se corrige s2
	    String j2 = s2.nextLine();
	    
	    
	    if (j1 == j2) {
	      System.out.println("Empate");
	    } else {
	      int g = 2;
	      switch(j1) {
	        case "piedra":
	          if (j2 == "tijeras") {
	            g = 1;
	          }
//Se agrega llave faltante
	        case "papel":
	          if (j2 == "piedra") {
	            g = 1;
	          }
	          
	        case "tijera":
	          if (j2.equals("papel")) {
	            g = 1;
	          }
	          break;
	        default:
	      }
	      System.out.println("Gana el jugador " + g);
	    }
	  
	  
	}

}
