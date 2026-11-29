package proyectoAventura.guardianes.caballero;

public class ReinaJuramento {
	  
	
	
	// ESTADISTICAS
    int vida = 70;
    int ataqueFisico = 10;
    int poderMagico = 12;
    int defensa = 4;
    int velocidad = 8;
    int mana = 5;
    int estamina = 8;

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

    void StatsReinaJuramento() {

        System.out.println("=== REINA JURAMENTO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

