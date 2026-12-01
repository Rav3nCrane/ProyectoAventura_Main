package proyectoAventura;

import java.util.Random;
import java.util.Scanner;

public class MotorDialogo {
	public void dialogo() {
		Scanner sc = new Scanner(System.in);
		Random rd = new Random();
		String txt = DatosCompartidos.dialogoActual;
		int saltoLinea = 0;
		System.out.println("\n\n");
		for (int i = 0; i < txt.length(); i++) {
			try {
				saltoLinea++;
				if (saltoLinea >= 174) {
					if (txt.charAt(i) == ' ') {
						i++;
						System.out.println("");
						saltoLinea = 0;
					}
				}
				System.out.print(txt.charAt(i));
				Thread.sleep(rd.nextInt(20));
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		String siguienteDialogo = sc.nextLine();
	}
}
