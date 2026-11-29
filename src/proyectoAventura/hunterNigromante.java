package proyectoAventura;

import java.util.Random;
import java.util.Scanner;

public class hunterNigromante {

	 // ESTADISTICAS
    int vida = 6;
    int ataqueFisico = 4;
    int poderMagico = 8;
    int defensa = 5;
    int velocidad = 5;
    int mana = 9;

    // RUTA Y FINAL
    String ruta = "Ruta de los Muertos";
    String finalJuego = "El ultimo descanso";

    // GUARDIANES
   

    void StatsNigromante() {

        System.out.println("=== NIGROMANTE ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        
        
//------------------------------MINIJUEGOS-------------------------------------------------------------------
        Scanner sc = new Scanner(System.in);

        // ARRAY CON LAS RUNAS DISPONIBLES

        String[] runas = {
            "ᚠ", "ᚢ", "ᚦ", "ᚨ", "ᚱ", "ᚲ",
            "ᚷ", "ᚹ", "ᚺ", "ᚾ", "ᛁ", "ᛃ"
        };

        // ARRAY QUE GUARDA LAS TRES RUNAS ALEATORIAS

        int[] secuencia = new int[3];

        // GENERAR LAS TRES RUNAS ALEATORIAS

        for (int i = 0; i < secuencia.length; i++) {

            secuencia[i] = (int)(Math.random() * runas.length);

        }

        // PRESENTACION DEL MINIJUEGO

        System.out.println("\n================================");
        System.out.println("     RITUAL DE LAS TRES ALMAS");
        System.out.println("================================");

        System.out.println("\nEl altar muestra tres runas.");
        System.out.println("Memoriza su orden:");

        // MOSTRAR LA SECUENCIA

        for (int i = 0; i < secuencia.length; i++) {

            System.out.print(runas[secuencia[i]] + " ");

        }

        System.out.println("\n\nPulsa ENTER cuando hayas memorizado las runas.");
        sc.nextLine();

        // OCULTAR VISUALMENTE LA SECUENCIA

        for (int i = 0; i < 20; i++) {

            System.out.println();

        }

        System.out.println("Las runas han desaparecido.");
        System.out.println("Reproduce la secuencia utilizando los numeros:\n");

        // MOSTRAR LAS RUNAS DISPONIBLES

        for (int i = 0; i < runas.length; i++) {

            System.out.println((i + 1) + ". " + runas[i]);

        }

        // VARIABLES DE CONTROL

        int intentos = 3;
        boolean acertado = false;

        // REPETIR EL RITUAL MIENTRAS QUEDEN INTENTOS

        while (intentos > 0 && !acertado) {

            boolean correcto = true;

            System.out.println("\nIntentos disponibles: " + intentos);

            // EL JUGADOR INTRODUCE LAS TRES RUNAS

            for (int i = 0; i < secuencia.length; i++) {

                int respuesta = 0;

                // COMPROBAR QUE EL DATO INTRODUCIDO ES VALIDO

                do {

                    System.out.print("Introduce la runa " + (i + 1) + ": ");

                    while (!sc.hasNextInt()) {

                        System.out.println("Debes introducir un numero.");
                        sc.next();

                    }

                    respuesta = sc.nextInt();

                } while (respuesta < 1 || respuesta > runas.length);

                // COMPROBAR SI LA RUNA ES CORRECTA

                if (respuesta - 1 != secuencia[i]) {

                    correcto = false;

                }

            }

            // COMPROBAR EL RESULTADO DEL INTENTO

            if (correcto) {

                acertado = true;

                System.out.println("\n¡EL RITUAL SE HA COMPLETADO!");
                System.out.println("Has recuperado una energia espiritual.");

            } else {

                intentos--;

                System.out.println("\nLa secuencia es incorrecta.");

                if (intentos > 0) {

                    System.out.println("Puedes volver a intentarlo.");

                }

            }

        }

        // RESULTADO FINAL

        if (!acertado) {

            System.out.println("\nEL RITUAL HA FRACASADO.");
            System.out.println("No has conseguido recuperar la energia espiritual.");

        }
//############################################	MINIJUEGO 2 ##################################################################################
//#####################################################################################################################################
        
        

        System.out.println("=== JUICIO DE LOS ESPÍRITUS ===");
        System.out.println("Tres espíritus han aparecido ante ti.");
        System.out.println("Solo uno dice la verdad. Descubre cuál es.\n");

        System.out.println("ESPÍRITU 1: El espíritu 2 está mintiendo.");
        System.out.println("ESPÍRITU 2: El espíritu 3 está mintiendo.");
        System.out.println("ESPÍRITU 3: El espíritu 1 y el 2 están mintiendo.\n");

        System.out.println("¿A cuál de los tres espíritus debes creer?");
        System.out.println("1. Espíritu 1");
        System.out.println("2. Espíritu 2");
        System.out.println("3. Espíritu 3");

        int respuesta = 0;

        // Pedimos una opción entre 1 y 3.
        do {
            System.out.print("Elige un espíritu: ");
            respuesta = sc.nextInt();

        } while (respuesta < 1 || respuesta > 3);

        // Comprobamos la respuesta del jugador.
        if (respuesta == 2) {
            System.out.println("\n¡Correcto! Has descubierto al espíritu sincero.");
            System.out.println("Los demás espíritus desaparecen.");
        } else {
            System.out.println("\n¡Has fallado! Los espíritus te han engañado.");
            System.out.println("La verdad permanece oculta.");
        }
        
        
//######################################################### MINIJUEGO 3 ############################################################################
//#####################################################################################################################################
       
        int energia = 0;
        int energiaEspiritu = 2;
        int eleccion = 0;

        System.out.println("=== EQUILIBRIO DE LAS ALMAS ===");
        System.out.println("Debes conseguir exactamente 10 puntos de energía.");
        System.out.println("Si te pasas, perderás el desafío.\n");

        // El desafío continúa mientras no se llegue a 10.
        while (energia < 10) {

            System.out.println("Tu energía actual es: " + energia);
            System.out.println("¿Cuánta energía quieres añadir?");
            System.out.println("1. Añadir 1 punto");
            System.out.println("2. Añadir 2 puntos");
            System.out.println("3. Añadir 3 puntos");
            System.out.println("4. Añadir 4 puntos");

            // Pedimos una cantidad válida.
            do {
                System.out.print("Elige una opción: ");
                eleccion = sc.nextInt();

            } while (eleccion < 1 || eleccion > 4);

            // Añadimos la energía elegida.
            energia = energia + eleccion;

            // Comprobamos si el jugador se ha pasado.
            if (energia > 10) {
                System.out.println("\n¡Te has pasado de energía!");
                break;
            }

            // El espíritu añade siempre 2 puntos.
            energia = energia + energiaEspiritu;

            System.out.println("El espíritu ha añadido 2 puntos.");
            System.out.println("Energía total: " + energia + "\n");

            if (energia > 10) {
                System.out.println("¡La energía se ha descontrolado!");
                break;
            }
        }

        // Resultado final.
        if (energia == 10) {
            System.out.println("¡Lo has conseguido!");
            System.out.println("Has equilibrado las almas correctamente.");
        } else {
            System.out.println("Has fracasado en el ritual.");
            System.out.println("El equilibrio de las almas se ha roto.");
        }    
        
  //######################################################### MINIJUEGO 4 ############################################################################
  //#####################################################################################################################################
        
        // Posiciones de los tres espectros.
        int espectro1 = 2;
        int espectro2 = 5;
        int espectro3 = 8;

        int posicion;
        int intentos1 = 5;
        int encontrados = 0;

        System.out.println("=== CAZA DE ESPECTROS ===");
        System.out.println("Hay 3 espectros escondidos en una cuadrícula.");
        System.out.println("Encuéntralos antes de quedarte sin intentos.\n");

        System.out.println(" 1 | 2 | 3 ");
        System.out.println("---+---+---");
        System.out.println(" 4 | 5 | 6 ");
        System.out.println("---+---+---");
        System.out.println(" 7 | 8 | 9 \n");

        // El jugador busca mientras tenga intentos.
        while (intentos1 > 0 && encontrados < 3) {

            System.out.println("Intentos restantes: " + intentos1);
            System.out.println("Espectros encontrados: " + encontrados + "/3");

            do {
                System.out.print("Elige una posición (1-9): ");
                posicion = sc.nextInt();

            } while (posicion < 1 || posicion > 9);

            // Comprobamos si ha encontrado un espectro.
            if (posicion == espectro1) {
                System.out.println("¡Has encontrado un espectro!");
                espectro1 = 0;
                encontrados++;

            } else if (posicion == espectro2) {
                System.out.println("¡Has encontrado un espectro!");
                espectro2 = 0;
                encontrados++;

            } else if (posicion == espectro3) {
                System.out.println("¡Has encontrado un espectro!");
                espectro3 = 0;
                encontrados++;

            } else {
                System.out.println("Aquí no hay ningún espectro.");
            }

            // Cada búsqueda consume un intento.
            intentos1--;

            System.out.println();
        }

        // Resultado final.
        if (encontrados == 3) {
            System.out.println("¡Victoria! Has capturado los tres espectros.");
        } else {
            System.out.println("Has perdido. Los espectros han escapado.");
        }
        
//######################################################### MINIJUEGO 5 ############################################################################
//#####################################################################################################################################
        
        int vida = 10;
        int mana = 10;
        int pociones = 2;
        int eleccion1 = 0;

        System.out.println("=== PACTO PROHIBIDO ===");
        System.out.println("Un espíritu te ofrece tres pactos.");
        System.out.println("Elige sabiamente, cada pacto tiene un precio.\n");

        System.out.println("Tus recursos actuales:");
        System.out.println("Vida: " + vida);
        System.out.println("Maná: " + mana);
        System.out.println("Pociones: " + pociones + "\n");

        System.out.println("1. Sacrificar 3 puntos de vida para ganar 5 de maná.");
        System.out.println("2. Gastar 5 puntos de maná para recuperar 4 de vida.");
        System.out.println("3. Entregar 1 poción a cambio de 3 puntos de vida.\n");

        // Pedimos una opción válida.
        do {
            System.out.print("Elige tu pacto: ");
            eleccion1 = sc.nextInt();

        } while (eleccion1 < 1 || eleccion1 > 3);

        // Aplicamos el pacto elegido.
        if (eleccion1 == 1) {

            if (vida > 3) {
                vida = vida - 3;
                mana = mana + 5;
                System.out.println("\nHas sacrificado vida para obtener maná.");
            } else {
                System.out.println("\nNo tienes suficiente vida para realizar el pacto.");
            }

        } else if (eleccion1 == 2) {

            if (mana >= 5) {
                mana = mana - 5;
                vida = vida + 4;
                System.out.println("\nHas sacrificado maná para recuperar vida.");
            } else {
                System.out.println("\nNo tienes suficiente maná para realizar el pacto.");
            }

        } else {

            if (pociones >= 1) {
                pociones = pociones - 1;
                vida = vida + 3;
                System.out.println("\nHas entregado una poción para recuperar vida.");
            } else {
                System.out.println("\nNo tienes pociones para realizar el pacto.");
            }
        }

        // Mostramos los recursos después del pacto.
        System.out.println("\n=== RESULTADO DEL PACTO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Maná: " + mana);
        System.out.println("Pociones: " + pociones);

        System.out.println("\nEl espíritu desaparece y el pacto queda sellado.");
        
        
        
        
        
        
        
        
        
        
        
    }
}
