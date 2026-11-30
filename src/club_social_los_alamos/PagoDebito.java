package club_social_los_alamos;

import java.math.BigDecimal;

/**
 * Responsabilidades:
 * 1. Indica su medio de pago: tarjeta de débito.
 *
 * Colaboradores:
 * - Pago: PagoDebito hereda de Pago. Se crea solo mediante los factory methods
 *	de Pago (constructor de visibilidad de paquete).
 */
public class PagoDebito extends Pago {
	PagoDebito(BigDecimal monto) {
		super(monto);
	}

	@Override
	public String getMedioPago() {
		return "Tarjeta de débito";
	}
}
