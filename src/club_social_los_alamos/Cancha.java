package club_social_los_alamos;

import java.math.BigDecimal;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: Cancha
 *
 * Responsabilidades:
 * 1. Guarda los datos propios de un recurso de tipo Cancha.
 * 2. Redefine la descripción del recurso agregando sus datos propios.
 *
 * Colaboradores:
 * - Recurso: Cancha hereda de Recurso.
 * ============================================================================
 */
public class Cancha extends Recurso {
	private final String tipoDeporte;
	private final boolean tieneIluminacion;

	public Cancha(String codigo, String descripcion, int capacidadMaxima, BigDecimal precioBaseHora,
			boolean habilitado, String tipoDeporte, boolean tieneIluminacion) {
		super(codigo, descripcion, capacidadMaxima, precioBaseHora, habilitado);
		this.tipoDeporte = tipoDeporte;
		this.tieneIluminacion = tieneIluminacion;
	}

	@Override
	public String describirTipo() {
		return "Cancha";
	}

	@Override
	public String describir() {
		return super.describir()
				+ " | Deporte: " + tipoDeporte
				+ " | Iluminación: " + (tieneIluminacion ? "sí" : "no");
	}
}
