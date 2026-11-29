package proyectoAventura;

public class hunterCaballero {
	  
	
	
	// ESTADISTICAS
    int vida = 50;
    int ataqueFisico = 18;
    int poderMagico = 12;
    int defensa = 7;
    int velocidad = 4;
    int mana = 5;
    int estamina = 10;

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
}
	
	
	
	
		

