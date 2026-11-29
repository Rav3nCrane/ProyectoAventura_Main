package proyectoAventura.guardianes.nigromante;

public class DevoradorAlmas {
	  
	
	
	// ESTADISTICAS
    public static int vida = 295;
    public static int ataqueFisico = 22;
    public static int poderMagico = 21;
    public static int defensa = 15;
    public static int velocidad = 8;
    public static int mana = 30;
    public static int estamina = 20;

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

    void StatsDevoradorAlmas() {

        System.out.println("=== EL DEVORADOR DE ALMAS ===");
        System.out.println("Vida: " + vida);
        System.out.println("Ataque fisico: " + ataqueFisico);
        System.out.println("Poder magico: " + poderMagico);
        System.out.println("Defensa: " + defensa);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Mana: " + mana);
        System.out.println("Estamina: " + estamina);

    }
}
	
	
	
	
		

