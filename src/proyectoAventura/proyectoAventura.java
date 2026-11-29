package proyectoAventura;

import java.util.Scanner;

import proyectoAventura.guardianes.caballero.ReinaJuramento;

import java.util.Random;

public class proyectoAventura {

	public void main(String[] args) {
		// Objetos a utilizar
		Scanner sc = new Scanner(System.in);
		Random rd = new Random();

		// Menú inicial
		System.out.println(
				"▄▀▀▀▀▄      ▄▀▀█▄   ▄▀▀▀▀▄      ▄▀▀█▄   ▄▀▀▀▀▄      ▄▀▀▄ ▄▀▄  ▄▀▀█▄   ▄▀▀▀▀▄      ▄▀▀█▄▄   ▄▀▀█▄▄▄▄  ▄▀▀▀▀▄          ▄▀▀▄ ▄▀▀▄  ▄▀▀▄ ▄▀▄  ▄▀▀█▄▄   ▄▀▀▄▀▀▀▄  ▄▀▀█▄   ▄▀▀▀▀▄     \r\n"
						+ "█    █      ▐ ▄▀ ▀▄ █ █   ▐     ▐ ▄▀ ▀▄ █    █      █  █ ▀  █ ▐ ▄▀ ▀▄ █ █   ▐     █ ▄▀   █ ▐  ▄▀   ▐ █    █          █   █    █ █  █ ▀  █ ▐ ▄▀   █ █   █   █ ▐ ▄▀ ▀▄ █    █      \r\n"
						+ "▐    █        █▄▄▄█    ▀▄         █▄▄▄█ ▐    █      ▐  █    █   █▄▄▄█    ▀▄       ▐ █    █   █▄▄▄▄▄  ▐    █          ▐  █    █  ▐  █    █   █▄▄▄▀  ▐  █▀▀█▀    █▄▄▄█ ▐    █      \r\n"
						+ "    █        ▄▀   █ ▀▄   █       ▄▀   █     █         █    █   ▄▀   █ ▀▄   █        █    █   █    ▌      █             █    █     █    █    █   █   ▄▀    █   ▄▀   █     █       \r\n"
						+ "  ▄▀▄▄▄▄▄▄▀ █   ▄▀   █▀▀▀       █   ▄▀    ▄▀▄▄▄▄▄▄▀ ▄▀   ▄▀   █   ▄▀   █▀▀▀        ▄▀▄▄▄▄▀  ▄▀▄▄▄▄     ▄▀▄▄▄▄▄▄▀        ▀▄▄▄▄▀  ▄▀   ▄▀    ▄▀▄▄▄▀  █     █   █   ▄▀    ▄▀▄▄▄▄▄▄▀ \r\n"
						+ "  █         ▐   ▐    ▐          ▐   ▐     █         █    █    ▐   ▐    ▐          █     ▐   █    ▐     █                        █    █    █    ▐   ▐     ▐   ▐   ▐     █         \r\n"
						+ "  ▐                                       ▐         ▐    ▐                        ▐         ▐          ▐                        ▐    ▐    ▐                            ▐         ");

		// Pide la clave para iniciar el juego
		boolean partida = false;
		while (!partida) {
			System.out.println("\nIntroduce la clave para iniciar la partida:");
			if (sc.hasNextInt() || sc.hasNextDouble()) {
				sc.nextLine();
				System.err.println("Por favor, introduce una clave válida.");
				continue;
			} else {
				String clave = sc.next();
				if (clave.equals("jugones")) {
					partida = true;
				} else {
					sc.nextLine();
					System.err.println("Clave incorrecta, inténtalo de nuevo.");
					continue;
				}
			}
		}
		// Inicializa la partida tras insertar la clave
		System.out.println("Empieza la partida");

		// CREAR LOS TRES PERSONAJES

		hunterMago mago = new hunterMago();
		hunterNigromante nigromante = new hunterNigromante();
		hunterCaballero caballero = new hunterCaballero();

		// Crear el combate

		MotorCombate spar = new MotorCombate();

		// PREVISUALIZACION HORIZONTAL DE LAS TRES CLASES

		System.out.println("\n==================== SELECCION DE CAZADOR ====================");

		// NOMBRES DE LOS PERSONAJES
		System.out.printf("%-25s %-25s %-25s%n", "MAGO", "NIGROMANTE", "CABALLERO");

		System.out.println("--------------------------------------------------------------------------");

		// MOSTRAR ESTADISTICAS EN PARALELO

		System.out.printf("%-25s %-25s %-25s%n", "Vida: " + mago.vida, "Vida: " + nigromante.vida,
				"Vida: " + caballero.vida);

		System.out.printf("%-25s %-25s %-25s%n", "Ataque: " + mago.ataqueFisico, "Ataque: " + nigromante.ataqueFisico,
				"Ataque: " + caballero.ataqueFisico);

		System.out.printf("%-25s %-25s %-25s%n", "Magia: " + mago.poderMagico, "Magia: " + nigromante.poderMagico,
				"Magia: " + caballero.poderMagico);

		System.out.printf("%-25s %-25s %-25s%n", "Defensa: " + mago.defensa, "Defensa: " + nigromante.defensa,
				"Defensa: " + caballero.defensa);

		System.out.printf("%-25s %-25s %-25s%n", "Velocidad: " + mago.velocidad, "Velocidad: " + nigromante.velocidad,
				"Velocidad: " + caballero.velocidad);

		System.out.printf("%-25s %-25s %-25s%n", "Mana: " + mago.mana, "Mana: " + nigromante.mana,
				"Mana: " + caballero.mana);

		System.out.println("--------------------------------------------------------------------------");

//====================================================================================================================
//=======================================================================================================================
		// Seleccion de hunter : MAGO / CABALLERO / NIGROMANTE

		int opcion;

		// SELECCION DE PERSONAJE
		do {
			System.out.println("\n=== LAS ALMAS DEL UMBRAL ===");
			System.out.println("1. Mago");
			System.out.println("2. Caballero");
			System.out.println("3. Nigromante");
			System.out.print("Elige tu personaje: ");

			opcion = sc.nextInt();

		} while (opcion < 1 || opcion > 3); // Mientras sea un numero que NO ESTE DENTRO del rango se vuelve a ejecutar.

		sc.nextLine(); // Para volever a hacer otra linea y escribir de nuevo el valor de "opcion".

		String ruta = ""; // Se crean las variables para luego poder ser reemplazadas
							// con los valores correspondientes segun el cazador que se elija.
		String finalJuego = "";
		String[] guardianes = null;

		int vida = 0;
		int ataqueFisico = 0;
		int poderMagico = 0;
		int defensa = 0;
		int velocidad = 0;
		int mana = 0;
		int estamina = 0;

		// SELECCIONAR DATOS DEL PERSONAJE
		if (opcion == 1) {

			mago.StatsMago();

			vida = mago.vida;
			ataqueFisico = mago.ataqueFisico;
			poderMagico = mago.poderMagico;
			defensa = mago.defensa;
			velocidad = mago.velocidad;
			mana = mago.mana;

			ruta = mago.ruta;
//            finalJuego = mago.finalJuego;
//            guardianes = mago.guardianes;

		} else if (opcion == 2) {

			caballero.StatsCaballero();

			vida = caballero.vida;
			ataqueFisico = caballero.ataqueFisico;
			poderMagico = caballero.poderMagico;
			defensa = caballero.defensa;
			velocidad = caballero.velocidad;
			mana = caballero.mana;
			estamina = caballero.estamina;

			ruta = caballero.ruta;
//            finalJuego = caballero.finalJuego;
//            guardianes = caballero.guardianes;

		} else {

			nigromante.StatsNigromante();

			vida = nigromante.vida;
			ataqueFisico = nigromante.ataqueFisico;
			poderMagico = nigromante.poderMagico;
			defensa = nigromante.defensa;
			velocidad = nigromante.velocidad;
			mana = nigromante.mana;

			ruta = nigromante.ruta;
//            finalJuego = nigromante.finalJuego;
//            guardianes = nigromante.guardianes;
		}

		// MOSTRAR RUTA
		System.out.println("\nRuta seleccionada: " + ruta);

		MotorDialogo msg = new MotorDialogo();

		DatosCompartidos.dialogoActual = "Hace cientos de años, en un reino medieval llamado Eldoria, existía un pequeño pueblo conocido como "
				+ "Valdoria. Era un lugar próspero, rodeado de bosques, montañas y antiguos caminos comerciales. Sus "
				+ "habitantes vivían de la agricultura, la minería y el comercio, y el pueblo era conocido por su gran "
				+ "campanario, cuya campana sonaba cada noche para anunciar el descanso. "
				+ "Sin embargo, bajo sus cimientos se ocultaba algo mucho más antiguo: una cámara subterránea "
				+ "construida sobre un lugar conocido como el Umbral, un punto donde, según las antiguas creencias, se "
				+ "encontraban el mundo de los vivos y el de los muertos. "
				+ "Todo cambió durante una época de hambruna y enfermedad que terminó devastando el pueblo. Ante "
				+ "la muerte de cientos de habitantes, el gobernante de Valdoria y un grupo de eruditos intentaron "
				+ "realizar un ritual prohibido para evitar que las almas de los fallecidos abandonasen el mundo. "
				+ "El ritual debía conservar las almas temporalmente hasta encontrar una manera de devolverles la vida. "
				+ "Sin embargo, algo salió mal. "
				+ "La campana del pueblo comenzó a sonar por sí sola, el cielo se oscureció y una niebla negra cubrió las "
				+ "calles. Las almas quedaron atrapadas entre ambos mundos y los habitantes que todavía permanecían "
				+ "vivos desaparecieron sin dejar rastro. " + "\nLA NOCHE DEL ÚLTIMO REPIQUE\n "
				+ "Aquella noche pasó a conocerse como La Noche del Último Repique. Desde entonces, Valdoria permanece "
				+ "aislada del resto del reino. Sus edificios están destruidos, los caminos han desaparecido bajo la vegetación "
				+ "y las almas de sus antiguos habitantes continúan vagando por sus calles. "
				+ "Pero no todas están libres. Algunas fueron encerradas en objetos, otras permanecen dentro de "
				+ "criaturas deformadas y otras han perdido completamente sus recuerdos. "
				+ "Con el paso de los siglos, cuatro grandes sellos quedaron establecidos alrededor del Umbral para "
				+ "impedir que las almas escapasen o que alguien pudiera controlarlas. Estos sellos están protegidos por "
				+ "los llamados Guardianes de Almas. "
				+ "Son seres que anteriormente estuvieron relacionados con los habitantes de Valdoria, aunque la "
				+ "maldición los transformó en criaturas monstruosas encargadas de proteger las almas. " + "";
		// Introducción común
		msg.dialogo();

		// Diferentes rutas
		if (ruta.equals(caballero.ruta)) {
			System.out.println("Ruta del Juramento");

			// Establece las estadísticas del cazador

			DatosCompartidos.vidaHunter = vida;
			DatosCompartidos.ataqueFisicoHunter = ataqueFisico;
			DatosCompartidos.poderMagicoHunter = poderMagico;
			DatosCompartidos.defensaHunter = defensa;
			DatosCompartidos.velocidadHunter = velocidad;
			DatosCompartidos.manaHunter = mana;
			DatosCompartidos.estaminaHunter = estamina;

//			// Simulación de la selección de guardian: ReinaJuramento:
//
//			DatosCompartidos.vidaGuardian = ReinaJuramento.vida;
//			DatosCompartidos.ataqueFisicoGuardian = ReinaJuramento.ataqueFisico;
//			DatosCompartidos.poderMagicoGuardian = ReinaJuramento.poderMagico;
//			DatosCompartidos.defensaGuardian = ReinaJuramento.defensa;
//			DatosCompartidos.velocidadGuardian = ReinaJuramento.velocidad;
//			DatosCompartidos.manaGuardian = ReinaJuramento.mana;
//			DatosCompartidos.estaminaGuardian = ReinaJuramento.estamina;

//			spar.combate();

			// COMIENZA EL GUIÓN
		} else if (ruta.equals(mago.ruta)) {
			System.out.println("Ruta Arcana");

			// Establece las estadísticas del cazador

			DatosCompartidos.vidaHunter = vida;
			DatosCompartidos.ataqueFisicoHunter = ataqueFisico;
			DatosCompartidos.poderMagicoHunter = poderMagico;
			DatosCompartidos.defensaHunter = defensa;
			DatosCompartidos.velocidadHunter = velocidad;
			DatosCompartidos.manaHunter = mana;
			DatosCompartidos.estaminaHunter = estamina;

			// COMIENZA EL GUIÓN
		} else if (ruta.equals(nigromante.ruta)) {
			System.out.println("Ruta de los Muertos");
			// Establece las estadísticas del cazador

			DatosCompartidos.vidaHunter = vida;
			DatosCompartidos.ataqueFisicoHunter = ataqueFisico;
			DatosCompartidos.poderMagicoHunter = poderMagico;
			DatosCompartidos.defensaHunter = defensa;
			DatosCompartidos.velocidadHunter = velocidad;
			DatosCompartidos.manaHunter = mana;
			DatosCompartidos.estaminaHunter = estamina;

			// COMIENZA EL GUIÓN
		}
	}
}
