package proyectoAventura;

import java.util.Random;
import java.util.Scanner;

public class hunterMago {
	  // ESTADISTICAS
    int vida = 4;
    int ataqueFisico = 2;
    int poderMagico = 10;
    int defensa = 3;
    int velocidad = 6;
    int mana = 10;

    // RUTA Y FINAL
    String ruta = "Ruta Arcana";
    String finalJuego = "El conocimiento prohibido";

    // GUARDIANES
    

    void StatsMago() {

        System.out.println("=== MAGO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
    }   

      void Minijuego1Mago() {

          //########################################################## MINIJUEGO 1 ############################################################################
          //###############################################################################################################################

          Scanner sc = new Scanner(System.in);

          int runaCorrecta = 3;
          int intentos = 2;
          int respuesta = 0;

          System.out.println("========== LAS RUNAS OCULTAS ==========");
          System.out.println("El altar muestra cinco runas.");
          System.out.println("Debes descubrir cuál es la runa correcta.");

          while (intentos > 0 && respuesta != runaCorrecta) {

              System.out.println("\n1. ᚠ");
              System.out.println("2. ᚢ");
              System.out.println("3. ᚦ");
              System.out.println("4. ᚨ");
              System.out.println("5. ᚱ");

              System.out.print("\nElige una runa: ");
              respuesta = sc.nextInt();

              if (respuesta < 1 || respuesta > 5) {
                  System.out.println("Esa runa no existe.");
              } else if (respuesta == runaCorrecta) {
                  System.out.println("¡Correcto! Has descubierto la runa oculta.");
              } else {
                  intentos--;
                  System.out.println("Runa incorrecta. Te quedan " + intentos + " intentos.");
              }
          }

          if (respuesta != runaCorrecta) {
              System.out.println("Has fallado. El altar permanece cerrado.");
          }
      }

      void Minijuego2Mago() {

          //########################################################## MINIJUEGO 2 ############################################################################
          //###############################################################################################################################

          Scanner sc = new Scanner(System.in);

          String respuesta;

          System.out.println("========== EL ACERTIJO DEL ESPÍRITU ==========");
          System.out.println("Un espíritu aparece ante ti y te plantea un acertijo:");
          System.out.println("\"Siempre estoy contigo, pero desaparezco en la oscuridad.");
          System.out.println("¿Qué soy?\"");

          System.out.print("\nTu respuesta: ");
          respuesta = sc.nextLine();

          if (respuesta.equalsIgnoreCase("sombra")) {
              System.out.println("¡Correcto! El espíritu te permite continuar.");
          } else {
              System.out.println("Respuesta incorrecta. El espíritu desaparece.");
          }
      }

      void Minijuego3Mago() {

          //########################################################## MINIJUEGO 3 ############################################################################
          //###############################################################################################################################

          Scanner sc = new Scanner(System.in);
          Random aleatorio = new Random();

          int numero1 = aleatorio.nextInt(9) + 1;
          int numero2 = aleatorio.nextInt(9) + 1;
          int numero3 = aleatorio.nextInt(9) + 1;

          int resultado = numero1 + numero2 + numero3;
          int respuesta;
          int intentos = 3;

          System.out.println("========== EL DESAFÍO DE LOS CRISTALES MÁGICOS ==========");
          System.out.println("Tres cristales mágicos muestran diferentes números.");
          System.out.println("Debes sumar sus valores para activar el portal.");

          System.out.println("\nCristal 1: " + numero1);
          System.out.println("Cristal 2: " + numero2);
          System.out.println("Cristal 3: " + numero3);

          while (intentos > 0) {

              System.out.print("\n¿Cuál es el resultado de la suma? ");
              respuesta = sc.nextInt();

              if (respuesta == resultado) {
                  System.out.println("¡Correcto! Los cristales comienzan a brillar.");
                  break;
              } else {
                  intentos--;
                  System.out.println("Respuesta incorrecta. Te quedan " + intentos + " intentos.");
              }
          }

          if (intentos == 0) {
              System.out.println("No has conseguido activar el portal.");
          }
      }

      void Minijuego4Mago() {

          //########################################################## MINIJUEGO 4 ############################################################################
          //###############################################################################################################################

          Scanner sc = new Scanner(System.in);

          int aciertos = 0;
          int fallos = 0;
          int respuesta;

          System.out.println("========== EL LABERINTO DE LAS ILUSIONES ==========");
          System.out.println("Te encuentras ante un laberinto mágico.");
          System.out.println("Debes cruzar correctamente tres caminos para escapar.");
          System.out.println("En cada cruce tendrás que elegir entre tres caminos.");

          while (aciertos < 3 && fallos < 3) {

              System.out.println("\n1. Camino de la izquierda");
              System.out.println("2. Camino del centro");
              System.out.println("3. Camino de la derecha");

              System.out.print("\n¿Qué camino eliges? ");
              respuesta = sc.nextInt();

              if (respuesta < 1 || respuesta > 3) {
                  System.out.println("Ese camino no existe.");
              } else if (respuesta == 2) {
                  aciertos++;
                  System.out.println("¡Correcto! Has superado el cruce.");
                  System.out.println("Cruces superados: " + aciertos + "/3");
              } else {
                  fallos++;
                  System.out.println("¡Era una ilusión! Has elegido el camino equivocado.");
                  System.out.println("Fallos: " + fallos + "/3");
              }
          }

          if (aciertos == 3) {
              System.out.println("\n¡Has conseguido escapar del laberinto!");
          } else {
              System.out.println("\nTe has perdido entre las ilusiones del laberinto.");
          }
      }

      void Minijuego5Mago() {

          //########################################################## MINIJUEGO 5 ############################################################################
          //###############################################################################################################################

          Scanner sc = new Scanner(System.in);
          Random aleatorio = new Random();

          int puntosJugador = 0;
          int puntosEnemigo = 0;
          int eleccionJugador;
          int eleccionEnemigo;

          System.out.println("========== EL DUELO DE HECHIZOS ==========");
          System.out.println("Debes enfrentarte a un espíritu mediante un duelo mágico.");
          System.out.println("Gana quien consiga más puntos después de tres rondas.");

          for (int ronda = 1; ronda <= 3; ronda++) {

              System.out.println("\n========== RONDA " + ronda + " ==========");
              System.out.println("1. Fuego");
              System.out.println("2. Agua");
              System.out.println("3. Tierra");

              System.out.print("\nElige tu hechizo: ");
              eleccionJugador = sc.nextInt();

              if (eleccionJugador < 1 || eleccionJugador > 3) {
                  System.out.println("Hechizo no válido. Pierdes esta ronda.");
                  puntosEnemigo++;
              } else {

                  eleccionEnemigo = aleatorio.nextInt(3) + 1;

                  System.out.println("\nEl espíritu ha elegido: " + eleccionEnemigo);

                  if (eleccionJugador == eleccionEnemigo) {
                      System.out.println("¡Empate! Ninguno consigue puntos.");
                  } else if ((eleccionJugador == 1 && eleccionEnemigo == 3)
                          || (eleccionJugador == 2 && eleccionEnemigo == 1)
                          || (eleccionJugador == 3 && eleccionEnemigo == 2)) {

                      System.out.println("¡Has ganado la ronda!");
                      puntosJugador++;

                  } else {

                      System.out.println("El espíritu ha ganado la ronda.");
                      puntosEnemigo++;
                  }
              }

              System.out.println("Tus puntos: " + puntosJugador);
              System.out.println("Puntos del espíritu: " + puntosEnemigo);
          }

          System.out.println("\n========== RESULTADO FINAL ==========");

          if (puntosJugador > puntosEnemigo) {
              System.out.println("¡Has ganado el duelo de hechizos!");
          } else if (puntosJugador < puntosEnemigo) {
              System.out.println("El espíritu ha ganado el duelo.");
          } else {
              System.out.println("¡El duelo ha terminado en empate!");
          }
      }      
}           
        
        
        
        
        
   



