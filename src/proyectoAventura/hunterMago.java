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
//########################################################## MINIJUEGO 1 ############################################################################
//###############################################################################################################################
        
        Scanner sc = new Scanner(System.in);

        int runaCorrecta = 3;
        int respuesta = 0;
        int intentos = 2;

        System.out.println("=== LAS RUNAS OCULTAS ===");
        System.out.println("El Mago encuentra cinco runas antiguas.");
        System.out.println("Una de ellas contiene un poder mágico.");
        System.out.println("Debes descubrir cuál es antes de quedarte sin intentos.\n");

        System.out.println("1. Runa del fuego");
        System.out.println("2. Runa del agua");
        System.out.println("3. Runa de la vida");
        System.out.println("4. Runa de la sombra");
        System.out.println("5. Runa del viento\n");

        // El jugador tiene dos intentos.
        while (intentos > 0 && respuesta != runaCorrecta) {

            System.out.print("Elige una runa (1-5): ");
            respuesta = sc.nextInt();

            // Comprobamos que la respuesta sea válida.
            if (respuesta < 1 || respuesta > 5) {
                System.out.println("Esa runa no existe.");
            } else if (respuesta == runaCorrecta) {
                System.out.println("\n¡Correcto! Has encontrado la runa.");
                System.out.println("El poder mágico de la runa te pertenece.");
            } else {
                intentos--;
                System.out.println("La runa no es correcta.");

                if (intentos > 0) {
                    System.out.println("Te queda otro intento.\n");
                }
            }
        }
        
     // Comprobamos si el jugador ha ganado.
        if (respuesta != runaCorrecta) {
            System.out.println("\nHas fallado. El poder de la runa ha desaparecido.");
        }

//########################################################## MINIJUEGO 2 ############################################################################
//###############################################################################################################################
                      
        String respuesta2;

        System.out.println("=== EL ACERTIJO DEL ESPÍRITU ===");
        System.out.println("Un espíritu aparece y bloquea tu camino.");
        System.out.println("Para continuar, debes resolver su acertijo.\n");

        System.out.println("No tengo cuerpo, pero puedo seguirte.");
        System.out.println("No tengo voz, pero aparezco con la luz.");
        System.out.println("¿Qué soy?\n");

        System.out.print("Escribe tu respuesta: ");
        respuesta2 = sc.nextLine();

        // Comprobamos la respuesta.
        if (respuesta2.equalsIgnoreCase("sombra")) {

            System.out.println("\n¡Correcto! Has resuelto el acertijo.");
            System.out.println("El espíritu te entrega una poción.");

        } else {

            System.out.println("\n¡Respuesta incorrecta!");
            System.out.println("El espíritu desaparece y bloquea tu camino.");
        }   
        
//########################################################## MINIJUEGO 3 ############################################################################
//###############################################################################################################################        

        Random aleatorio = new Random();

        // Generamos tres valores aleatorios para los cristales.
        int cristal1 = aleatorio.nextInt(9) + 1;
        int cristal2 = aleatorio.nextInt(9) + 1;
        int cristal3 = aleatorio.nextInt(9) + 1;

        int resultado = cristal1 + cristal2 + cristal3;
        int respuesta3 = 0;
        int intentos3 = 3;

        System.out.println("=== EL DESAFÍO DE LOS CRISTALES MÁGICOS ===");
        System.out.println("Una puerta está protegida por un sello mágico.");
        System.out.println("Para romperlo, debes descubrir la energía total");
        System.out.println("que contienen los tres cristales.\n");

        System.out.println("Cristal 1: " + cristal1);
        System.out.println("Cristal 2: " + cristal2);
        System.out.println("Cristal 3: " + cristal3);

        System.out.println("\n¿Cuánta energía contienen los tres cristales?");
        System.out.println("Tienes 3 intentos.\n");

        // El jugador intenta descubrir el resultado.
        while (intentos3 > 0 && respuesta3 != resultado) {

            System.out.print("Introduce la energía total: ");
            respuesta3 = sc.nextInt();

            if (respuesta3 == resultado) {

                System.out.println("\n¡Correcto! El sello mágico se ha roto.");
                System.out.println("Has recuperado energía mágica.");

            } else {

                intentos3--;

                System.out.println("¡Respuesta incorrecta!");

                if (intentos3 > 0) {
                    System.out.println("Te quedan " + intentos3 + " intentos.\n");
                }
            }
        }

        // Comprobamos si el jugador ha ganado.
        if (respuesta3 != resultado) {
            System.out.println("\nHas fallado. El sello sigue protegido.");
        }     
