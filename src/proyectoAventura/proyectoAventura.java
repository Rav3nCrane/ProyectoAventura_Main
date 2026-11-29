package proyectoAventura;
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
			
			// ######################################################################## ESCENA 1. EL REGRESO A VALDORIA ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 1. EL REGRESO A VALDORIA\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[La pantalla aparece completamente negra. Se escucha el sonido del viento y el choque lejano de unas espadas. Poco a poco aparece Valdoria, cubierta por una espesa niebla. Sus murallas están destruidas y las calles permanecen abandonadas.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Sir Aldric Draken avanza lentamente por el camino. Lleva su espada y una armadura marcada por antiguas batallas.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Así que este es el lugar donde terminó todo... Valdoria.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Las historias hablaban de un ritual que condenó a sus habitantes y de cuatro guardianes que permanecieron protegiendo el sello.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric observa una antigua inscripción grabada sobre una piedra. En ella aparece el símbolo de un juramento.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "No sé qué ocurrió realmente aquí, pero no permitiré que esas almas continúen atrapadas.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Un sonido metálico resuena desde las murallas. Una figura armada aparece entre la niebla.]\r\n"
			        + "";
			msg.dialogo();


			// ######################################################################## ESCENA 2. PRIMER GUARDIÁN: EL VIGILANTE DE HIERRO ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 2. PRIMER GUARDIÁN: EL VIGILANTE DE HIERRO\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric llega a la entrada de la antigua fortaleza. Una enorme puerta de hierro bloquea el paso. Frente a ella aparece Garrick, el antiguo capitán de la guardia, cubierto por una armadura oscura y oxidada.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Garrick:**  \r\n"
			        + "¡Alto! Nadie puede cruzar estas puertas. La fortaleza debe permanecer protegida.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Garrick, Capitán de la Guardia. He venido a liberar las almas atrapadas en Valdoria.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Garrick:**  \r\n"
			        + "Mi deber es proteger esta fortaleza. Mientras siga en pie, nadie atravesará sus puertas.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Tu deber terminó hace mucho tiempo. Valdoria ya no necesita que la protejas.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Garrick:**  \r\n"
			        + "¡Entonces tendrás que derrotarme para demostrarlo!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: El Vigilante de Hierro – Garrick, Capitán de la Guardia]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Garrick utiliza golpes pesados con su espada, embestidas con el escudo y ataques que cubren una gran parte de la arena. Aldric debe aprovechar los momentos en los que Garrick queda expuesto después de sus ataques para contraatacar.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.vidaGuardian = VigilanteHierro.vida;
			DatosCompartidos.ataqueFisicoGuardian = VigilanteHierro.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = VigilanteHierro.poderMagico;
			DatosCompartidos.defensaGuardian = VigilanteHierro.defensa;
			DatosCompartidos.velocidadGuardian = VigilanteHierro.velocidad;
			DatosCompartidos.manaGuardian = VigilanteHierro.mana;
			DatosCompartidos.estaminaGuardian = VigilanteHierro.estamina;

			spar.combate();

			if (MotorCombate.combate()) {

			    // Combate ganado

			    DatosCompartidos.dialogoActual = "[Garrick cae de rodillas. Su espada golpea el suelo y la armadura comienza a abrirse lentamente.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Garrick:**  \r\n"
			            + "Mi guardia... Por fin ha terminado.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "Ya no tienes que seguir luchando. Puedes descansar.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Garrick desaparece lentamente. Una luz emerge de su armadura y se une al primer fragmento del sello.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "Un soldado que continuó cumpliendo sus órdenes incluso después de su muerte... Esto es lo que la maldición hizo con vosotros.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Combate perdido. Final malo.

			    DatosCompartidos.dialogoActual = "[Aldric cae derrotado frente a Garrick. Su espada se desliza por el suelo mientras la puerta de la fortaleza vuelve a cerrarse.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Se activa el final malo: El último defensor.]\r\n"
			            + "";
			    msg.dialogo();

			    System.err.println("Aldric es derrotado...");
			    return;
			}


			// ######################################################################## ESCENA 3. EL DUELO DE ESPADAS ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 3. EL DUELO DE ESPADAS\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Tras atravesar la fortaleza, Aldric llega a un patio de entrenamiento. En el centro hay varias armas clavadas en el suelo y tres figuras de madera colocadas frente a él.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Un antiguo campo de entrenamiento. Parece que alguien quería poner a prueba las habilidades de los soldados.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una voz resuena desde las paredes del patio.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Voz desconocida:**  \r\n"
			        + "Un verdadero caballero no depende únicamente de su fuerza. También debe saber cuándo atacar.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza Minijuego 1 - Duelo de Espadas - Ruta del Caballero]\r\n"
			        + "";
			msg.dialogo();

			hunterCaballero.Minijuego1Caballero();

			if (DatosCompartidos.minijuegoGanado) {

			    // Minijuego ganado

			    DatosCompartidos.dialogoActual = "[Las figuras de entrenamiento se desploman y una puerta lateral se abre.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "La técnica sigue siendo tan importante como la fuerza. Todavía recuerdo las lecciones de mi entrenamiento.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Minijuego perdido

			    DatosCompartidos.dialogoActual = "[Las figuras permanecen en pie y el mecanismo se bloquea. Una puerta secundaria se abre lentamente.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "No ha sido mi mejor combate, pero no dejaré que esto me detenga.\r\n"
			            + "";
			    msg.dialogo();
			}

			DatosCompartidos.minijuegoGanado = false;


			// ######################################################################## ESCENA 4. SEGUNDO GUARDIÁN: EL MARISCAL SANGRIENTO ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 4. SEGUNDO GUARDIÁN: EL MARISCAL SANGRIENTO\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric llega a una enorme plaza llena de armas rotas, estandartes desgarrados y restos de antiguas barricadas. En el centro aparece Roderic, el antiguo general de las milicias. Su armadura está cubierta de manchas oscuras y sostiene una enorme espada.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Roderic:**  \r\n"
			        + "¡La batalla continúa! ¡Todos los soldados deben mantener sus posiciones!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Roderic, General de las Milicias. La guerra terminó. No queda nadie a quien dirigir.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Roderic:**  \r\n"
			        + "¡No hemos perdido! ¡Mis soldados siguen aquí! ¡Todavía podemos defender Valdoria!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Tus soldados llevan siglos muertos. No puedes seguir condenándolos a luchar.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Roderic:**  \r\n"
			        + "¡Mientras yo siga en pie, ningún enemigo conquistará esta plaza!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Roderic levanta su espada y golpea el suelo. Una onda de energía recorre toda la plaza.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: El Mariscal Sangriento – Roderic, General de las Milicias]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Roderic utiliza ataques de gran alcance, golpes verticales y embestidas. Durante el combate invoca soldados espectrales que atacan a Aldric y refuerzan sus defensas. Aldric debe abrirse paso entre ellos y atacar al general cuando termine sus movimientos más pesados.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.vidaGuardian = MariscalSangriento.vida;
			DatosCompartidos.ataqueFisicoGuardian = MariscalSangriento.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = MariscalSangriento.poderMagico;
			DatosCompartidos.defensaGuardian = MariscalSangriento.defensa;
			DatosCompartidos.velocidadGuardian = MariscalSangriento.velocidad;
			DatosCompartidos.manaGuardian = MariscalSangriento.mana;
			DatosCompartidos.estaminaGuardian = MariscalSangriento.estamina;

			spar.combate();

			if (MotorCombate.combate()) {

			    // Combate ganado

			    DatosCompartidos.dialogoActual = "[Roderic cae sobre una rodilla. Los soldados espectrales dejan de luchar y sus armas se desvanecen.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Roderic:**  \r\n"
			            + "¿La batalla... ha terminado?\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "Sí. Ya no tienes que enviar a nadie a morir por esta ciudad.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Roderic:**  \r\n"
			            + "Entonces... que mis soldados puedan descansar.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Roderic desaparece. Una luz emerge de su espada y se une al segundo fragmento del sello.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Aldric contempla los estandartes destruidos y recuerda a los soldados que lucharon bajo su mando.]\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Combate perdido. Final malo.

			    DatosCompartidos.dialogoActual = "[Aldric cae derrotado en la plaza. Roderic levanta su espada mientras los soldados espectrales vuelven a formar filas.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Se activa el final malo: El último defensor.]\r\n"
			            + "";
			    msg.dialogo();

			    System.err.println("Aldric es derrotado...");
			    return;
			}


			// ######################################################################## ESCENA 5. LA PRUEBA DEL ARQUERO ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 5. LA PRUEBA DEL ARQUERO\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric abandona la plaza y llega a una antigua galería de tiro. Al fondo aparecen varios blancos colocados a distintas distancias. Sobre una mesa hay un arco y varias flechas.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Los soldados practicaban aquí su puntería. Parece que el mecanismo todavía funciona.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una inscripción aparece sobre los blancos.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Inscripción:**  \r\n"
			        + "Tres disparos. Tres oportunidades para demostrar tu precisión.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza Minijuego 2 - La Prueba del Arquero - Ruta del Caballero]\r\n"
			        + "";
			msg.dialogo();

			hunterCaballero.Minijuego2Caballero();

			if (DatosCompartidos.minijuegoGanado) {

			    // Minijuego ganado

			    DatosCompartidos.dialogoActual = "[Los blancos reciben los impactos y el mecanismo libera una llave que cae sobre la mesa.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "La precisión requiere paciencia. No siempre gana quien golpea más fuerte.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Minijuego perdido

			    DatosCompartidos.dialogoActual = "[Los blancos permanecen intactos y el mecanismo se detiene. Una pequeña abertura permite continuar por otro camino.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "No soy un arquero, pero todavía puedo seguir adelante.\r\n"
			            + "";
			    msg.dialogo();
			}

			DatosCompartidos.minijuegoGanado = false;


			// ######################################################################## ESCENA 6. TERCER GUARDIÁN: EL COLOSO PENITENTE ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 6. TERCER GUARDIÁN: EL COLOSO PENITENTE\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric llega hasta las ruinas de un antiguo monasterio. Las columnas están destruidas y el suelo está cubierto de símbolos religiosos. En el centro de la sala se encuentra una enorme figura arrodillada, cubierta por una armadura de piedra y cadenas.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[La figura levanta lentamente la cabeza. Es Halden, el antiguo guardián del monasterio.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Halden:**  \r\n"
			        + "Debo permanecer aquí... Debo cumplir mi penitencia...\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Halden, Guardián del Monasterio. ¿Qué pecado sigues intentando expiar?\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Halden:**  \r\n"
			        + "No pude proteger a los habitantes. No pude impedir que el ritual los condenara.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "No puedes cambiar lo que ocurrió castigándote eternamente.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Halden:**  \r\n"
			        + "¡Mi penitencia no terminará mientras quede una sola alma atrapada!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Halden se levanta. Las cadenas que rodean su cuerpo se rompen y el suelo tiembla bajo sus pies.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: El Coloso Penitente – Halden, Guardián del Monasterio]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Halden utiliza golpes capaces de agrietar el suelo, embestidas con su enorme cuerpo y ataques con las cadenas que lleva alrededor de sus brazos. Aldric debe esquivar sus movimientos más lentos y aprovechar los momentos en los que el coloso queda arrodillado para atacar.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.vidaGuardian = ColosoPenitente.vida;
			DatosCompartidos.ataqueFisicoGuardian = ColosoPenitente.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = ColosoPenitente.poderMagico;
			DatosCompartidos.defensaGuardian = ColosoPenitente.defensa;
			DatosCompartidos.velocidadGuardian = ColosoPenitente.velocidad;
			DatosCompartidos.manaGuardian = ColosoPenitente.mana;
			DatosCompartidos.estaminaGuardian = ColosoPenitente.estamina;

			spar.combate();

			if (MotorCombate.combate()) {

			    // Combate ganado

			    DatosCompartidos.dialogoActual = "[Halden cae de rodillas. Las cadenas que cubren su cuerpo se rompen y la armadura de piedra comienza a deshacerse.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Halden:**  \r\n"
			            + "¿He... cumplido finalmente mi penitencia?\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "No tienes que seguir sufriendo. La culpa no devolverá a los que perdiste.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Halden:**  \r\n"
			            + "Entonces... que mis últimas fuerzas sirvan para liberarlos.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Halden desaparece. Una luz emerge de sus cadenas y se une al tercer fragmento del sello.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Aldric recoge el fragmento y observa los símbolos del monasterio.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "Incluso quienes intentaron proteger Valdoria terminaron siendo prisioneros de su propia culpa.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Combate perdido. Final malo.

			    DatosCompartidos.dialogoActual = "[Aldric cae derrotado ante el Coloso Penitente. Las cadenas vuelven a rodear la sala y Halden regresa a su posición de penitencia.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Se activa el final malo: El último defensor.]\r\n"
			            + "";
			    msg.dialogo();

			    System.err.println("Aldric es derrotado...");
			    return;
			}


			// ######################################################################## ESCENA 7. LA DEFENSA DE LA MURALLA ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 7. LA DEFENSA DE LA MURALLA\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric abandona el monasterio y llega a una antigua muralla defensiva. Tres puertas de madera y hierro permanecen en pie. Desde el exterior se escuchan golpes y pasos de soldados.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Una última defensa. Los mecanismos siguen preparados para resistir un asedio.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una voz surge desde una de las torres.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Voz de la muralla:**  \r\n"
			        + "Tres puertas serán atacadas. Solo quien sepa defenderlas podrá continuar.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza Minijuego 3 - La Defensa de la Muralla - Ruta del Caballero]\r\n"
			        + "";
			msg.dialogo();

			hunterCaballero.Minijuego3Caballero();

			if (DatosCompartidos.minijuegoGanado) {

			    // Minijuego ganado

			    DatosCompartidos.dialogoActual = "[Las puertas resisten los ataques y los mecanismos defensivos se activan. Una de las puertas se abre para permitir el paso de Aldric.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "Una defensa bien organizada puede resistir incluso cuando parece que todo está perdido.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Minijuego perdido

			    DatosCompartidos.dialogoActual = "[Una de las puertas cede ante los golpes. El mecanismo deja de funcionar, pero Aldric consigue atravesar una abertura lateral.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "La muralla no ha resistido, pero todavía puedo continuar.\r\n"
			            + "";
			    msg.dialogo();
			}

			DatosCompartidos.minijuegoGanado = false;


			// ######################################################################## ESCENA 8. EL PUENTE DE LAS TRAMPAS ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 8. EL PUENTE DE LAS TRAMPAS\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric encuentra un puente de piedra que cruza un profundo abismo. Varias losas están agrietadas y algunas se encuentran cubiertas de símbolos.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Este puente parece estar protegido por algún tipo de mecanismo. Tendré que elegir bien dónde piso.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una inscripción aparece sobre la entrada del puente.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Inscripción:**  \r\n"
			        + "Cinco pasos separan al caballero de su destino. Un error puede ser el último.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza Minijuego 4 - El Puente de las Trampas - Ruta del Caballero]\r\n"
			        + "";
			msg.dialogo();

			hunterCaballero.Minijuego4Caballero();

			if (DatosCompartidos.minijuegoGanado) {

			    // Minijuego ganado

			    DatosCompartidos.dialogoActual = "[Aldric alcanza el otro extremo del puente. Las trampas dejan de funcionar y las losas se estabilizan.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "La paciencia me ha permitido cruzar. No todo se resuelve con la espada.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Minijuego perdido

			    DatosCompartidos.dialogoActual = "[Una de las losas se rompe y Aldric cae parcialmente al vacío. Consigue agarrarse al borde y subir por una zona lateral del puente.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "He estado cerca de caer... Tendré que tener más cuidado.\r\n"
			            + "";
			    msg.dialogo();
			}

			DatosCompartidos.minijuegoGanado = false;


			// ######################################################################## ESCENA 9. BUSCADOR DE TESOROS ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 9. BUSCADOR DE TESOROS\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Antes de llegar al último recinto, Aldric encuentra una cámara llena de cofres, piedras y antiguos objetos de la guardia. En el suelo hay varias marcas que indican dónde podrían estar escondidos algunos tesoros.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Parece que los antiguos soldados escondieron aquí parte de sus pertenencias.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una inscripción aparece sobre una losa de piedra.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Inscripción:**  \r\n"
			        + "Encuentra los tesoros ocultos, pero ten cuidado con las trampas que protegen la cámara.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza Minijuego 5 - Buscador de Tesoros - Ruta del Caballero]\r\n"
			        + "";
			msg.dialogo();

			hunterCaballero.Minijuego5Caballero();

			if (DatosCompartidos.minijuegoGanado) {

			    // Minijuego ganado

			    DatosCompartidos.dialogoActual = "[Los cinco tesoros han sido encontrados. Una pequeña caja se abre y revela una antigua insignia de la guardia.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "Estos objetos pertenecieron a quienes defendieron Valdoria. No deberían permanecer olvidados aquí.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Minijuego perdido

			    DatosCompartidos.dialogoActual = "[Las trampas se activan y la cámara comienza a cerrarse. Aldric consigue escapar antes de quedar atrapado.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "No he encontrado todos los tesoros, pero mi objetivo está más allá de esta cámara.\r\n"
			            + "";
			    msg.dialogo();
			}

			DatosCompartidos.minijuegoGanado = false;


			// ######################################################################## ESCENA 10. CUARTO GUARDIÁN: LA REINA DEL JURAMENTO ROTO ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 10. CUARTO GUARDIÁN: LA REINA DEL JURAMENTO ROTO\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric entra en el antiguo salón del trono. Las columnas están cubiertas de grietas y los estandartes reales cuelgan completamente desgarrados. Al fondo aparece Seraphine, la última soberana de Valdoria, sentada en su trono. Su armadura real está rota y sostiene una espada ceremonial.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Seraphine:**  \r\n"
			        + "Has llegado demasiado lejos, caballero. Este lugar no pertenece a los vivos.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Seraphine, última soberana de Valdoria. He venido a liberar a tu pueblo.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Seraphine:**  \r\n"
			        + "Mi pueblo... Mi reino... Todo lo que juré proteger desapareció aquella noche.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "El juramento que hiciste terminó convirtiéndose en una condena. No puedes seguir reteniendo a sus habitantes.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Seraphine:**  \r\n"
			        + "¡Juramos permanecer juntos! ¡Nadie abandonaría Valdoria! ¡Ni siquiera la muerte rompería nuestro vínculo!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Un juramento debe proteger a quienes lo hacen, no condenarlos para siempre.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Seraphine:**  \r\n"
			        + "Entonces tendrás que romper mi juramento por la fuerza.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Seraphine se levanta del trono. Su espada comienza a brillar y una energía oscura recorre el salón.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: La Reina del Juramento Roto – Seraphine, la Última Soberana]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Seraphine utiliza ataques rápidos con su espada, ondas de energía y golpes que cubren gran parte del salón. Durante el combate crea copias espectrales de antiguos soldados y utiliza su poder para protegerse. Aldric debe resistir sus ataques y aprovechar los momentos en los que la reina queda expuesta.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[En la última fase, Seraphine concentra toda su energía en su espada. El salón comienza a iluminarse y las almas atrapadas aparecen alrededor del trono.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.vidaGuardian = ReinaJuramento.vida;
			DatosCompartidos.ataqueFisicoGuardian = ReinaJuramento.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = ReinaJuramento.poderMagico;
			DatosCompartidos.defensaGuardian = ReinaJuramento.defensa;
			DatosCompartidos.velocidadGuardian = ReinaJuramento.velocidad;
			DatosCompartidos.manaGuardian = ReinaJuramento.mana;
			DatosCompartidos.estaminaGuardian = ReinaJuramento.estamina;

			spar.combate();

			if (MotorCombate.combate()) {

			    // Combate ganado

			    DatosCompartidos.dialogoActual = "[Seraphine cae lentamente frente al trono. Su espada ceremonial golpea el suelo y la energía que rodeaba el salón comienza a desaparecer.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Seraphine:**  \r\n"
			            + "Mi reino... ¿Qué será de él ahora?\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "Su gente podrá descansar. Tu reino no tiene que permanecer atrapado en esta noche para siempre.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Seraphine:**  \r\n"
			            + "Entonces... que mi último juramento sea liberar a quienes no pudieron marcharse.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Seraphine desaparece. El cuarto fragmento del sello emerge de su espada y se une a los otros tres.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Los cuatro fragmentos comienzan a flotar alrededor de Aldric. Detrás del trono aparece una puerta que conduce a la cámara del Umbral.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			            + "Los guardianes han caído. Ahora solo queda liberar a las almas que siguen atrapadas.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Combate perdido. Final malo.

			    DatosCompartidos.dialogoActual = "[Aldric cae derrotado ante Seraphine. La reina vuelve a sentarse en su trono mientras las almas regresan a la oscuridad.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Se activa el final malo: El último defensor.]\r\n"
			            + "";
			    msg.dialogo();

			    System.err.println("Aldric es derrotado...");
			    return;
			}


			// ######################################################################## FINAL BUENO. EL ÚLTIMO JURAMENTO ########################################################################

			DatosCompartidos.dialogoActual = "### FINAL BUENO – EL ÚLTIMO JURAMENTO\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric entra en la cámara del Umbral. En el centro de la estancia se encuentra una enorme estructura rodeada de cadenas y símbolos antiguos. Miles de pequeñas luces flotan alrededor de ella.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric se acerca al Corazón del Umbral. Los cuatro fragmentos del sello comienzan a brillar y las cadenas que rodean la estructura se rompen una a una.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Todo este tiempo... Las almas de Valdoria han permanecido atrapadas aquí.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Las pequeñas luces comienzan a elevarse por la cámara. Algunas adoptan la forma de antiguos habitantes y otras se limitan a brillar en silencio.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Garrick, Roderic, Halden, Seraphine... Todos permanecisteis aquí cumpliendo un deber que ya había terminado.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric levanta su espada y observa el Corazón del Umbral.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "No puedo devolveros la vida, pero sí puedo romper las cadenas que os mantienen prisioneros.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric clava su espada en el suelo. Una luz atraviesa toda la cámara y los símbolos del sello comienzan a desaparecer.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Voz de las almas:**  \r\n"
			        + "Por fin... Podemos descansar.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aldric:**  \r\n"
			        + "Mi último juramento será asegurarme de que nadie vuelva a sufrir esta condena.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[El Corazón del Umbral se apaga lentamente. Las almas comienzan a ascender hacia el cielo mientras la niebla que cubría Valdoria desaparece.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aldric permanece en silencio mientras contempla cómo las últimas luces abandonan la cámara.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**FIN – EL ÚLTIMO JURAMENTO**";
			msg.dialogo();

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
			
			// ######################################################################## ESCENA 1. EL DESCUBRIMIENTO DE VALDORIA ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 1. EL DESCUBRIMIENTO DE VALDORIA\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[La pantalla aparece completamente negra. Se escucha el sonido de unas páginas pasando y el murmullo de una energía mágica. Poco a poco aparece un camino cubierto de niebla que conduce hasta las ruinas de Valdoria.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian Velmor camina con un antiguo libro entre las manos. En sus páginas aparecen dibujos de símbolos arcanos y referencias al Umbral.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Valdoria... El lugar donde comenzó todo.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "La Academia prohibió continuar estas investigaciones, pero nunca consiguieron convencerme de que debían permanecer ocultas.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian abre su libro y observa un dibujo del Corazón del Umbral.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Un ritual capaz de conservar las almas después de la muerte... Si los documentos son ciertos, podría tratarse del mayor descubrimiento mágico de la historia.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una corriente de energía atraviesa las ruinas. A lo lejos aparece la silueta de una torre.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "El observatorio. Allí comenzó la investigación sobre el Umbral.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian guarda su libro y se dirige hacia la torre.]\r\n"
			        + "";
			msg.dialogo();


			// ######################################################################## ESCENA 2. EL ASTRÓLOGO DE CRISTAL ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 2. EL ASTRÓLOGO DE CRISTAL\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian entra en el Observatorio Abandonado. El interior está lleno de telescopios destruidos, libros antiguos y cristales suspendidos en el aire. En el techo aparecen representaciones de constelaciones que parecen moverse.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una figura humanoide formada por cristales y fragmentos de instrumentos astronómicos aparece frente a él. Sobre su cabeza flotan varios anillos mágicos.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aurelion:**  \r\n"
			        + "Otro investigador... Otro que viene buscando respuestas.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Aurelion, el Sabio de las Estrellas. Tus investigaciones aparecen mencionadas en los documentos de la Academia.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aurelion:**  \r\n"
			        + "Estudié las estrellas, las dimensiones y las fuerzas que separan la vida de la muerte. Descubrí algo que ningún hombre debería haber encontrado.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "El Umbral. Quiero conocer el ritual que desarrollaste.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aurelion:**  \r\n"
			        + "¿Conocerlo? ¿Acaso no comprendes que fue precisamente ese conocimiento lo que destruyó Valdoria?\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "No pienso marcharme sin descubrir la verdad.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Aurelion:**  \r\n"
			        + "Entonces demuestra que eres capaz de comprender lo que intentas controlar.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: El Astrólogo de Cristal – Aurelion, el Sabio de las Estrellas]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Aurelion utiliza rayos de energía, proyectiles mágicos y constelaciones que aparecen en el suelo. Edrian responde con proyectiles arcanos, lluvia de meteoros, escudos rúnicos y rayos dimensionales.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Durante la segunda fase, Aurelion crea varias copias cristalinas de sí mismo. Edrian debe identificar al original y evitar los ataques de las copias.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.vidaGuardian = AstrologoCristal.vida;
			DatosCompartidos.ataqueFisicoGuardian = AstrologoCristal.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = AstrologoCristal.poderMagico;
			DatosCompartidos.defensaGuardian = AstrologoCristal.defensa;
			DatosCompartidos.velocidadGuardian = AstrologoCristal.velocidad;
			DatosCompartidos.manaGuardian = AstrologoCristal.mana;
			DatosCompartidos.estaminaGuardian = AstrologoCristal.estamina;

			spar.combate();

			if (MotorCombate.combate()) {

			    // Combate ganado

			    DatosCompartidos.dialogoActual = "[Aurelion cae de rodillas. Los cristales que forman su cuerpo comienzan a desprenderse y los anillos mágicos pierden su brillo.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aurelion:**  \r\n"
			            + "Ahora lo comprendo... No has venido únicamente a estudiar mis investigaciones.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "Quiero saber qué ocurrió aquí. Necesito conocer el origen del ritual.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aurelion:**  \r\n"
			            + "Entonces mira... Esto fue lo que encontramos bajo Valdoria.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Una esfera de cristal aparece frente a Edrian. En su interior se proyecta una visión del primer experimento del Umbral.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Aurelion:**  \r\n"
			            + "Creímos que podríamos conservar las almas y controlar su energía. Pero aquello que descubrimos era mucho más antiguo que nosotros.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Aurelion desaparece. Edrian recoge el primer fragmento del sello y la memoria del inicio del ritual.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "El Umbral no fue creado por los investigadores. Ellos simplemente encontraron algo que ya existía.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Combate perdido. Final malo.

			    DatosCompartidos.dialogoActual = "[Edrian es derrotado por Aurelion. Su cuerpo cae al suelo mientras los cristales del observatorio comienzan a brillar.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Se activa el final malo: El último experimento.]\r\n"
			            + "";
			    msg.dialogo();

			    System.err.println("Edrian es derrotado...");
			    return;
			}


			// ######################################################################## ESCENA 3. LAS RUNAS OCULTAS ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 3. LAS RUNAS OCULTAS\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Tras abandonar el observatorio, Edrian encuentra una pequeña cámara de estudio. En el centro hay un altar cubierto de símbolos mágicos.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Estas runas parecen formar parte de un antiguo mecanismo de seguridad.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[El altar se ilumina y aparecen cinco símbolos diferentes.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Voz del altar:**  \r\n"
			        + "El conocimiento no se entrega a quienes no son capaces de recordarlo.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Un mecanismo de memoria. Sencillo, aunque bastante antiguo.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza Minijuego 1 - Las Runas Ocultas - Ruta del Mago]\r\n"
			        + "";
			msg.dialogo();

			hunterMago.Minijuego1Mago();

			if (DatosCompartidos.minijuegoGanado) {

			    // Minijuego ganado

			    DatosCompartidos.dialogoActual = "[La runa correcta comienza a brillar y el altar se abre. Una pequeña inscripción aparece en su interior.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "Interesante... El mecanismo reconoce la secuencia correcta. Estos símbolos pertenecen a los primeros estudios sobre el Umbral.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Minijuego perdido

			    DatosCompartidos.dialogoActual = "[El altar se apaga y las runas desaparecen.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "El mecanismo ha bloqueado el acceso. Tendré que continuar sin conocer lo que ocultaba.\r\n"
			            + "";
			    msg.dialogo();
			}

			DatosCompartidos.minijuegoGanado = false;


			// ######################################################################## ESCENA 4. EL CAMPANARIO DE VALDORIA ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 4. EL CAMPANARIO DE VALDORIA\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian llega al antiguo campanario. Una enorme campana oxidada cuelga de la torre. El suelo está cubierto de restos de madera y fragmentos de piedra.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una figura alta y delgada aparece al fondo. Lleva telas negras, tiene los ojos cosidos y arrastra una enorme campana.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Elvira:**  \r\n"
			        + "La campana... Siempre debe sonar...\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Elvira, la Campanera. Los documentos dicen que intentaste avisar a los habitantes antes de la catástrofe.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Elvira:**  \r\n"
			        + "¡Sonó demasiado tarde! ¡Nadie pudo escapar!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "El sonido quedó unido al ritual. Tu campana se convirtió en parte del sello.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Elvira:**  \r\n"
			        + "¡Debo seguir avisándolos! ¡Todavía tienen que salir!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "No queda nadie a quien avisar. La noche terminó hace siglos.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Elvira:**  \r\n"
			        + "¡MIENTRAS PUEDA SONAR, NADIE OLVIDARÁ!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: La Campanera Ciega – Elvira, la Campanera]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Elvira utiliza ondas sonoras que dañan a Edrian, golpes con la campana y explosiones que obligan a moverse continuamente. El mago debe aprovechar los momentos de silencio para atacar y evitar quedar atrapado en las ondas de sonido.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.vidaGuardian = CampaneraCiega.vida;
			DatosCompartidos.ataqueFisicoGuardian = CampaneraCiega.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = CampaneraCiega.poderMagico;
			DatosCompartidos.defensaGuardian = CampaneraCiega.defensa;
			DatosCompartidos.velocidadGuardian = CampaneraCiega.velocidad;
			DatosCompartidos.manaGuardian = CampaneraCiega.mana;
			DatosCompartidos.estaminaGuardian = CampaneraCiega.estamina;

			spar.combate();

			if (MotorCombate.combate()) {

			    // Combate ganado

			    DatosCompartidos.dialogoActual = "[La campana cae al suelo con un último repique. Elvira permanece inmóvil y las telas que cubren su cuerpo comienzan a deshacerse.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Elvira:**  \r\n"
			            + "¿Ya... no tengo que tocarla?\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "No. Intentaste salvarlos, pero el ritual convirtió tu último aviso en una condena.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Elvira:**  \r\n"
			            + "Entonces... que alguien recuerde que intenté advertirles.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Elvira desaparece. De la campana emerge una pequeña luz que se introduce en el segundo fragmento del sello.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Edrian recupera recuerdos de los últimos habitantes que intentaron escapar de Valdoria.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "La campana no fue la causa de la catástrofe. Fue una de las últimas señales de que algo iba terriblemente mal.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Combate perdido. Final malo.

			    DatosCompartidos.dialogoActual = "[Edrian es derrotado por Elvira. La campana emite un último sonido que resuena por todo Valdoria.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Se activa el final malo: El último experimento.]\r\n"
			            + "";
			    msg.dialogo();

			    System.err.println("Edrian es derrotado...");
			    return;
			}


			// ######################################################################## ESCENA 5. EL ACERTIJO DEL ESPÍRITU ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 5. EL ACERTIJO DEL ESPÍRITU\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian abandona el campanario y llega a un pasillo subterráneo. Tres figuras espirituales aparecen frente a una puerta cerrada.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
			        + "Antes de continuar, debes responder a una pregunta.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Un acertijo. Adelante.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
			        + "Siempre estoy contigo, pero desaparezco en la oscuridad. ¿Qué soy?\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Una sombra...\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
			        + "No basta con conocer la respuesta. Debes pronunciarla.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza Minijuego 2 - El Acertijo del Espíritu - Ruta del Mago]\r\n"
			        + "";
			msg.dialogo();

			hunterMago.Minijuego2Mago();

			if (DatosCompartidos.minijuegoGanado) {

			    // Minijuego ganado

			    DatosCompartidos.dialogoActual = "[El espíritu se aparta y la puerta se abre lentamente.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
			            + "Has respondido correctamente. El conocimiento todavía permanece en ti.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "Los acertijos son una forma bastante innecesaria de proteger una puerta, pero reconozco que funcionan.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Minijuego perdido

			    DatosCompartidos.dialogoActual = "[El espíritu se desvanece y la puerta permanece cerrada. Un mecanismo secundario se activa y abre un pasadizo lateral.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "Una respuesta incorrecta no significa que no exista otra forma de avanzar.\r\n"
			            + "";
			    msg.dialogo();
			}

			DatosCompartidos.minijuegoGanado = false;


			// ######################################################################## ESCENA 6. LOS CRISTALES MÁGICOS ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 6. LOS CRISTALES MÁGICOS\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian entra en una sala de experimentación. Tres cristales flotan sobre unos soportes de piedra. Cada uno muestra un número diferente.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Cristales de acumulación energética... Parece que los investigadores utilizaban este sistema para calcular la energía necesaria para activar sus mecanismos.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una inscripción aparece en la pared.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Inscripción:**  \r\n"
			        + "Solo quien conozca la suma de las tres fuerzas podrá abrir el camino.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "No debería ser complicado. Veamos qué energía contienen.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza Minijuego 3 - El Desafío de los Cristales Mágicos - Ruta del Mago]\r\n"
			        + "";
			msg.dialogo();

			hunterMago.Minijuego3Mago();

			if (DatosCompartidos.minijuegoGanado) {

			    // Minijuego ganado

			    DatosCompartidos.dialogoActual = "[Los tres cristales comienzan a brillar y una corriente mágica abre una puerta oculta.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "La energía se ha estabilizado. Este sistema debía formar parte de los experimentos originales.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Minijuego perdido

			    DatosCompartidos.dialogoActual = "[Los cristales pierden su brillo y el mecanismo se bloquea.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "El cálculo no ha sido correcto. Tendré que buscar otra manera de continuar.\r\n"
			            + "";
			    msg.dialogo();
			}

			DatosCompartidos.minijuegoGanado = false;


			// ######################################################################## ESCENA 7. LA BIBLIOTECA SUBTERRÁNEA ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 7. LA BIBLIOTECA SUBTERRÁNEA\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian desciende por una escalera de piedra hasta una biblioteca subterránea. Miles de libros y pergaminos flotan en el aire. Algunos se abren solos y muestran símbolos que cambian constantemente.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[En el centro de la sala aparece una figura humanoide sin rostro, formada por páginas, pergaminos y libros flotantes. Sus manos parecen plumas gigantes que escriben símbolos en el aire.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Odran:**  \r\n"
			        + "Los documentos deben permanecer aquí. Ningún investigador volverá a leerlos.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Odran, el Bibliotecario Real. Conservaste todos los documentos relacionados con el ritual.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Odran:**  \r\n"
			        + "Los estudié durante años. Advertí a los demás de los peligros. Intenté destruirlos cuando comprendí lo que habíamos hecho.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Pero terminaste fusionado con ellos.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Odran:**  \r\n"
			        + "¡El conocimiento no debe salir de esta biblioteca! ¡Nadie debe repetir nuestros errores!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "No puedo permitir que los documentos que explican el origen del Umbral desaparezcan.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Odran:**  \r\n"
			        + "¡ENTONCES SERÁS PARTE DE ELLOS!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Los libros comienzan a girar violentamente alrededor de Edrian.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: El Archivista Hueco – Odran, el Bibliotecario Real]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Odran lanza páginas afiladas, crea muros de libros, invoca escrituras mágicas y modifica temporalmente el escenario mediante símbolos. Edrian debe esquivar las páginas, evitar quedar encerrado entre los muros y aprovechar los momentos en los que Odran escribe nuevos símbolos para atacarlo.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.vidaGuardian = ArchivistaHueco.vida;
			DatosCompartidos.ataqueFisicoGuardian = ArchivistaHueco.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = ArchivistaHueco.poderMagico;
			DatosCompartidos.defensaGuardian = ArchivistaHueco.defensa;
			DatosCompartidos.velocidadGuardian = ArchivistaHueco.velocidad;
			DatosCompartidos.manaGuardian = ArchivistaHueco.mana;
			DatosCompartidos.estaminaGuardian = ArchivistaHueco.estamina;

			spar.combate();

			if (MotorCombate.combate()) {

			    // Combate ganado

			    DatosCompartidos.dialogoActual = "[Los libros caen lentamente al suelo. El cuerpo de Odran comienza a separarse de los documentos.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Odran:**  \r\n"
			            + "No... No destruyas los documentos...\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "No he venido a destruirlos. Quiero conocer la verdad.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Odran:**  \r\n"
			            + "Entonces... lee lo que nosotros nunca debimos escribir.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Un enorme libro cae frente a Edrian. Sus páginas contienen los documentos originales del experimento.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Odran:**  \r\n"
			            + "El ritual no pretendía simplemente conservar las almas. Buscábamos abrir una conexión permanente con el otro lado.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "¿Y quién autorizó semejante experimento?\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Odran:**  \r\n"
			            + "El regente... Vaelthar.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Odran desaparece. Edrian recupera el tercer fragmento del sello y los documentos originales del experimento.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "Ahora conozco el origen de la investigación. Solo queda encontrar al responsable de autorizarla.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Combate perdido. Final malo.

			    DatosCompartidos.dialogoActual = "[Edrian es derrotado por Odran. Los libros comienzan a cerrarse y las páginas lo envuelven por completo.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Se activa el final malo: El último experimento.]\r\n"
			            + "";
			    msg.dialogo();

			    System.err.println("Edrian es derrotado...");
			    return;
			}


			// ######################################################################## ESCENA 8. EL LABERINTO DE LAS ILUSIONES ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 8. EL LABERINTO DE LAS ILUSIONES\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian abandona la biblioteca y entra en un pasillo que parece extenderse infinitamente. Las paredes cambian de posición y aparecen varias puertas idénticas.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Un laberinto de ilusiones. La magia altera la percepción del espacio y crea caminos que no existen.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una voz aparece desde diferentes direcciones.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Voz desconocida:**  \r\n"
			        + "Tres cruces... Tres decisiones... Solo el camino verdadero conduce al final.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Las ilusiones siempre tienen un punto débil. Tendré que encontrarlo.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza Minijuego 4 - El Laberinto de las Ilusiones - Ruta del Mago]\r\n"
			        + "";
			msg.dialogo();

			hunterMago.Minijuego4Mago();

			if (DatosCompartidos.minijuegoGanado) {

			    // Minijuego ganado

			    DatosCompartidos.dialogoActual = "[Las paredes dejan de moverse y el pasillo se transforma en una escalera que conduce a una gran sala circular.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "La ilusión se ha desvanecido. El camino hacia la Sala del Astrolabio está abierto.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Minijuego perdido

			    DatosCompartidos.dialogoActual = "[Las paredes comienzan a cerrarse y las puertas desaparecen. Edrian utiliza un hechizo para romper una de las paredes y consigue salir a un pasadizo secundario.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "Una ilusión bastante elaborada. Pero ninguna magia es perfecta.\r\n"
			            + "";
			    msg.dialogo();
			}

			DatosCompartidos.minijuegoGanado = false;


			// ######################################################################## ESCENA 9. EL DUELO DE HECHIZOS ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 9. EL DUELO DE HECHIZOS\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Antes de llegar a la Sala del Astrolabio, Edrian encuentra una cámara circular con tres símbolos elementales grabados en el suelo: fuego, agua y tierra.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una figura espectral aparece en el centro de la cámara.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
			        + "Para acceder al último recinto, deberás demostrar que conoces las fuerzas que gobiernan la magia.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Fuego, agua y tierra. Un sistema elemental bastante básico.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
			        + "Entonces no tendrás problemas para vencerme.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza Minijuego 5 - El Duelo de Hechizos - Ruta del Mago]\r\n"
			        + "";
			msg.dialogo();

			hunterMago.Minijuego5Mago();

			if (DatosCompartidos.minijuegoGanado) {

			    // Minijuego ganado

			    DatosCompartidos.dialogoActual = "[El espíritu pierde su forma y los tres símbolos elementales comienzan a brillar.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Espíritu:**  \r\n"
			            + "Has demostrado que comprendes las fuerzas elementales. Puedes continuar.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "La magia no consiste únicamente en acumular poder. También hay que comprender cómo interactúan sus fuerzas.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Minijuego perdido

			    DatosCompartidos.dialogoActual = "[El espíritu recupera su forma y los símbolos se apagan.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "No he conseguido superar el duelo. Pero no necesito demostrar mi dominio elemental para continuar investigando.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Una puerta lateral se abre lentamente.]\r\n"
			            + "";
			    msg.dialogo();
			}

			DatosCompartidos.minijuegoGanado = false;


			// ######################################################################## ESCENA 10. CUARTO GUARDIÁN: EL REY DE LA ÓRBITA ########################################################################

			DatosCompartidos.dialogoActual = "### ESCENA 10. CUARTO GUARDIÁN: EL REY DE LA ÓRBITA\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian entra en la Sala del Astrolabio. En el centro se encuentra un enorme mecanismo rodeado de anillos mágicos. En lo alto aparece una figura real deformada, cubierta por una armadura dorada. Una esfera de energía incrustada en su pecho contiene cientos de pequeñas luces.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Vaelthar:**  \r\n"
			        + "¿Quién se atreve a entrar en mi sala?\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Vaelthar, el Regente de Valdoria. El hombre que autorizó el ritual.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Vaelthar:**  \r\n"
			        + "¡El ritual debía salvar a mi pueblo! ¡Debía vencer a la muerte y conservar todo aquello que amábamos!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Pero fracasó. Las almas quedaron atrapadas y Valdoria fue destruida.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Vaelthar:**  \r\n"
			        + "¡Todavía puedo corregirlo! ¡Solo necesito mantener el control del Umbral!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "No puedes corregir un error repitiéndolo una y otra vez.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Vaelthar:**  \r\n"
			        + "¡No permitiré que destruyas mi última oportunidad!\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Los anillos que rodean al rey comienzan a girar a gran velocidad. La gravedad de la sala se altera y varios objetos se elevan del suelo.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Comienza combate con el guardián: El Rey de la Órbita – Vaelthar, el Regente de Valdoria]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Vaelthar alterna ataques mágicos y físicos, utiliza campos gravitatorios, crea zonas de energía y cambia la posición del escenario. Edrian debe aprovechar sus ataques a distancia, utilizar el escudo rúnico para protegerse y lanzar sus hechizos más poderosos cuando el rey quede expuesto.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Durante la última fase, los anillos que rodean a Vaelthar se rompen y liberan una gran cantidad de almas atrapadas. La esfera de su pecho comienza a brillar intensamente.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.vidaGuardian = ReyOrbita.vida;
			DatosCompartidos.ataqueFisicoGuardian = ReyOrbita.ataqueFisico;
			DatosCompartidos.poderMagicoGuardian = ReyOrbita.poderMagico;
			DatosCompartidos.defensaGuardian = ReyOrbita.defensa;
			DatosCompartidos.velocidadGuardian = ReyOrbita.velocidad;
			DatosCompartidos.manaGuardian = ReyOrbita.mana;
			DatosCompartidos.estaminaGuardian = ReyOrbita.estamina;

			spar.combate();

			if (MotorCombate.combate()) {

			    // Combate ganado

			    DatosCompartidos.dialogoActual = "[Vaelthar cae lentamente. Los anillos mágicos se desprenden de su cuerpo y la esfera de su pecho comienza a agrietarse.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Vaelthar:**  \r\n"
			            + "No... No puede terminar así...\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "Tu pueblo no necesitaba vivir para siempre. Necesitaba que alguien aceptara que la muerte también forma parte de la vida.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Vaelthar:**  \r\n"
			            + "Solo quería salvarlos...\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "Y por eso autorizaste algo que nunca llegaste a comprender.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[La esfera se rompe y cientos de pequeñas luces comienzan a elevarse por la sala.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Vaelthar:**  \r\n"
			            + "Entonces... que alguien descubra qué había realmente al otro lado.\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Vaelthar desaparece. Edrian recupera el cuarto y último fragmento del sello.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Los cuatro fragmentos comienzan a flotar alrededor de Edrian. Una puerta situada detrás del astrolabio se abre lentamente.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "El origen del ritual... Los documentos... Las almas...\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			            + "Por fin estoy cerca de conocer la verdad.\r\n"
			            + "";
			    msg.dialogo();

			} else {

			    // Combate perdido. Final malo.

			    DatosCompartidos.dialogoActual = "[Edrian es derrotado por Vaelthar. Los anillos mágicos se detienen y la esfera del pecho del rey vuelve a iluminar la sala.]\r\n"
			            + "";
			    msg.dialogo();

			    DatosCompartidos.dialogoActual = "[Se activa el final malo: El último experimento.]\r\n"
			            + "";
			    msg.dialogo();

			    System.err.println("Edrian es derrotado...");
			    return;
			}


			// ######################################################################## FINAL BUENO. EL CONOCIMIENTO PROHIBIDO ########################################################################

			DatosCompartidos.dialogoActual = "### FINAL BUENO – EL CONOCIMIENTO PROHIBIDO\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian entra en la cámara del Umbral. Una enorme estructura circular ilumina la estancia. Miles de pequeñas luces flotan en el aire. Cada una representa el alma de uno de los antiguos habitantes de Valdoria.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[En el centro se encuentra el Corazón del Umbral. Los símbolos mágicos de su libro comienzan a escribirse solos. Una energía desconocida recorre sus manos.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "El Corazón del Umbral...\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian se acerca lentamente a la reliquia. Las almas comienzan a girar a su alrededor. Algunas se alejan, otras parecen observarlo y unas pocas se acercan como si reconocieran su presencia.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Durante años he buscado una respuesta. La Academia me dijo que este conocimiento debía permanecer oculto. Los investigadores de Valdoria intentaron comprenderlo y terminaron destruyendo su propio hogar.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[El libro de Edrian comienza a pasar sus páginas sin que nadie lo toque. Aparecen símbolos que no había visto nunca.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Ahora lo entiendo... El ritual no era el final de la investigación. Era solamente el principio.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una voz parece surgir desde el interior del Corazón del Umbral.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Voz desconocida:**  \r\n"
			        + "Has llegado hasta aquí buscando conocimiento. ¿Qué harás ahora que lo tienes delante?\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian observa las miles de almas que flotan a su alrededor. Después extiende lentamente una mano hacia la reliquia.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Toda mi vida he querido descubrir qué hay más allá de los límites de la magia.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una enorme corriente de energía envuelve la cámara. Los símbolos de su libro comienzan a brillar y la luz del Corazón del Umbral aumenta.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Y ahora... por fin puedo conocerlo.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian se acerca todavía más a la reliquia. La cámara comienza a alejarse lentamente, dejando su figura cada vez más pequeña frente al Corazón del Umbral.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[La luz aumenta hasta cubrir toda la pantalla.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[La escena termina antes de revelar qué hace Edrian con la reliquia.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**FIN – EL CONOCIMIENTO PROHIBIDO**";
			msg.dialogo();


			// ######################################################################## FINAL MALO. EL ÚLTIMO EXPERIMENTO ########################################################################

			// Este final se muestra si Edrian es derrotado en cualquiera de los cuatro combates.
			// En cada derrota se interrumpe la ruta mediante break.

			DatosCompartidos.dialogoActual = "### FINAL MALO – EL ÚLTIMO EXPERIMENTO\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian cae al suelo. Su libro mágico se desliza por la piedra y varias páginas salen despedidas. Los hechizos dejan de responder y una energía oscura comienza a rodear su cuerpo.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "No... No puede terminar así...\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Edrian intenta alcanzar su libro, pero una fuerza invisible lo arrastra hacia la oscuridad.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "Estaba tan cerca... Después de tantos años...\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Las páginas del libro comienzan a arder con una llama azul. Los símbolos mágicos desaparecen uno tras otro.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Voz desconocida:**  \r\n"
			        + "Otro investigador... Otro que buscó aquello que nunca debió encontrar.\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**Edrian:**  \r\n"
			        + "El conocimiento... No puede desaparecer...\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[Una explosión de energía ilumina brevemente la sala. Cuando la luz se desvanece, Edrian ha desaparecido.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[La última escena muestra su libro abierto en el suelo. Una página comienza a escribirse sola con símbolos desconocidos.]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[En la última línea aparece una frase:]\r\n"
			        + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**«El experimento todavía no ha terminado».**";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "[La pantalla se funde a negro.]\r\n" + "";
			msg.dialogo();

			DatosCompartidos.dialogoActual = "**FIN – EL ÚLTIMO EXPERIMENTO**";
			msg.dialogo();
			
			
			
			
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
				return;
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
				return;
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
				return;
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
				return;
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
