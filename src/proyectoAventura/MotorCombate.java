package proyectoAventura;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class MotorCombate {
	void combate() {
		Scanner sc = new Scanner(System.in);
		Random rd = new Random();
		boolean combateEnCurso = false;

		// Jugador
		int vidaHunter = DatosCompartidos.vidaHunter;
		int ataqueFisicoHunter = DatosCompartidos.ataqueFisicoHunter;
		int poderMagicoHunter = DatosCompartidos.poderMagicoHunter;
		int defensaHunter = DatosCompartidos.defensaHunter;
		int velocidadHunter = DatosCompartidos.velocidadHunter;
		int manaHunter = DatosCompartidos.manaHunter;
		int estaminaHunter = DatosCompartidos.estaminaHunter;
		final int maxManaHunter = DatosCompartidos.manaHunter;
		final int maxEstaminaHunter = DatosCompartidos.estaminaHunter;
		final int maxVidaHunter = DatosCompartidos.vidaHunter;

		// Enemigo
		int vidaGuardian = DatosCompartidos.vidaGuardian;
		int ataqueFisicoGuardian = DatosCompartidos.ataqueFisicoGuardian;
		int poderMagicoGuardian = DatosCompartidos.poderMagicoGuardian;
		int defensaGuardian = DatosCompartidos.defensaGuardian;
		int velocidadGuardian = DatosCompartidos.velocidadGuardian;
		int manaGuardian = DatosCompartidos.manaGuardian;
		int estaminaGuardian = DatosCompartidos.estaminaGuardian;
		final int maxManaGuardian = DatosCompartidos.manaGuardian;
		final int maxEstaminaGuardian = DatosCompartidos.estaminaGuardian;
		final int maxVidaGuardian = DatosCompartidos.vidaGuardian;

		// Combate por turnos:
		combateEnCurso = true;

		while (combateEnCurso) {

			System.out.println("\n=== GUARDIÁN === VIDA: " + vidaGuardian + " DEFENSA: " + defensaGuardian + " MANA: "
					+ manaGuardian + " ESTAMINA: " + estaminaGuardian + " ===");
			System.out.println("=== CAZADOR === VIDA: " + vidaHunter + " DEFENSA: " + defensaHunter + " MANA: "
					+ manaHunter + " ESTAMINA: " + estaminaHunter + " ===\n");

			// ¿Qué hace el jugador?
			System.out.println("¿Qué quieres hacer?");
			System.out.println("Ataque normal (1) - 1 estamina");
			System.out.println("Ataque cargado (2) - 3 estamina");
			System.out.println("Conjuro normal (3) - 2 maná");
			System.out.println("Conjuro cargado (4) - 4 maná");
			System.out.println("Descansar (5)");

			int opcion;
			try {
				opcion = sc.nextInt();
			} catch (InputMismatchException e) {
				sc.next(); // descarta la entrada inválida
				System.err.println("\nIntroduce un número del 1 al 5.");
				continue;
			}

			// ¿Es válida la jugada? Se calcula también el daño que hará
			int danioHunter;
			if (opcion == 1 && estaminaHunter >= 1) {
				estaminaHunter -= 1;
				danioHunter = Math.max(0, ataqueFisicoHunter - defensaGuardian);
			} else if (opcion == 2 && estaminaHunter >= 3) {
				estaminaHunter -= 3;
				danioHunter = Math.max(0, ataqueFisicoHunter * 2 - defensaGuardian);
			} else if (opcion == 3 && manaHunter >= 2) {
				manaHunter -= 2;
				danioHunter = Math.max(0, poderMagicoHunter - defensaGuardian);
			} else if (opcion == 4 && manaHunter >= 4) {
				manaHunter -= 4;
				danioHunter = Math.max(0, poderMagicoHunter * 2 - defensaGuardian);
			} else if (opcion == 5) {
				danioHunter = 0;
				vidaHunter = Math.min(maxVidaHunter, vidaHunter + 20);
				estaminaHunter = Math.min(maxEstaminaHunter, estaminaHunter + 2);
				manaHunter = Math.min(maxManaHunter, manaHunter + 1);
				System.out.println("\nDescansas y recuperas energía.");
			}
			// Cheat para ganar instantáneamente
			else if (opcion == 2121) {
				DatosCompartidos.combateGanado = true;
				break;
			} else {
				System.err.println("\nOpción no válida o no dispones de energía suficiente para hacer eso...");
				continue;
			}

			// ¿Qué hace el enemigo? Elige al azar entre las jugadas válidas
			List<Integer> validas = new ArrayList<>();
			if (estaminaGuardian >= 1)
				validas.add(1);
			if (estaminaGuardian >= 3)
				validas.add(2);
			if (manaGuardian >= 2)
				validas.add(3);
			if (manaGuardian >= 4)
				validas.add(4);

			int danioGuardian;
			if (!validas.isEmpty()) {
				int atkGuardian = validas.get(rd.nextInt(validas.size()));
				if (atkGuardian == 1) {
					estaminaGuardian -= 1;
					danioGuardian = Math.max(0, ataqueFisicoGuardian - defensaHunter);
				} else if (atkGuardian == 2) {
					estaminaGuardian -= 3;
					danioGuardian = Math.max(0, ataqueFisicoGuardian * 2 - defensaHunter);
				} else if (atkGuardian == 3) {
					manaGuardian -= 2;
					danioGuardian = Math.max(0, poderMagicoGuardian - defensaHunter);
				} else {
					manaGuardian -= 4;
					danioGuardian = Math.max(0, poderMagicoGuardian * 2 - defensaHunter);
				}
			} else {
				danioGuardian = 0; // descansa
				estaminaGuardian = Math.min(maxEstaminaGuardian, estaminaGuardian + 2);
				manaGuardian = Math.min(maxManaGuardian, manaGuardian + 1);
				System.out.println("El guardián descansa.");
			}

			// ¿Quién actúa primero? ¿Quién tiene más velocidad?
			int ventaja;
			if (velocidadHunter > velocidadGuardian) {
				ventaja = 1;
			} else if (velocidadHunter < velocidadGuardian) {
				ventaja = 2;
			} else {
				ventaja = rd.nextInt(1, 3);
			}

			// El más rápido de los dos actúa primero
			if (ventaja == 1) {
				System.out.println("\nActúas primero.");
				vidaGuardian = Math.max(0, vidaGuardian - danioHunter);
				System.out.println("Infliges " + danioHunter + " de daño al guardián.");
			} else {
				System.out.println("\nEl guardián actúa primero.");
				vidaHunter = Math.max(0, vidaHunter - danioGuardian);
				System.out.println("El guardián te inflige " + danioGuardian + " de daño.");
			}

			// Comprueba si alguno ha caído
			if (vidaHunter <= 0 || vidaGuardian <= 0) {
				combateEnCurso = false;
			}

			// El más lento de los dos realiza su acción (si el combate sigue)
			if (combateEnCurso) {
				if (ventaja == 1) {
					System.out.println("Ahora es turno del guardián.");
					vidaHunter = Math.max(0, vidaHunter - danioGuardian);
					System.out.println("El guardián te inflige " + danioGuardian + " de daño.");
				} else {
					System.out.println("Ahora te toca.");
					vidaGuardian = Math.max(0, vidaGuardian - danioHunter);
					System.out.println("Infliges " + danioHunter + " de daño al guardián.");
				}

				// Comprueba nuevamente
				if (vidaHunter <= 0 || vidaGuardian <= 0) {
					combateEnCurso = false;
				}
			}

			// Recuperación pasiva al final de cada turno
			vidaHunter = Math.min(maxVidaHunter, vidaHunter + 1);
			estaminaHunter = Math.min(maxEstaminaHunter, estaminaHunter + 1);
			manaHunter = Math.min(maxManaHunter, manaHunter + 1);
			vidaGuardian = Math.min(maxVidaGuardian, vidaGuardian + 1);
			estaminaGuardian = Math.min(maxEstaminaGuardian, estaminaGuardian + 1);
			manaGuardian = Math.min(maxManaGuardian, manaGuardian + 1);
		}

		// Determina quién ha ganado viendo a quién se le acabó la vida primero
		if (vidaHunter <= 0) {
			DatosCompartidos.combateGanado = false;
			System.err.println("\nHas caído en combate...");
		} else {
			DatosCompartidos.combateGanado = true;
			System.out.println("\nFelicidades, has vencido.");
		}
	}
}
