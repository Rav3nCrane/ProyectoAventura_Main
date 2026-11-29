package proyectoAventura;

import java.util.Scanner;

import proyectoAventura.guardianes.caballero.ReinaJuramento;
import proyectoAventura.guardianes.caballero.ColosoPenitente;
import proyectoAventura.guardianes.caballero.MariscalSangriento;
import proyectoAventura.guardianes.caballero.VigilanteHierro;
import proyectoAventura.guardianes.mago.ArchivistaHueco;
import proyectoAventura.guardianes.mago.AstrologoCristal;
import proyectoAventura.guardianes.mago.CampaneraCiega;
import proyectoAventura.guardianes.mago.ReyOrbita;
import proyectoAventura.guardianes.nigromante.Barquero;
import proyectoAventura.guardianes.nigromante.CoroVoces;
import proyectoAventura.guardianes.nigromante.DevoradorAlmas;
import proyectoAventura.guardianes.nigromante.ViudaRaices;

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
			DatosCompartidos.dialogoActual = "### ESCENA 1. EL REGRESO A VALDORIA\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[La pantalla aparece completamente negra. Se escucha el sonido de una campana lejana. Poco a poco, aparece Valdoria cubierta por una espesa niebla. Las calles están abandonadas y las luces de algunas casas parpadean.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Así que este es el lugar al que vino mi maestro antes de desaparecer...";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Sus notas hablaban de un ritual, de almas atrapadas y de cuatro guardianes. Si todavía queda algo de él en este lugar, lo encontraré.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Una voz susurra desde el cementerio.]\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Voz desconocida:**  \r\n" + "Los muertos no siempre desean regresar...";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Entonces escucharé lo que tengan que decir. No he venido a imponerles mi voluntad.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Malachar atraviesa las puertas del cementerio. Las raíces de los árboles comienzan a moverse y algunas tumbas se abren lentamente.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "### ESCENA 2. EL RITUAL DE LAS TRES ALMAS";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Malachar llega hasta un antiguo altar rodeado de tumbas. Sobre él aparecen tres runas luminosas.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Este altar está conectado con las almas del cementerio. Si consigo activar el ritual, podré recuperar parte de su energía espiritual.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Una voz emerge del altar.]";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
					+ "Recuerda los símbolos, nigromante. El orden de las almas no debe alterarse.\r\n" + "";
			msg.dialogo();
			hunterNigromante.Minijuego1Nigromante();
			if (DatosCompartidos.minijuegoGanado) {
				// Minijuego ganado
				DatosCompartidos.dialogoActual = "[Las tres runas brillan y una energía espiritual entra en el cuerpo de Malachar.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "La energía ha respondido. Todavía puedo escuchar sus voces.\r\n" + "";
				msg.dialogo();
			} else {
				// Minijuego perdido
				DatosCompartidos.dialogoActual = "[Las runas se apagan y el altar pierde su brillo.]\r\n" + "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "No he conseguido establecer la conexión. Tendré que continuar sin esta energía.\r\n" + "";
				msg.dialogo();
			}
			DatosCompartidos.minijuegoGanado = false;
			DatosCompartidos.dialogoActual = "### ESCENA 3. PRIMER GUARDIÁN: LA VIUDA DE LAS RAÍCES\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Un ruido surge de las profundidades del cementerio. Las raíces comienzan a romper las lápidas y una criatura femenina aparece entre los árboles. Su cuerpo está cubierto de raíces, flores marchitas y huesos. Una máscara de madera oculta su rostro.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Mirena:**  \r\n"
					+ "¡Aléjate de las tumbas! ¡No permitiré que nadie vuelva a perturbar su descanso!\r\n" + "\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "No quiero hacerles daño. Busco liberar a las almas que quedaron atrapadas.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Mirena:**  \r\n"
					+ "¡Yo los protegí! ¡Los enterré con mis propias manos! ¡No dejaré que me los arrebates!\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: La Viuda de las Raíces – Mirena, la Jardinera]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Durante el combate, Mirena controla las raíces del cementerio, crea plantas venenosas, utiliza cadáveres para atacar y desaparece bajo tierra para reaparecer en diferentes puntos de la arena. Malachar responde con invocaciones, cadenas espectrales y ataques de energía oscura.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.vidaGuardian = ViudaRaices.vida;
			DatosCompartidos.ataqueFisicoGuardian = ViudaRaices.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = ViudaRaices.poderMagico;
			DatosCompartidos.defensaGuardian = ViudaRaices.defensa;
			DatosCompartidos.velocidadGuardian = ViudaRaices.velocidad;
			DatosCompartidos.manaGuardian = ViudaRaices.mana;
			DatosCompartidos.estaminaGuardian = ViudaRaices.estamina;
			spar.combate();
			if (MotorCombate.combate()) {
				// Combate ganado
				DatosCompartidos.dialogoActual = "[Mirena cae al suelo. Las raíces dejan de moverse y su máscara se rompe. Una figura espiritual aparece entre los árboles.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Mirena:**  \r\n"
						+ "Solo quería protegerlos... No sabía que habían quedado atrapados para siempre.\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "La maldición os arrebató incluso el derecho a descansar.\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "[Malachar recupera el primer fragmento del sello y recibe recuerdos de los enterramientos realizados durante la epidemia.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "Estas memorias... muestran cómo comenzó todo. Aún quedan demasiadas almas por encontrar.\r\n"
						+ "";
				msg.dialogo();
			} else {
				// Combate perdido. Final malo.
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "Estas memorias... muestran cómo comenzó todo. Aún quedan demasiadas almas por encontrar.\r\n"
						+ "\r\n"
						+ "";
				msg.dialogo();
				System.err.println("Malachar es derrotado...");
				// Fin del juego.
				break;
			}
			DatosCompartidos.dialogoActual = "### ESCENA 4. EL JUICIO DE LOS ESPÍRITUS\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Malachar abandona el cementerio y llega al Río de los Susurros. Una barca construida con huesos y madera podrida aparece entre la niebla. Tres espíritus se manifiestan en la orilla.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Espíritu 1:**  \r\n" + "El espíritu 2 está mintiendo.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Espíritu 2:**  \r\n" + "El espíritu 3 está mintiendo.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Espíritu 3:**  \r\n" + "Los espíritus 1 y 2 están mintiendo.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Tres voces... pero solo una dice la verdad. No permitiré que volváis a confundirme.\r\n" + "";
			msg.dialogo();
			hunterNigromante.Minijuego2Nigromante();
			if (DatosCompartidos.minijuegoGanado) {
				// Minijuego ganado
				DatosCompartidos.dialogoActual = "[El espíritu elegido se ilumina. Los demás desaparecen y una corriente de agua abre el camino hacia la barca.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Espíritu 2:**  \r\n"
						+ "Has encontrado la verdad. El barquero te espera al otro lado.\r\n" + "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n" + "Entonces no perderé más tiempo.\r\n" + "";
				msg.dialogo();
			} else {
				// Minijuego perdido
				DatosCompartidos.dialogoActual = "[Los espíritus desaparecen entre risas y susurros. La verdad queda oculta.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "Me han engañado... No importa. Encontraré otra forma de cruzar.\r\n" + "";
				msg.dialogo();
			}
			DatosCompartidos.minijuegoGanado = false;
			DatosCompartidos.dialogoActual = "### ESCENA 5. SEGUNDO GUARDIÁN: EL BARQUERO SIN ROSTRO\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[La barca se detiene frente a Malachar. En su interior aparece una figura encapuchada sin rostro, que sostiene una larga pértiga cubierta de cadenas.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Ferrán:**  \r\n"
					+ "Todos los que suben a mi barca tienen un destino. Algunos cruzan el río, otros jamás regresan.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "¿Eres Ferrán? El barquero que intentó ayudar a escapar a los habitantes de Valdoria.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Ferrán:**  \r\n"
					+ "Ese nombre ya no significa nada. Solo queda el río, la barca y las almas que debo transportar.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "No puedes seguir condenándolas a vagar entre los dos mundos.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Ferrán:**  \r\n" + "¡Nadie puede escapar de esta corriente!\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: El Barquero sin Rostro – Ferrán, el Barquero]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Ferrán combate desde su barca utilizando cadenas, golpes con la pértiga y corrientes de agua oscura. Durante el enfrentamiento invoca espíritus que intentan arrastrar a Malachar al río. El nigromante utiliza sus poderes para inmovilizarlo y resistir los ataques.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.vidaGuardian = Barquero.vida;
			DatosCompartidos.ataqueFisicoGuardian = Barquero.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = Barquero.poderMagico;
			DatosCompartidos.defensaGuardian = Barquero.defensa;
			DatosCompartidos.velocidadGuardian = Barquero.velocidad;
			DatosCompartidos.manaGuardian = Barquero.mana;
			DatosCompartidos.estaminaGuardian = Barquero.estamina;
			spar.combate();
			if (MotorCombate.combate()) {
				// Combate ganado
				DatosCompartidos.dialogoActual = "[La barca se detiene. Las cadenas caen al agua y la corriente comienza a tranquilizarse.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Ferrán:**  \r\n"
						+ "Intenté salvarlos... pero el río terminó convirtiéndose en una frontera que nunca pude cruzar.\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "Tu sufrimiento ha terminado. Ya no tienes que transportar a los muertos.\r\n" + "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "[Malachar obtiene el segundo fragmento del sello y accede a una zona de antiguos rituales funerarios.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "Dos fragmentos. Cada guardián conserva una parte de la tragedia. Debo descubrir qué ocurrió realmente.\r\n"
						+ "";
				msg.dialogo();
			} else {
				// Combate perdido. Final malo.
				System.err.println("Malachar es derrotado...");
				// Fin del juego.
				break;
			}
			DatosCompartidos.dialogoActual = "### ESCENA 6. EL EQUILIBRIO DE LAS ALMAS\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Malachar llega a una cámara funeraria. En el centro hay un círculo de piedra rodeado de símbolos. Una pequeña luz espiritual aparece sobre él.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
					+ "La energía de los muertos está desequilibrada. Si quieres atravesar este lugar, deberás controlar su fuerza.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "He aprendido que las almas no son herramientas. No permitiré que su energía vuelva a descontrolarse.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
					+ "Entonces demuestra que eres capaz de mantener el equilibrio.\r\n" + "";
			msg.dialogo();
			hunterNigromante.Minijuego3Nigromante();
			if (DatosCompartidos.minijuegoGanado) {
				// Minijuego ganado
				DatosCompartidos.dialogoActual = "[La energía se estabiliza y los símbolos del suelo comienzan a brillar.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n" + "Has comprendido el equilibrio. Puedes continuar.\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "Las almas necesitan libertad, no otra prisión.\r\n" + "";
				msg.dialogo();
			} else {
				// Minijuego perdido
				DatosCompartidos.dialogoActual = "[La energía se descontrola y una onda espiritual recorre la cámara. Las luces desaparecen.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "He perdido el control de la energía. Tendré que seguir adelante sin haber conseguido estabilizarla.\r\n"
						+ "";
				msg.dialogo();
			}
			DatosCompartidos.minijuegoGanado = false;
			DatosCompartidos.dialogoActual = "### ESCENA 7. LA CAZA DE LOS ESPECTROS\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Malachar entra en una antigua sala de la Catedral de las Almas. En el suelo aparece una cuadrícula formada por nueve posiciones. Varias sombras se desplazan entre las columnas.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Puedo sentir tres presencias escondidas. Si consigo encontrarlas, quizá pueda descubrir qué mantiene unidos a los espíritus de esta catedral.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Los espectros desaparecen entre las sombras.]\r\n" + "";
			msg.dialogo();
			hunterNigromante.Minijuego4Nigromante();
			if (DatosCompartidos.minijuegoGanado) {
				// Minijuego ganado
				DatosCompartidos.dialogoActual = "[Los tres espectros aparecen y se agrupan frente a Malachar. Sus voces señalan una figura situada en el centro de la catedral.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Espectro:**  \r\n"
						+ "La voz que nos mantiene unidos... se encuentra entre las demás.\r\n" + "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "Entonces ya sé dónde debo dirigir mis poderes.\r\n" + "";
				msg.dialogo();
			} else {
				// Minijuego perdido
				DatosCompartidos.dialogoActual = "[Los espectros desaparecen y sus voces se mezclan con los cantos de la catedral.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "He perdido su rastro. Tendré que descubrir qué ocurre dentro de esta catedral por mi cuenta.\r\n"
						+ "";
				msg.dialogo();
			}
			DatosCompartidos.minijuegoGanado = false;
			DatosCompartidos.dialogoActual = "### ESCENA 8. TERCER GUARDIÁN: EL CORO DE LAS VOCES PERDIDAS\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[En el centro de la catedral aparecen varias figuras encapuchadas que flotan alrededor de una figura central. De sus bocas oscuras salen cientos de voces superpuestas.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Coro:**  \r\n"
					+ "¡Escucha nuestras voces! ¡Recuerda nuestros nombres! ¡No permitiremos que vuelvas a separarnos!\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Vosotras erais las encargadas de los cantos funerarios de Valdoria. Vuestras voces quedaron unidas a las almas durante el ritual.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Coro:**  \r\n"
					+ "¡No existe descanso! ¡No existe despedida! ¡Solo queda nuestro canto!\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "No sois culpables de lo que ocurrió. Pero no puedo permitir que sigáis atrapadas aquí.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: El Coro de las Voces Perdidas – Las Hermanas de Valdoria]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[El combate se desarrolla contra varios espíritus. Cada uno utiliza ataques diferentes: proyectiles, explosiones de energía, gritos que paralizan y zonas de daño. Malachar debe identificar qué figura mantiene unido al grupo y concentrar sus ataques en ella.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.vidaGuardian = CoroVoces.vida;
			DatosCompartidos.ataqueFisicoGuardian = CoroVoces.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = CoroVoces.poderMagico;
			DatosCompartidos.defensaGuardian = CoroVoces.defensa;
			DatosCompartidos.velocidadGuardian = CoroVoces.velocidad;
			DatosCompartidos.manaGuardian = CoroVoces.mana;
			DatosCompartidos.estaminaGuardian = CoroVoces.estamina;
			spar.combate();
			if (MotorCombate.combate()) {
				// Combate ganado
				DatosCompartidos.dialogoActual = "[Las figuras comienzan a separarse. Las voces se apagan hasta que solo queda un susurro.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Coro:**  \r\n"
						+ "Gracias... Ya no podemos recordar nuestros nombres. Pero alguien debe recordar lo que ocurrió aquí.\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "[Malachar obtiene el tercer fragmento del sello y una memoria relacionada con su antiguo maestro. Durante unos instantes aparece una imagen fragmentada de un viajero que investigaba los secretos de Valdoria.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "Esa memoria... tiene relación con mi maestro. Estuvo aquí. Su desaparición no fue casualidad.\r\n"
						+ "";
				msg.dialogo();
			} else {
				// Combate perdido. Final malo.
				System.err.println("Malachar es derrotado...");
				// Fin del juego.
				break;
			}
			DatosCompartidos.dialogoActual = "### ESCENA 9. EL PACTO PROHIBIDO\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Malachar llega a la Cripta de los Sacrificios. El suelo está cubierto de restos de armaduras y cadáveres. En el centro de la sala aparece un espíritu que le ofrece tres pactos.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
					+ "Has llegado demasiado lejos para abandonar ahora. Pero todo poder tiene un precio, nigromante.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "No necesito más poder del que puedo controlar.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
					+ "Entonces elige. Sacrifica parte de ti o continúa debilitado.\r\n" + "";
			msg.dialogo();
			// La elección del pacto modifica los recursos de Malachar.
			hunterNigromante.Minijuego5Nigromante();
			DatosCompartidos.dialogoActual = "[La elección modifica los recursos de Malachar. El espíritu desaparece una vez sellado el pacto.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Cada vez estoy más cerca del Umbral. No permitiré que nada me aparte de mi objetivo.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "### ESCENA 10. CUARTO GUARDIÁN: EL DEVORADOR DE ALMAS\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Un enorme ruido sacude la cripta. Los cadáveres comienzan a levantarse y se unen formando una criatura gigantesca. Su cuerpo está compuesto por restos de armaduras, huesos y cientos de rostros atrapados. Una enorme boca se abre en el centro de su torso.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Norgath:**  \r\n" + "Más... almas...\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Norgath, el Hambre Eterna. Las almas que intentaron escapar terminaron formando tu cuerpo.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Norgath:**  \r\n" + "No hay nombres. No hay recuerdos. Solo hambre.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Las has consumido hasta borrar lo que eran. No eres su salvación. Eres su prisión.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Norgath comienza a avanzar hacia Malachar.]\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: El Devorador de Almas – Norgath, el Hambre Eterna]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Norgath utiliza ataques físicos de gran alcance, absorbe espíritus de la arena, invoca criaturas menores y cambia de forma durante el combate. Malachar utiliza sus invocaciones, cadenas espectrales, drenaje de vida y explosiones necróticas para debilitarlo.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.vidaGuardian = DevoradorAlmas.vida;
			DatosCompartidos.ataqueFisicoGuardian = DevoradorAlmas.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = DevoradorAlmas.poderMagico;
			DatosCompartidos.defensaGuardian = DevoradorAlmas.defensa;
			DatosCompartidos.velocidadGuardian = DevoradorAlmas.velocidad;
			DatosCompartidos.manaGuardian = DevoradorAlmas.mana;
			DatosCompartidos.estaminaGuardian = DevoradorAlmas.estamina;
			spar.combate();
			if (MotorCombate.combate()) {
				// Combate ganado
				DatosCompartidos.dialogoActual = "[Norgath comienza a desmoronarse. Los rostros atrapados en su cuerpo recuperan brevemente su identidad antes de convertirse en pequeñas luces.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Norgath:**  \r\n" + "Mis... almas...\r\n" + "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n" + "Ya no volverás a devorarlas.\r\n" + "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "[Malachar obtiene el cuarto y último fragmento del sello. La puerta que conduce a la cámara del Umbral comienza a abrirse.]\r\n"
						+ "";
				msg.dialogo();
				DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
						+ "Cuatro guardianes. Cuatro fragmentos. Ahora podré descubrir qué ocurrió con las almas... y qué le sucedió a mi maestro.\r\n"
						+ "";
				msg.dialogo();
			} else {
				// Combate perdido. Final malo.
				System.err.println("Malachar es derrotado...");
				// Fin del juego.
				break;
			}
			// FINAL BUENO – EL ÚLTIMO DESCANSO
			DatosCompartidos.dialogoActual = "# FINAL BUENO – EL ÚLTIMO DESCANSO\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Malachar entra en la cámara del Umbral. Una enorme estructura circular ilumina la estancia. Miles de pequeñas luces flotan en el aire: cada una representa el alma de uno de los antiguos habitantes de Valdoria.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[En el centro se encuentra el Corazón del Umbral. Cuando Malachar se acerca, las almas comienzan a reunirse a su alrededor. Algunas susurran su nombre.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Tantas voces... Tantas vidas que han permanecido atrapadas durante siglos.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Malachar deja caer su bastón y extiende una mano hacia las almas.]\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Voz espiritual:**  \r\n" + "¿Nos dejarás marchar?\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Malachar permanece en silencio durante unos instantes.]\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Durante demasiado tiempo he creído que salvaros significaba manteneros junto a mí. Pero no he venido hasta aquí para convertirme en vuestro nuevo guardián.\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n"
					+ "Merecéis descansar. Ya no tenéis que permanecer en este mundo.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Una luz oscura envuelve la cámara. Las almas comienzan a abandonar el Corazón del Umbral y ascienden lentamente hacia el cielo.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[La niebla que cubría Valdoria comienza a desaparecer. Por primera vez en siglos, la campana del pueblo permanece en silencio.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**Malachar:**  \r\n" + "Descansad. Ya nadie volverá a encerraros.\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[Malachar observa cómo las últimas luces desaparecen en el cielo. Su búsqueda ha terminado, aunque nunca ha descubierto por completo qué le ocurrió a su maestro.]\r\n"
					+ "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "[La pantalla se funde a negro.]\r\n" + "";
			msg.dialogo();
			DatosCompartidos.dialogoActual = "**FIN – EL ÚLTIMO DESCANSO**\r\n" + "";
			msg.dialogo();
		}
	}
}
