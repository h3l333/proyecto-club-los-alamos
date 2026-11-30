package club_social_los_alamos;

import java.math.BigDecimal;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: Quincho
 *
 * Responsabilidades:
 * 1. Guarda los datos propios de un recurso de tipo Quincho.
 * 2. Redefine la descripción del recurso agregando sus datos propios.
 *
 * Colaboradores:
 * - Recurso: Quincho hereda de Recurso.
 * ============================================================================
 */
public class Quincho extends Recurso {
	private final boolean esCerrado;
	private final boolean tieneFreezer;
	private final int cantidadMesas;

	public Quincho(String codigo, String descripcion, int capacidadMaxima, BigDecimal precioBaseHora,
			boolean habilitado, boolean esCerrado, boolean tieneFreezer, int cantidadMesas) {
		super(codigo, descripcion, capacidadMaxima, precioBaseHora, habilitado);
		this.esCerrado = esCerrado;
		this.tieneFreezer = tieneFreezer;
		this.cantidadMesas = cantidadMesas;
	}

	@Override
	public String describirTipo() {
		return "Quincho";
	}

	@Override
	public String describir() {
		return super.describir()
				+ " | Cerrado: " + (esCerrado ? "sí" : "no")
				+ " | Freezer: " + (tieneFreezer ? "sí" : "no")
				+ " | Mesas: " + cantidadMesas;
	}
}
