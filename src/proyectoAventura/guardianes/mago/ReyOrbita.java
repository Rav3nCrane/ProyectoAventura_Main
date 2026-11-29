package proyectoAventura.guardianes.mago;

public class ReyOrbita {
	  
	
	
	// ESTADISTICAS
    public static int vida = 280;
    public static int ataqueFisico = 18;
    public static int poderMagico = 26;
    public static int defensa = 15;
    public static int velocidad = 10;
    public static int mana = 36;
    public static int estamina = 16;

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

    void StatsReyOrbita() {

        System.out.println("=== EL REY DE LA ÓRBITA ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

