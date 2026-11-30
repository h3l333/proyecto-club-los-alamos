package club_social_los_alamos;

/**
 * Responsabilidades:
 * 1. Provee acceso a la instancia única en el sistema de la clase Moroso
 *	e indica si un socio moroso puede reservar.
 * 2. Permite volver a Habilitado.
 *
 * Colaboradores:
 * - SituacionAdministrativa: Moroso hereda de SituacionAdministrativa.
 */
public class Moroso extends SituacionAdministrativa {
	private static final Moroso INSTANCIA = new Moroso();

	private Moroso() {
		super("Moroso");
	}

	public static Moroso getInstancia() {
		return INSTANCIA;
	}

	@Override
	public boolean puedeReservar() {
		return false;
	}

	@Override
	public SituacionAdministrativa habilitar() {
		return Habilitado.getInstancia();
	}
}
