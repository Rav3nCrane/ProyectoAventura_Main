package proyectoAventura.guardianes.mago;

public class ArchivistaHueco {
	  
	
	
	// ESTADISTICAS
    public static int vida = 225;
    public static int ataqueFisico = 10;
    public static int poderMagico = 23;
    public static int defensa = 12;
    public static int velocidad = 9;
    public static int mana = 30;
    public static int estamina = 12;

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

    void StatsArchivistaHueco() {

        System.out.println("=== EL ARCHIVISTA HUECO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

