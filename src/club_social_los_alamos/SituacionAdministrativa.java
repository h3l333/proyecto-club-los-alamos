package club_social_los_alamos;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: SituacionAdministrativa
 *
 * Responsabilidades:
 * 1. Guarda la descripción de una situación administrativa de un socio.
 * 2. Declara si la situación administrativa permite reservar, dejando su
 *	implementación a cada situación concreta.
 * 3. Define las transiciones entre situaciones administrativas. Por defecto
 *	toda transición es inválida; cada situación concreta sobrescribe las que
 *	permite y devuelve la situación siguiente (patrón State). La baja es la
 *	excepción: se admite desde cualquier situación salvo DadoDeBaja.
 *
 * Colaboradores:
 * - Socio: Socio la consulta para saber si puede reservar.
 * ============================================================================
 */
public abstract class SituacionAdministrativa {
	private final String descripcion;

	protected SituacionAdministrativa(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public abstract boolean puedeReservar();

	public SituacionAdministrativa suspender() {
		throw new IllegalStateException("Solo un socio habilitado puede ser suspendido");
	}

	public SituacionAdministrativa marcarMoroso() {
		throw new IllegalStateException("Solo un socio suspendido puede pasar a moroso");
	}

	public SituacionAdministrativa habilitar() {
		throw new IllegalStateException("Solo un socio suspendido o moroso puede ser habilitado");
	}

	// Por defecto un socio puede darse de baja desde cualquier situación; DadoDeBaja lo redefine.
	public SituacionAdministrativa darDeBaja() {
		return DadoDeBaja.getInstancia();
	}
}
