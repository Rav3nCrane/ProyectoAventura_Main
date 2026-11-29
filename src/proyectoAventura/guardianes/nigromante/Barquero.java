package proyectoAventura.guardianes.nigromante;

public class Barquero {
	  
	
	
	// ESTADISTICAS
    public static int vida = 195;
    public static int ataqueFisico = 16;
    public static int poderMagico = 17;
    public static int defensa = 11;
    public static int velocidad = 8;
    public static int mana = 22;
    public static int estamina = 15;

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

    void StatsBarquero() {

        System.out.println("=== EL BARQUERO SIN ROSTRO ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

