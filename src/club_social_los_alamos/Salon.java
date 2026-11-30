package club_social_los_alamos;

import java.math.BigDecimal;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: Salon
 *
 * Responsabilidades:
 * 1. Guarda los datos propios de un recurso de tipo Salon.
 * 2. Redefine la descripción del recurso agregando sus datos propios.
 *
 * Colaboradores:
 * - Recurso: Salon hereda de Recurso.
 * ============================================================================
 */
public class Salon extends Recurso {
	private final boolean tieneAireAcondicionado;
	private final boolean poseeEscenario;

	public Salon(String codigo, String descripcion, int capacidadMaxima, BigDecimal precioBaseHora,
			boolean habilitado, boolean tieneAireAcondicionado, boolean poseeEscenario) {
		super(codigo, descripcion, capacidadMaxima, precioBaseHora, habilitado);
		this.tieneAireAcondicionado = tieneAireAcondicionado;
		this.poseeEscenario = poseeEscenario;
	}

	@Override
	public String describirTipo() {
		return "Salón";
	}

	@Override
	public String describir() {
		return super.describir()
				+ " | Aire acondicionado: " + (tieneAireAcondicionado ? "sí" : "no")
				+ " | Escenario: " + (poseeEscenario ? "sí" : "no");
	}
}
