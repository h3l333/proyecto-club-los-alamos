package club_social_los_alamos;

import java.math.BigDecimal;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: Parrilla
 *
 * Responsabilidades:
 * 1. Guarda los datos propios de un recurso de tipo Parrilla.
 * 2. Redefine la descripción del recurso agregando sus datos propios.
 *
 * Colaboradores:
 * - Recurso: Parrilla hereda de Recurso.
 * ============================================================================
 */
public class Parrilla extends Recurso {
	private final double capacidadKgCarne;

	public Parrilla(String codigo, String descripcion, int capacidadMaxima, BigDecimal precioBaseHora,
			boolean habilitado, double capacidadKgCarne) {
		super(codigo, descripcion, capacidadMaxima, precioBaseHora, habilitado);
		this.capacidadKgCarne = capacidadKgCarne;
	}

	@Override
	public String describirTipo() {
		return "Parrilla";
	}

	@Override
	public String describir() {
		return super.describir() + " | Capacidad de carne: " + capacidadKgCarne + " kg";
	}
}
