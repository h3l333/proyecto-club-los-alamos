package club_social_los_alamos;

import java.math.BigDecimal;

/**
 * Responsabilidades:
 * 1. Indica su medio de pago: billetera virtual.
 *
 * Colaboradores:
 * - Pago: PagoBilleteraVirtual hereda de Pago. Se crea solo mediante los factory methods
 *	de Pago (constructor de visibilidad de paquete).
 */
public class PagoBilleteraVirtual extends Pago {
	PagoBilleteraVirtual(BigDecimal monto) {
		super(monto);
	}

	@Override
	public String getMedioPago() {
		return "Billetera virtual";
	}
}
