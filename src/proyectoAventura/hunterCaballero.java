package proyectoAventura;

import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class hunterCaballero {
	MotorDialogo msg = new MotorDialogo();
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
	String[] guardianes = { "El Vigilante de Hierro", "El Mariscal Sangriento", "El Coloso Penitente",
			"La Reina del Juramento Roto" };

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

	static void Minijuego1Caballero() {

		// ########################################################### MINIJUEGO 1
		// #############################################################################
		// #####################################################################################################################################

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
			defensa = aleatorio.nextInt(1,4);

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

			} else if ((ataque == 1 && defensa == 3) || (ataque == 2 && defensa == 1)|| (ataque == 3 && defensa == 2)) {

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
			DatosCompartidos.minijuegoGanado = true;
			System.out.println("¡Victoria! Has vencido al guerrero.");
			System.out.println("Has demostrado tu habilidad con la espada.");

		} else {

			System.out.println("Has perdido el combate.");
			System.out.println("El guerrero ha conseguido derrotarte.");
		}
	}

	static void Minijuego2Caballero() {

		// ########################################################### MINIJUEGO 2
		// #############################################################################
		// #####################################################################################################################################

		Scanner sc = new Scanner(System.in);
		Random aleatorio = new Random();

		int diana;
		int disparo;
		int aciertos = 0;
		int flecha = 1;

		System.out.println("=== LA PRUEBA DEL ARQUERO ===");
		System.out.println("Debes acertar a la diana al menos dos veces.");
		System.out.println("Dispones de tres flechas.\n");

		while (flecha <= 3) {

			// La diana aparece en una posición aleatoria.
			diana = aleatorio.nextInt(1,6);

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
			DatosCompartidos.minijuegoGanado = true;
			System.out.println("¡Prueba superada!");
			System.out.println("Tu puntería es digna de un gran caballero.");

		} else {

			System.out.println("No has conseguido superar la prueba.");
			System.out.println("Necesitas mejorar tu puntería.");
		}
	}

	static void Minijuego3Caballero() {

		// ########################################################### MINIJUEGO 3
		// #############################################################################
		// #####################################################################################################################################

		Scanner sc = new Scanner(System.in);
		Random aleatorio = new Random();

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
			puertaAtacada = aleatorio.nextInt(1,4);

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
			DatosCompartidos.minijuegoGanado = true;
			System.out.println("¡Victoria! Has protegido el castillo.");
			System.out.println("Los soldados celebran tu valentía.");

		} else {

			System.out.println("La muralla ha caído.");
			System.out.println("No has conseguido defender el castillo.");
		}
	}

	static void Minijuego4Caballero() {

		// ########################################################### MINIJUEGO 4
		// #############################################################################
		// #####################################################################################################################################

		Scanner sc = new Scanner(System.in);
		Random aleatorio = new Random();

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
			piedraSegura = aleatorio.nextInt(1,4);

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
			DatosCompartidos.minijuegoGanado = true;
			System.out.println("¡Has cruzado el puente!");
			System.out.println("Has superado la prueba del caballero.");

		} else {

			System.out.println("¡Has caído al abismo!");
			System.out.println("No has conseguido cruzar el puente.");
		}
	}

	static void Minijuego5Caballero() {

		// ########################################################### MINIJUEGO 5
		// #############################################################################
		// #####################################################################################################################################

		Scanner sc = new Scanner(System.in);
		Random rd = new Random();

		// ELEMENTOS DEL TABLERO

		String tesoro = "♛"; // Cofre del tesoro
		String trampa = "☠"; // Trampa (pinchos, foso...)
		String casillaVacia = "■"; // Sala vacia
		String casillaOculta = "❔"; // Sala sin explorar 

		int cantidadTesoros = 5;
		int cantidadTrampas = 3;

		int puntosTesoro = 0; // PUNTUACION
		int vidas = 12; // ANTORCHAS / VIDAS

		// TABLERO OCULTO (lo que hay realmente) Y TABLERO VISIBLE (lo que ve el jugador)

		String[][] oculto = new String[5][5];
		String[][] visible = new String[5][5];

		for (int i = 0; i < oculto.length; i++) {
			for (int j = 0; j < oculto[i].length; j++) {
				oculto[i][j] = casillaVacia;
				visible[i][j] = casillaOculta;
			}
		}

		// COLOCAR TESOROS Y TRAMPAS EN POSICIONES ALEATORIAS

		int colocados = 0;
		while (colocados < cantidadTesoros) {
			int f = rd.nextInt(5);
			int c = rd.nextInt(5);
			if (oculto[f][c].equals(casillaVacia)) {
				oculto[f][c] = tesoro;
				colocados++;
			}
		}

		colocados = 0;
		while (colocados < cantidadTrampas) {
			int f = rd.nextInt(5);
			int c = rd.nextInt(5);
			if (oculto[f][c].equals(casillaVacia)) {
				oculto[f][c] = trampa;
				colocados++;
			}
		}

		// PRESENTACION

		System.out.println("========================================");
		System.out.println("      LA MAZMORRA DEL REY MALDITO");
		System.out.println("========================================");
		System.out.println("Te adentras en las catacumbas de un castillo en ruinas.");
		System.out.println("Hay " + cantidadTesoros + " cofres del tesoro escondidos y " + cantidadTrampas
				+ " trampas mortales.");
		System.out.println("Tu antorcha se consume: cada sala explorada te cuesta vida.");
		System.out.println();
		System.out.println("|T| Cofre (-1 vida, +1 tesoro)");
		System.out.println("|P| Trampa (-2 vidas)");
		System.out.println("|.| Sala vacia (-1 vida)");
		System.out.println("|?| Sala sin explorar");

		// BUCLE PRINCIPAL

		while (vidas > 0 && puntosTesoro < cantidadTesoros) {

			// MOSTRAR TABLERO

			System.out.println("\n     1   2   3   4   5");
			for (int i = 0; i < visible.length; i++) {
				System.out.print((i + 1) + "  ");
				for (int j = 0; j < visible[i].length; j++) {
					System.out.print(visible[i][j] + " ");
				}
				System.out.println();
			}

			System.out.println("\nTesoros: " + puntosTesoro + "/" + cantidadTesoros + "  |  Vidas: " + vidas);

			// PEDIR COORDENADAS (validando que sean numeros)

			int fila = -1;
			int columna = -1;
			boolean casillaValida = false;

			while (!casillaValida) {

				System.out.print("Fila y columna (1-5): ");

				if (!sc.hasNextInt()) {
					System.out.println("Debes introducir numeros.");
					sc.next();
					continue;
				}
				fila = sc.nextInt() - 1;

				if (!sc.hasNextInt()) {
					System.out.println("Debes introducir numeros.");
					sc.next();
					continue;
				}
				columna = sc.nextInt() - 1;

				if (fila < 0 || fila > 4 || columna < 0 || columna > 4) {
					System.out.println("Fuera de rango.");
				} else if (!visible[fila][columna].equals(casillaOculta)) {
					System.out.println("Ya has explorado esa sala.");
				} else {
					casillaValida = true;
				}
			}

			// REVELAR LA CASILLA Y APLICAR SU EFECTO

			String contenido = oculto[fila][columna];
			visible[fila][columna] = contenido;

			if (contenido.equals(tesoro)) {
				puntosTesoro++;
				vidas--;
				System.out.println("\n¡Has abierto un cofre lleno de oro y joyas!");
			} else if (contenido.equals(trampa)) {
				vidas -= 2;
				System.out.println("\n¡Una trampa de pinchos te ha herido!");
			} else {
				vidas--;
				System.out.println("\nLa sala esta vacia, solo hay polvo y telaranas.");
			}

			if (vidas < 0) {
				vidas = 0;
			}
		}

		// RESULTADO FINAL (se muestra el tablero completo)

		System.out.println("\nMapa de la mazmorra:");
		for (int i = 0; i < oculto.length; i++) {
			for (int j = 0; j < oculto[i].length; j++) {
				System.out.print(oculto[i][j] + " ");
			}
			System.out.println();
		}

		if (puntosTesoro == cantidadTesoros) {
			System.out.println("\n¡Has salido victorioso de la mazmorra con todos los tesoros!");
		} else {
			System.out.println("\nTU ANTORCHA SE HA APAGADO... TE HAS MUERTO.");
			System.out.println("Tesoros recogidos: " + puntosTesoro + "/" + cantidadTesoros);
		}
	}

		
		
		
		
		
		
		
		
		
		

}

