package club_social_los_alamos;

import java.math.BigDecimal;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: PagoCredito
 *
 * Responsabilidades:
 * 1. Guarda los datos propios de un pago con tarjeta de crédito: banco
 *	emisor y cantidad de cuotas.
 *
 * Colaboradores:
 * - Pago: PagoCredito hereda de Pago. Se crea solo mediante los factory methods
 *	de Pago (constructor de visibilidad de paquete).
 * ============================================================================
 */
public class PagoCredito extends Pago {
	private final String bancoEmisor;
	private final int cantidadCuotas;

	PagoCredito(BigDecimal monto, String bancoEmisor, int cantidadCuotas) {
		super(monto);
		this.bancoEmisor = bancoEmisor;
		this.cantidadCuotas = cantidadCuotas;
	}

	@Override
	public String getMedioPago() {
		return "Tarjeta de crédito";
	}

	public String getBancoEmisor() {
		return bancoEmisor;
	}

	public int getCantidadCuotas() {
		return cantidadCuotas;
	}
}
