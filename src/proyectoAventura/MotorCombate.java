package proyectoAventura;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class MotorCombate {
	public boolean combate() {
		Scanner sc = new Scanner(System.in);
		Random rd = new Random();
		boolean combate = false;

		// Jugador
		int vidaHunter = 50;
		int ataqueFisicoHunter = 18;
		int poderMagicoHunter = 12;
		int defensaHunter = 7;
		int velocidadHunter = 4;
		int manaHunter = 5;
		int estaminaHunter = 10;
		final int maxManaHunter = manaHunter;
		final int maxEstaminaHunter = estaminaHunter;

		// Enemigo
		int vidaGuardian = 70;
		int ataqueFisicoGuardian = 10;
		int poderMagicoGuardian = 12;
		int defensaGuardian = 4;
		int velocidadGuardian = 8;
		int manaGuardian = 5;
		int estaminaGuardian = 8;
		final int maxManaGuardian = manaGuardian;
		final int maxEstaminaGuardian = estaminaGuardian;

		// Combate por turnos:
		combate = true;

		while (combate) {

			System.out.println("\n=== GUARDIÁN === VIDA: " + vidaGuardian + " DEFENSA: " + defensaGuardian + " MANA: "
					+ manaGuardian + " ESTAMINA: " + estaminaGuardian + " ===");
			System.out.println("=== JUGADOR === VIDA: " + vidaHunter + " DEFENSA: " + defensaHunter + " MANA: "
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
			int danoHunter;
			if (opcion == 1 && estaminaHunter >= 1) {
				estaminaHunter -= 1;
				danoHunter = Math.max(0, ataqueFisicoHunter - defensaGuardian);
			} else if (opcion == 2 && estaminaHunter >= 3) {
				estaminaHunter -= 3;
				danoHunter = Math.max(0, ataqueFisicoHunter * 2 - defensaGuardian);
			} else if (opcion == 3 && manaHunter >= 2) {
				manaHunter -= 2;
				danoHunter = Math.max(0, poderMagicoHunter - defensaGuardian);
			} else if (opcion == 4 && manaHunter >= 4) {
				manaHunter -= 4;
				danoHunter = Math.max(0, poderMagicoHunter * 2 - defensaGuardian);
			} else if (opcion == 5) {
				danoHunter = 0;
				estaminaHunter = Math.min(maxEstaminaHunter, estaminaHunter + 2);
				manaHunter = Math.min(maxManaHunter, manaHunter + 1);
				System.out.println("\nDescansas y recuperas energía.");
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

			int danoGuardian;
			if (!validas.isEmpty()) {
				int atkGuardian = validas.get(rd.nextInt(validas.size()));
				if (atkGuardian == 1) {
					estaminaGuardian -= 1;
					danoGuardian = Math.max(0, ataqueFisicoGuardian - defensaHunter);
				} else if (atkGuardian == 2) {
					estaminaGuardian -= 3;
					danoGuardian = Math.max(0, ataqueFisicoGuardian * 2 - defensaHunter);
				} else if (atkGuardian == 3) {
					manaGuardian -= 2;
					danoGuardian = Math.max(0, poderMagicoGuardian - defensaHunter);
				} else {
					manaGuardian -= 4;
					danoGuardian = Math.max(0, poderMagicoGuardian * 2 - defensaHunter);
				}
			} else {
				danoGuardian = 0; // descansa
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
				vidaGuardian = Math.max(0, vidaGuardian - danoHunter);
				System.out.println("Infliges " + danoHunter + " de daño al guardián.");
			} else {
				System.out.println("\nEl guardián actúa primero.");
				vidaHunter = Math.max(0, vidaHunter - danoGuardian);
				System.out.println("El guardián te inflige " + danoGuardian + " de daño.");
			}

			// Comprueba si alguno ha caído
			if (vidaHunter <= 0 || vidaGuardian <= 0) {
				combate = false;
			}

			// El más lento de los dos realiza su acción (si el combate sigue)
			if (combate) {
				if (ventaja == 1) {
					System.out.println("Ahora es turno del guardián.");
					vidaHunter = Math.max(0, vidaHunter - danoGuardian);
					System.out.println("El guardián te inflige " + danoGuardian + " de daño.");
				} else {
					System.out.println("Ahora te toca.");
					vidaGuardian = Math.max(0, vidaGuardian - danoHunter);
					System.out.println("Infliges " + danoHunter + " de daño al guardián.");
				}

				// Comprueba nuevamente
				if (vidaHunter <= 0 || vidaGuardian <= 0) {
					combate = false;
				}
			}

			// Recuperación pasiva al final de cada turno
			estaminaHunter = Math.min(maxEstaminaHunter, estaminaHunter + 1);
			manaHunter = Math.min(maxManaHunter, manaHunter + 1);
			estaminaGuardian = Math.min(maxEstaminaGuardian, estaminaGuardian + 1);
			manaGuardian = Math.min(maxManaGuardian, manaGuardian + 1);
		}

		// Determina quién ha ganado viendo a quién se le acabó la vida primero
		boolean combateGanado;
		if (vidaHunter <= 0) {
			combateGanado = false;
			System.err.println("\nHas caído en combate...");
		} else {
			combateGanado = true;
			System.out.println("\nFelicidades, has vencido.");
		}
		return combateGanado;
	}
}
