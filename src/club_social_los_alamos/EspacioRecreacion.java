package club_social_los_alamos;

import java.math.BigDecimal;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: EspacioRecreacion
 *
 * Responsabilidades:
 * 1. Guarda los datos propios de un recurso de tipo EspacioRecreacion.
 * 2. Redefine la descripción del recurso agregando sus datos propios.
 *
 * Colaboradores:
 * - Recurso: EspacioRecreacion hereda de Recurso.
 * ============================================================================
 */
public class EspacioRecreacion extends Recurso {
	private final String tipoEspacio;

	public EspacioRecreacion(String codigo, String descripcion, int capacidadMaxima, BigDecimal precioBaseHora,
			boolean habilitado, String tipoEspacio) {
		super(codigo, descripcion, capacidadMaxima, precioBaseHora, habilitado);
		this.tipoEspacio = tipoEspacio;
	}

	@Override
	public String describirTipo() {
		return "Espacio de recreación";
	}

	@Override
	public String describir() {
		return super.describir() + " | Tipo de espacio: " + tipoEspacio;
	}
}
