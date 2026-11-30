package club_social_los_alamos;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: EstadoReserva
 *
 * Responsabilidades:
 * 1. Guarda la descripción de un estado de una reserva.
 * 2. Define las transiciones entre estados (confirmar, cancelar, finalizar).
 *	Por defecto toda transición es inválida; cada estado concreto sobrescribe
 *	las que permite y devuelve el estado siguiente (patrón State).
 * 3. Indica si una reserva en este estado ocupa el recurso. Por defecto sí.
 *
 * Colaboradores:
 * - Reserva: Reserva le delega las transiciones de estado.
 * ============================================================================
 */
public abstract class EstadoReserva {
	private final String descripcion;

	protected EstadoReserva(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public EstadoReserva confirmar() {
		throw new IllegalStateException("No se puede confirmar una reserva en estado " + descripcion);
	}

	public EstadoReserva cancelar() {
		throw new IllegalStateException("No se puede cancelar una reserva en estado " + descripcion);
	}

	public EstadoReserva finalizar() {
		throw new IllegalStateException("No se puede finalizar una reserva en estado " + descripcion);
	}

	// Por defecto una reserva ocupa el recurso en su franja horaria; los estados que lo liberan lo redefinen.
	public boolean ocupaRecurso() {
		return true;
	}
}
