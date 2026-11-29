package proyectoAventura;

import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class hunterCaballero {
	  
	
	
	// ESTADISTICAS
    int vida = 165;
    int ataqueFisico = 20;
    int poderMagico = 5;
    int defensa = 15;
    int velocidad = 6;
    int mana = 10;
    int estamina = 22;

    // RUTA Y FINAL
    String ruta = "Ruta del Juramento";
    String finalJuego = "El ultimo juramento";

    // GUARDIANES
    String[] guardianes = {
        "El Vigilante de Hierro",
        "El Mariscal Sangriento",
        "El Coloso Penitente",
        "La Reina del Juramento Roto"
    };

    void StatsCaballero() {
        System.out.println("=== CABALLERO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);
    }
    void minijuegosCaballero() {
    	// ########################################################### MINIJUEGO 1 #############################################################################       
    	//#####################################################################################################################################
    	        
    	        Scanner sc = new Scanner(System.in);
    	        Random aleatorio = new Random();

    	        int ataque;
    	        int defensa;
    	        int puntosJugador = 0;
    	        int puntosEnemigo = 0;
    	        int ronda = 1;

    	        System.out.println("=== EL DUELO DE ESPADAS ===");
    	        System.out.println("Un guerrero enemigo te desafía.");
    	        System.out.println("Debes ganar al menos dos de las tres rondas.\n");

    	        while (ronda <= 3) {

    	            System.out.println("RONDA " + ronda);
    	            System.out.println("Elige dónde atacar:");
    	            System.out.println("1. Ataque alto");
    	            System.out.println("2. Ataque central");
    	            System.out.println("3. Ataque bajo");

    	            do {
    	                System.out.print("Tu elección: ");
    	                ataque = sc.nextInt();

    	            } while (ataque < 1 || ataque > 3);

    	            // El enemigo elige aleatoriamente dónde defenderse.
    	            defensa = aleatorio.nextInt(3) + 1;

    	            System.out.println("\nEl enemigo se defiende:");

    	            if (defensa == 1) {
    	                System.out.println("Defensa alta");
    	            } else if (defensa == 2) {
    	                System.out.println("Defensa central");
    	            } else {
    	                System.out.println("Defensa baja");
    	            }

    	            // Comprobamos si el ataque consigue superar la defensa.
    	            if (ataque == defensa) {

    	                System.out.println("¡El enemigo ha bloqueado tu ataque!");

    	            } else if ((ataque == 1 && defensa == 3)
    	                    || (ataque == 2 && defensa == 1)
    	                    || (ataque == 3 && defensa == 2)) {

    	                System.out.println("¡Has conseguido golpear al enemigo!");
    	                puntosJugador++;

    	            } else {

    	                System.out.println("¡El enemigo ha bloqueado tu ataque y contraatacado!");
    	                puntosEnemigo++;
    	            }

    	            System.out.println("Tus puntos: " + puntosJugador);
    	            System.out.println("Puntos del enemigo: " + puntosEnemigo);
    	            System.out.println();

    	            ronda++;
    	        }

    	        // Resultado final del combate.
    	        if (puntosJugador >= 2) {

    	            System.out.println("¡Victoria! Has vencido al guerrero.");
    	            System.out.println("Has demostrado tu habilidad con la espada.");

    	        } else {

    	            System.out.println("Has perdido el combate.");
    	            System.out.println("El guerrero ha conseguido derrotarte.");
    	        }
    	            
    	// ########################################################### MINIJUEGO 2 #############################################################################       
    	//#####################################################################################################################################        
    	        int diana;
    	        int disparo;
    	        int aciertos = 0;
    	        int flecha = 1;

    	        System.out.println("=== LA PRUEBA DEL ARQUERO ===");
    	        System.out.println("Debes acertar a la diana al menos dos veces.");
    	        System.out.println("Dispones de tres flechas.\n");

    	        while (flecha <= 3) {

    	            // La diana aparece en una posición aleatoria.
    	            diana = aleatorio.nextInt(5) + 1;

    	            System.out.println("FLECHA " + flecha);
    	            System.out.println("¿Dónde vas a disparar?");
    	            System.out.println("Elige una posición del 1 al 5.");

    	            do {
    	                System.out.print("Tu disparo: ");
    	                disparo = sc.nextInt();

    	            } while (disparo < 1 || disparo > 5);

    	            // Comprobamos si el disparo ha acertado.
    	            if (disparo == diana) {

    	                System.out.println("¡Diana! Has acertado.");
    	                aciertos++;

    	            } else {

    	                System.out.println("Has fallado.");
    	                System.out.println("La diana estaba en la posición " + diana);
    	            }

    	            System.out.println("Aciertos: " + aciertos + "\n");

    	            flecha++;
    	        }

    	        // Resultado final de la prueba.
    	        if (aciertos >= 2) {

    	            System.out.println("¡Prueba superada!");
    	            System.out.println("Tu puntería es digna de un gran caballero.");

    	        } else {

    	            System.out.println("No has conseguido superar la prueba.");
    	            System.out.println("Necesitas mejorar tu puntería.");
    	        }

    	          
    	// ########################################################### MINIJUEGO 3 #############################################################################       
    	//#####################################################################################################################################      
    	        
    	        
    	        int puertaAtacada;
    	        int puertaDefendida;
    	        int defensas = 0;
    	        int ronda2 = 1;

    	        System.out.println("=== LA DEFENSA DE LA MURALLA ===");
    	        System.out.println("¡El castillo está siendo atacado!");
    	        System.out.println("Debes proteger sus tres puertas.");
    	        System.out.println("Necesitas detener al menos dos ataques.\n");

    	        while (ronda2 <= 3) {

    	            System.out.println("RONDA " + ronda2);
    	            System.out.println("¿Qué puerta quieres defender?");
    	            System.out.println("1. Puerta izquierda");
    	            System.out.println("2. Puerta central");
    	            System.out.println("3. Puerta derecha");

    	            do {
    	                System.out.print("Tu elección: ");
    	                puertaDefendida = sc.nextInt();

    	            } while (puertaDefendida < 1 || puertaDefendida > 3);

    	            // Los enemigos eligen una puerta al azar.
    	            puertaAtacada = aleatorio.nextInt(3) + 1;

    	            System.out.println("\n¡Los enemigos atacan!");

    	            if (puertaAtacada == 1) {
    	                System.out.println("Atacan la puerta izquierda.");
    	            } else if (puertaAtacada == 2) {
    	                System.out.println("Atacan la puerta central.");
    	            } else {
    	                System.out.println("Atacan la puerta derecha.");
    	            }

    	            // Comprobamos si has defendido la puerta correcta.
    	            if (puertaDefendida == puertaAtacada) {

    	                System.out.println("¡Has detenido el ataque!");
    	                defensas++;

    	            } else {

    	                System.out.println("¡Los enemigos han atravesado la puerta!");
    	            }

    	            System.out.println("Ataques detenidos: " + defensas + "\n");

    	            ronda2++;
    	        }

    	        // Resultado final de la defensa.
    	        if (defensas >= 2) {

    	            System.out.println("¡Victoria! Has protegido el castillo.");
    	            System.out.println("Los soldados celebran tu valentía.");

    	        } else {

    	            System.out.println("La muralla ha caído.");
    	            System.out.println("No has conseguido defender el castillo.");
    	        } 
    	// ########################################################### MINIJUEGO 4 #############################################################################       
    	//#####################################################################################################################################         
    	        
    	        int piedraSegura;
    	        int eleccion;
    	        int vidas = 3;
    	        int tramo = 1;

    	        System.out.println("=== EL PUENTE DE LAS TRAMPAS ===");
    	        System.out.println("Debes cruzar cinco tramos del puente.");
    	        System.out.println("¡Cuidado! Algunas piedras esconden trampas.");
    	        System.out.println("Dispones de tres vidas.\n");

    	        while (tramo <= 5 && vidas > 0) {

    	            System.out.println("TRAMO " + tramo);
    	            System.out.println("Elige una piedra:");
    	            System.out.println("1. Piedra izquierda");
    	            System.out.println("2. Piedra central");
    	            System.out.println("3. Piedra derecha");

    	            do {
    	                System.out.print("Tu elección: ");
    	                eleccion = sc.nextInt();

    	            } while (eleccion < 1 || eleccion > 3);

    	            // Elegimos aleatoriamente la piedra segura.
    	            piedraSegura = aleatorio.nextInt(3) + 1;

    	            if (eleccion == piedraSegura) {

    	                System.out.println("¡Has elegido la piedra segura!");
    	                System.out.println("Puedes continuar.");

    	            } else {

    	                System.out.println("¡La piedra se ha hundido!");
    	                vidas--;

    	                System.out.println("Has perdido una vida.");
    	                System.out.println("Vidas restantes: " + vidas);
    	            }

    	            System.out.println();
    	            tramo++;
    	        }

    	        // Comprobamos si has conseguido cruzar el puente.
    	        if (vidas > 0) {

    	            System.out.println("¡Has cruzado el puente!");
    	            System.out.println("Has superado la prueba del caballero.");

    	        } else {

    	            System.out.println("¡Has caído al abismo!");
    	            System.out.println("No has conseguido cruzar el puente.");
    	        } 
    	// ########################################################### MINIJUEGO 5 #############################################################################       
    	//#####################################################################################################################################         
    	        // Símbolos de las casillas
    	        String tesoro = "♛";
    	        String trampa = "☠";
    	        String casillaVacia = "■";
    	        String casillaOculta = "❔";

    	        // HashMap que guarda los intentos que se pierden
    	        HashMap<String, Integer> efectos = new HashMap<>();

    	        efectos.put(tesoro, -1);
    	        efectos.put(trampa, -2);
    	        efectos.put(casillaVacia, -1);

    	        int opcion = 0;

    	        // Menú principal
    	        while (opcion != 2) {

    	            System.out.println("\n===== BUSCADOR DE TESOROS =====");
    	            System.out.println("1. Nueva partida");
    	            System.out.println("2. Salir");
    	            System.out.print("Elige una opción: ");

    	            // Comprobar que la opción sea un número entero
    	            boolean numeroValido = false;

    	            while (!numeroValido) {
    	                String entrada = sc.nextLine();

    	                try {
    	                    opcion = Integer.parseInt(entrada);
    	                    numeroValido = true;
    	                } catch (NumberFormatException e) {
    	                    System.out.print("Introduce un número entero: ");
    	                }
    	            }

    	            if (opcion == 1) {

    	                // Crear un tablero nuevo
    	                String[][] tablero = new String[5][5];

    	                // Array para controlar las casillas descubiertas
    	                boolean[][] descubiertas = new boolean[5][5];

    	                // Inicializar todas las casillas como ocultas
    	                for (int i = 0; i < 5; i++) {
    	                    for (int j = 0; j < 5; j++) {
    	                        tablero[i][j] = casillaOculta;
    	                    }
    	                }

    	                // Colocar los 5 tesoros aleatoriamente
    	                int colocados = 0;

    	                while (colocados < 5) {

    	                    int fila = aleatorio.nextInt(5);
    	                    int columna = aleatorio.nextInt(5);

    	                    if (tablero[fila][columna].equals(casillaOculta)) {
    	                        tablero[fila][columna] = tesoro;
    	                        colocados++;
    	                    }
    	                }

    	                // Colocar las 3 trampas aleatoriamente
    	                colocados = 0;

    	                while (colocados < 3) {

    	                    int fila = aleatorio.nextInt(5);
    	                    int columna = aleatorio.nextInt(5);

    	                    if (tablero[fila][columna].equals(casillaOculta)) {
    	                        tablero[fila][columna] = trampa;
    	                        colocados++;
    	                    }
    	                }

    	                // Rellenar las posiciones restantes con casillas vacías
    	                for (int i = 0; i < 5; i++) {
    	                    for (int j = 0; j < 5; j++) {

    	                        if (tablero[i][j].equals(casillaOculta)) {
    	                            tablero[i][j] = casillaVacia;
    	                        }
    	                    }
    	                }

    	                // Reiniciar los contadores de la partida
    	                int intentos = 12;
    	                int tesorosEncontrados = 0;

    	                // Desarrollo de la partida
    	                while (intentos > 0 && tesorosEncontrados < 5) {

    	                    // Mostrar el tablero
    	                    System.out.println("\n    1  2  3  4  5");

    	                    for (int i = 0; i < 5; i++) {

    	                        System.out.print((i + 1) + "   ");

    	                        for (int j = 0; j < 5; j++) {

    	                            if (descubiertas[i][j]) {
    	                                System.out.print(tablero[i][j] + "  ");
    	                            } else {
    	                                System.out.print(casillaOculta + "  ");
    	                            }
    	                        }

    	                        System.out.println();
    	                    }

    	                    // Mostrar el estado de la partida
    	                    System.out.println("\nIntentos restantes: " + intentos);
    	                    System.out.println("Tesoros encontrados: " + tesorosEncontrados + "/5");

    	                    int fila = 0;
    	                    int columna = 0;

    	                    // Pedir una fila válida
    	                    numeroValido = false;

    	                    while (!numeroValido || fila < 1 || fila > 5) {

    	                        System.out.print("\nIntroduce una fila (1-5): ");
    	                        String entrada = sc.nextLine();

    	                        try {
    	                            fila = Integer.parseInt(entrada);
    	                            numeroValido = true;

    	                            if (fila < 1 || fila > 5) {
    	                                System.out.println("La fila debe estar entre 1 y 5.");
    	                                numeroValido = false;
    	                            }

    	                        } catch (NumberFormatException e) {
    	                            System.out.println("Debes introducir un número entero.");
    	                            numeroValido = false;
    	                        }
    	                    }

    	                    // Pedir una columna válida
    	                    numeroValido = false;

    	                    while (!numeroValido || columna < 1 || columna > 5) {

    	                        System.out.print("Introduce una columna (1-5): ");
    	                        String entrada = sc.nextLine();

    	                        try {
    	                            columna = Integer.parseInt(entrada);
    	                            numeroValido = true;

    	                            if (columna < 1 || columna > 5) {
    	                                System.out.println("La columna debe estar entre 1 y 5.");
    	                                numeroValido = false;
    	                            }

    	                        } catch (NumberFormatException e) {
    	                            System.out.println("Debes introducir un número entero.");
    	                            numeroValido = false;
    	                        }
    	                    }

    	                    // Pasar las coordenadas a índices del array
    	                    fila--;
    	                    columna--;

    	                    // Comprobar si la casilla ya estaba descubierta
    	                    if (descubiertas[fila][columna]) {

    	                        System.out.println("¡Esa casilla ya ha sido descubierta!");
    	                        System.out.println("No has perdido ningún intento.");

    	                    } else {

    	                        // Marcar la casilla como descubierta
    	                        descubiertas[fila][columna] = true;

    	                        // Obtener el contenido de la casilla
    	                        String elemento = tablero[fila][columna];

    	                        System.out.println("\nHas encontrado: " + elemento);

    	                        // Sumar un tesoro si corresponde
    	                        if (elemento.equals(tesoro)) {
    	                            tesorosEncontrados++;
    	                            System.out.println("¡Has encontrado un tesoro!");
    	                        } else if (elemento.equals(trampa)) {
    	                            System.out.println("¡Cuidado! Has caído en una trampa.");
    	                        } else {
    	                            System.out.println("La casilla está vacía.");
    	                        }

    	                        // Aplicar la pérdida de intentos del HashMap
    	                        intentos = intentos + efectos.get(elemento);
    	                    }
    	                }

    	                // Mostrar el tablero completo al terminar
    	                System.out.println("\n===== TABLERO FINAL =====");
    	                System.out.println("    1  2  3  4  5");

    	                for (int i = 0; i < 5; i++) {

    	                    System.out.print((i + 1) + "   ");

    	                    for (int j = 0; j < 5; j++) {
    	                        System.out.print(tablero[i][j] + "  ");
    	                    }

    	                    System.out.println();
    	                }

    	                // Comprobar el resultado de la partida
    	                if (tesorosEncontrados == 5) {
    	                    System.out.println("\n¡VICTORIA! Has encontrado los cinco tesoros.");
    	                } else {
    	                    System.out.println("\n¡DERROTA! Te has quedado sin intentos.");
    	                }

    	                System.out.println("Tesoros encontrados: " + tesorosEncontrados + "/5");
    	                System.out.println("Intentos restantes: " + intentos);

    	            } else if (opcion == 2) {

    	                System.out.println("\n¡Gracias por jugar!");

    	            } else {

    	                System.out.println("Opción no válida. Elige 1 o 2.");
    	            }
    	        }   
    	        
    	        
    	        
    	        
    	       
    }
}
	
	
	
	
		

