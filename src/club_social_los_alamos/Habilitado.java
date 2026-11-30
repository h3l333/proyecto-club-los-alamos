package club_social_los_alamos;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: Habilitado
 *
 * Responsabilidades:
 * 1. Provee acceso a la instancia única en el sistema de la clase Habilitado
 *	e indica si un socio habilitado puede reservar.
 * 2. Permite pasar a Suspendido.
 *
 * Colaboradores:
 * - SituacionAdministrativa: Habilitado hereda de SituacionAdministrativa.
 * ============================================================================
 */
public class Habilitado extends SituacionAdministrativa {
	private static final Habilitado INSTANCIA = new Habilitado();

	private Habilitado() {
		super("Habilitado");
	}

	public static Habilitado getInstancia() {
		return INSTANCIA;
	}

	@Override
	public boolean puedeReservar() {
		return true;
	}

	@Override
	public SituacionAdministrativa suspender() {
		return Suspendido.getInstancia();
	}
}
