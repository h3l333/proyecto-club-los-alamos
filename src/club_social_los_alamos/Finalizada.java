package club_social_los_alamos;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: Finalizada
 *
 * Responsabilidades:
 * 1. Provee acceso a la instancia única en el sistema de la clase Finalizada.
 * 2. No admite transiciones: usa el comportamiento por defecto
 *	de EstadoReserva.
 * 3. Indica que una reserva finalizada no ocupa el recurso.
 *
 * Colaboradores:
 * - EstadoReserva: Finalizada hereda de EstadoReserva.
 * ============================================================================
 */
public class Finalizada extends EstadoReserva {
	private static final Finalizada INSTANCIA = new Finalizada();

	private Finalizada() {
		super("Finalizada/Utilizada");
	}

	public static Finalizada getInstancia() {
		return INSTANCIA;
	}

	@Override
	public boolean ocupaRecurso() {
		return false;
	}
}
