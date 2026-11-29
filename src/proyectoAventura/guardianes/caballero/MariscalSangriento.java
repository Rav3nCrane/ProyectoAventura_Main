package proyectoAventura.guardianes.caballero;

public class MariscalSangriento {
	  
	
	
	// ESTADISTICAS
    public static int vida = 210;
    public static int ataqueFisico = 21;
    public static int poderMagico = 10;
    public static int defensa = 13;
    public static int velocidad = 9;
    public static int mana = 12;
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

    void StatsMariscalSangriento() {

        System.out.println("=== EL MARISCAL SANGRIENTO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

