package club_social_los_alamos;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: Suspendido
 *
 * Responsabilidades:
 * 1. Provee acceso a la instancia única en el sistema de la clase Suspendido
 *	e indica si un socio suspendido puede reservar.
 * 2. Permite pasar a Moroso o volver a Habilitado.
 *
 * Colaboradores:
 * - SituacionAdministrativa: Suspendido hereda de SituacionAdministrativa.
 * ============================================================================
 */
public class Suspendido extends SituacionAdministrativa {
	private static final Suspendido INSTANCIA = new Suspendido();

	private Suspendido() {
		super("Suspendido");
	}

	public static Suspendido getInstancia() {
		return INSTANCIA;
	}

	@Override
	public boolean puedeReservar() {
		return false;
	}

	@Override
	public SituacionAdministrativa marcarMoroso() {
		return Moroso.getInstancia();
	}

	@Override
	public SituacionAdministrativa habilitar() {
		return Habilitado.getInstancia();
	}
}
