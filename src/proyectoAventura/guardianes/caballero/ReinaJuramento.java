package proyectoAventura.guardianes.caballero;

public class ReinaJuramento {
	  
	
	
	// ESTADISTICAS
    public static int vida = 70;
    public static int ataqueFisico = 10;
    public static int poderMagico = 12;
    public static int defensa = 4;
    public static int velocidad = 8;
    public static int mana = 5;
    public static int estamina = 8;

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
	
	
	
	
		

