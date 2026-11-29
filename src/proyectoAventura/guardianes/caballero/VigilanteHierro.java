package proyectoAventura.guardianes.caballero;

public class VigilanteHierro {
	  
	
	
	// ESTADISTICAS
    public static int vida = 175;
    public static int ataqueFisico = 17;
    public static int poderMagico = 6;
    public static int defensa = 14;
    public static int velocidad = 5;
    public static int mana = 8;
    public static int estamina = 20;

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

    void StatsVigilanteHierro() {

        System.out.println("=== EL VIGILANTE DE HIERRO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

