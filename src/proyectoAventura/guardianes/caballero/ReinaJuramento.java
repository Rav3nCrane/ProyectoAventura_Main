package proyectoAventura.guardianes.caballero;

public class ReinaJuramento {
	  
	
	
	// ESTADISTICAS
    public static int vida = 310;
    public static int ataqueFisico = 24;
    public static int poderMagico = 18;
    public static int defensa = 16;
    public static int velocidad = 10;
    public static int mana = 20;
    public static int estamina = 22;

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

        System.out.println("=== LA REINA DEL JURAMENTO ROTO===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

