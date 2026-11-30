package club_social_los_alamos;

import java.math.BigDecimal;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: PagoDebito
 *
 * Responsabilidades:
 * 1. Guarda los datos propios de un pago con débito directo: banco, CBU
 *	y titular de la cuenta.
 *
 * Colaboradores:
 * - Pago: PagoDebito hereda de Pago. Se crea solo mediante los factory methods
 *	de Pago (constructor de visibilidad de paquete).
 * ============================================================================
 */
public class PagoDebito extends Pago {
	private final String banco;
	private final String cbu;
	private final String titularCuenta;

	PagoDebito(BigDecimal monto, String banco, String cbu, String titularCuenta) {
		super(monto);
		this.banco = banco;
		this.cbu = cbu;
		this.titularCuenta = titularCuenta;
	}

	@Override
	public String getMedioPago() {
		return "Débito directo";
	}

	public String getBanco() {
		return banco;
	}

	public String getCbu() {
		return cbu;
	}

	public String getTitularCuenta() {
		return titularCuenta;
	}
}
