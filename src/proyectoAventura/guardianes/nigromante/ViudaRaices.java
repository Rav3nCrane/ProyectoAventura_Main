package proyectoAventura.guardianes.nigromante;

public class ViudaRaices {
	  
	
	
	// ESTADISTICAS
    public static int vida = 160;
    public static int ataqueFisico = 14;
    public static int poderMagico = 15;
    public static int defensa = 9;
    public static int velocidad = 7;
    public static int mana = 18;
    public static int estamina = 14;

    // RUTA Y FINAL
    String ruta = "Ruta de los Muertos";
	String finalJuego = "El ultimo descanso";

    // GUARDIANES
    String[] guardianes = {
        "La Viuda de las Raíces",
        "El Barquero sin Rostro",
        "El Coro de las Voces Perdidas",
        "El Devorador de Almas"
    };

    void StatsViudaRaices() {

        System.out.println("=== LA VIUDA DE LAS RAICES ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

