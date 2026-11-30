package club_social_los_alamos;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: Main
 *
 * Responsabilidades:
 * 1. Inicia el programa creando el modelo, la vista y el controlador.
 * 2. Carga los datos de prueba antes de iniciar.
 *
 * Colaboradores:
 * - ClubController: Main lo crea con el modelo y la vista y le delega la
 *	ejecución.
 * - DatosDePrueba: Main le delega la carga del escenario de demostración en
 *	el club.
 * ============================================================================
 */
public class Main {
	public static void main(String[] args) {
		Club club = new Club();
		DatosDePrueba.cargar(club);
		new ClubController(club, new ConsoleView()).iniciar();
	}
}
