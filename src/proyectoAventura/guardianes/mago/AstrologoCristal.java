package proyectoAventura.guardianes.mago;

public class AstrologoCristal {
	  
	
	
	// ESTADISTICAS
    public static int vida = 150;
    public static int ataqueFisico = 8;
    public static int poderMagico = 16;
    public static int defensa = 8;
    public static int velocidad = 7;
    public static int mana = 20;
    public static int estamina = 10;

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

    void StatsAstrologoCristal() {

        System.out.println("=== EL ASTRÓLOGO DE CRISTAL ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

