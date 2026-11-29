package proyectoAventura.guardianes.mago;

public class CampaneraCiega {
	  
	
	
	// ESTADISTICAS
    public static int vida = 185;
    public static int ataqueFisico = 13;
    public static int poderMagico = 18;
    public static int defensa = 10;
    public static int velocidad = 8;
    public static int mana = 22;
    public static int estamina = 14;

    // RUTA Y FINAL
    String ruta = "Ruta Arcana";
	String finalJuego = "El conocimiento prohibido";

    // GUARDIANES
    String[] guardianes = {
        "El Astrólogo de Cristal",
        "La Campanera Ciega",
        "El Archivista Hueco",
        "El Rey de la Órbita"
    };

    void StatsCampaneraCiega() {

        System.out.println("=== LA CAMPANERA CIEGA ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

