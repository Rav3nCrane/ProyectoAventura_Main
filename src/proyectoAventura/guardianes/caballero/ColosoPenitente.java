package proyectoAventura.guardianes.caballero;

public class ColosoPenitente {
	  
	
	
	// ESTADISTICAS
    public static int vida = 260;
    public static int ataqueFisico = 25;
    public static int poderMagico = 8;
    public static int defensa = 17;
    public static int velocidad = 4;
    public static int mana = 10;
    public static int estamina = 24;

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

    void StatsColosoPenitente() {

        System.out.println("=== EL COLOSO PENITENTE ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