//########################################################## MINIJUEGO 4 ############################################################################
//###############################################################################################################################        
        
        int respuesta4;
        int cruces = 0;
        int errores = 0;

        System.out.println("=== EL LABERINTO DE LAS ILUSIONES ===");
        System.out.println("Has quedado atrapado en un laberinto mágico.");
        System.out.println("Debes superar 3 cruces para escapar.\n");

        // El jugador debe superar tres cruces.
        while (cruces < 3 && errores < 3) {

            System.out.println("Cruce número " + (cruces + 1));
            System.out.println("Elige una dirección:");
            System.out.println("1. Izquierda");
            System.out.println("2. Centro");
            System.out.println("3. Derecha");

            do {
                System.out.print("Elige tu camino: ");
                respuesta4 = sc.nextInt();

            } while (respuesta4 < 1 || respuesta4 > 3);

            // Comprobamos el camino elegido.
            if (respuesta4 == 2) {

                cruces++;
                System.out.println("¡Has encontrado el camino correcto!");
                System.out.println("Cruces superados: " + cruces + "\n");

            } else {

                errores++;
                System.out.println("¡Era una ilusión! Has perdido un intento.");
                System.out.println("Errores: " + errores + "\n");
            }
        }

        // Resultado final.
        if (cruces == 3) {

            System.out.println("¡Victoria! Has escapado del laberinto.");
            System.out.println("El poder mágico del laberinto te recompensa.");

        } else {

            System.out.println("Has quedado atrapado en el laberinto.");
            System.out.println("Las ilusiones han conseguido confundirte.");
        }      
//########################################################## MINIJUEGO 5 ############################################################################
//###############################################################################################################################        
        int jugador;
        int enemigo;
        int puntosJugador = 0;
        int puntosEnemigo = 0;
        int ronda = 1;

        System.out.println("=== EL DUELO DE HECHIZOS ===");
        System.out.println("Un hechicero enemigo bloquea tu camino.");
        System.out.println("Debes derrotarlo en un duelo de tres rondas.\n");

        while (ronda <= 3) {

            System.out.println("RONDA " + ronda);
            System.out.println("Elige tu hechizo:");
            System.out.println("1. Fuego");
            System.out.println("2. Agua");
            System.out.println("3. Tierra");

            do {
                System.out.print("Tu elección: ");
                jugador = sc.nextInt();

            } while (jugador < 1 || jugador > 3);

            // El enemigo elige un hechizo aleatorio.
            enemigo = aleatorio.nextInt(3) + 1;

            System.out.println("\nEl enemigo ha elegido:");

            if (enemigo == 1) {
                System.out.println("Fuego");
            } else if (enemigo == 2) {
                System.out.println("Agua");
            } else {
                System.out.println("Tierra");
            }

            // Comprobamos quién gana la ronda.
            if (jugador == enemigo) {

                System.out.println("¡Los dos hechizos tienen la misma fuerza!");

            } else if ((jugador == 1 && enemigo == 3)
                    || (jugador == 2 && enemigo == 1)
                    || (jugador == 3 && enemigo == 2)) {

                System.out.println("¡Has ganado esta ronda!");
                puntosJugador++;

            } else {

                System.out.println("El enemigo ha ganado esta ronda.");
                puntosEnemigo++;
            }

            System.out.println("Tu puntuación: " + puntosJugador);
            System.out.println("Puntuación del enemigo: " + puntosEnemigo);
            System.out.println();

            ronda++;
        }

        // Resultado final del duelo.
        if (puntosJugador > puntosEnemigo) {

            System.out.println("¡Victoria! Has derrotado al hechicero.");
            System.out.println("Tu poder mágico ha aumentado.");

        } else if (puntosJugador < puntosEnemigo) {

            System.out.println("Has perdido el duelo.");
            System.out.println("El hechicero enemigo ha sido más poderoso.");

        } else {

            System.out.println("¡El duelo ha terminado en empate!");
            System.out.println("Ninguno ha conseguido imponerse.");
        }                 
        
        
        
        
        
    }   
}


