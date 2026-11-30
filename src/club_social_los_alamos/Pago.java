package club_social_los_alamos;

import java.math.BigDecimal;

/**
 * Responsabilidades:
 * 1. Guarda el monto de un pago y valida que sea mayor a cero.
 * 2. Crea los pagos de cada medio mediante factory methods.
 * 3. Declara el nombre del medio de pago, que implementa cada medio de
 *	pago concreto.
 *
 * Colaboradores:
 * - PagoCredito, PagoDebito, PagoBilleteraVirtual: Pago los crea en sus
 *	factory methods.
 */
public abstract class Pago {
	private final BigDecimal monto;

	protected Pago(BigDecimal monto) {
		if (monto == null || monto.signum() <= 0) {
			throw new IllegalArgumentException("El monto debe ser mayor a cero");
		}
		this.monto = monto;
	}

	// Factory methods: encapsulan la creación de cada medio de pago.
	public static Pago crearCredito(BigDecimal monto) {
		return new PagoCredito(monto);
	}

	public static Pago crearDebito(BigDecimal monto) {
		return new PagoDebito(monto);
	}

	public static Pago crearBilleteraVirtual(BigDecimal monto) {
		return new PagoBilleteraVirtual(monto);
	}

	public abstract String getMedioPago();

	public BigDecimal getMonto() {
		return monto;
	}
}
