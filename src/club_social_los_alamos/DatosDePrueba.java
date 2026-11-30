package club_social_los_alamos;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * ============================================================================
 * CARTA CRC
 * ============================================================================
 * Nombre de la clase: DatosDePrueba
 *
 * Responsabilidades:
 * 1. Carga en el club un escenario de demostración: recursos, socios en
 *	distintas situaciones administrativas y reservas en distintos estados.
 *
 * Colaboradores:
 * - Club: DatosDePrueba registra en él los recursos, socios y reservas.
 * - Pago: DatosDePrueba crea los pagos iniciales con sus factory methods.
 * - Activo, Adherente, Vitalicio: DatosDePrueba los asigna como categoría
 *	de los socios.
 * ============================================================================
 */
public class DatosDePrueba {
	private DatosDePrueba() {
	}

	public static void cargar(Club club) {
		cargarRecursos(club);
		cargarSocios(club);
		cargarReservas(club);
	}

	private static void cargarRecursos(Club club) {
		club.registrarQuincho("Q1", "Quincho principal", 40, new BigDecimal("15000"), true, true, true, 8);
		club.registrarSalon("S1", "Salón de eventos", 120, new BigDecimal("30000"), true, true, true);
		club.registrarCancha("C1", "Cancha de fútbol 5", 10, new BigDecimal("12000"), true, "Fútbol", true);
		club.registrarCancha("C2", "Cancha de tenis", 4, new BigDecimal("8000"), false, "Tenis", false);
		club.registrarParrilla("P1", "Parrilla del parque", 15, new BigDecimal("5000"), true, 10.0);
		club.registrarEspacioRecreacion("E1", "Pileta", 30, new BigDecimal("7000"), true, "Pileta");
	}

	private static void cargarSocios(Club club) {
		club.registrarSocio(1001, "Ana", "Gómez", "30111222", "1155550001", "ana.gomez@mail.com",
				Activo.getInstancia());
		club.registrarSocio(1002, "Carlos", "Pérez", "20333444", "1155550002", "carlos.perez@mail.com",
				Vitalicio.getInstancia());
		club.registrarSocio(1003, "Lucía", "Fernández", "35555666", "1155550003", "lucia.fernandez@mail.com",
				Adherente.getInstancia());
		club.registrarSocio(1004, "Martín", "López", "32777888", "1155550004", "martin.lopez@mail.com",
				Activo.getInstancia());
		club.registrarSocio(1005, "Sofía", "Martínez", "38999000", "1155550005", "sofia.martinez@mail.com",
				Adherente.getInstancia());
		club.registrarSocio(1006, "Jorge", "Díaz", "18222333", "1155550006", "jorge.diaz@mail.com",
				Vitalicio.getInstancia());

		club.suspenderSocio(1004);
		club.suspenderSocio(1005);
		club.marcarSocioMoroso(1005);
		club.darSocioDeBaja(1006);
	}

	private static void cargarReservas(Club club) {
		LocalDate manana = LocalDate.now().plusDays(1);
		LocalDate pasadoManana = LocalDate.now().plusDays(2);

		club.registrarReserva(1001, "Q1", manana, 20, 3,
				Pago.crearCredito(club.calcularPagoInicial(1001, "Q1", 3), "Banco Nación", 3));

		club.registrarReserva(1002, "S1", manana, 18, 4,
				Pago.crearDebito(club.calcularPagoInicial(1002, "S1", 4), "Banco Galicia",
						"0070000000000000000001", "Carlos Pérez"));

		Reserva cancelada = club.registrarReserva(1003, "C1", manana, 19, 1,
				Pago.crearBilleteraVirtual(club.calcularPagoInicial(1003, "C1", 1), "Ualá",
						"0000003100000000000002", "lucia.uala"));
		club.cancelarReserva(cancelada.getNumeroReserva());

		club.registrarReserva(1001, "P1", pasadoManana, 12, 3,
				Pago.crearDebito(club.calcularPagoInicial(1001, "P1", 3), "Banco Santander",
						"0720000000000000000002", "Ana Gómez"));
		club.registrarReserva(1003, "E1", pasadoManana, 15, 2,
				Pago.crearCredito(club.calcularPagoInicial(1003, "E1", 2), "Banco Macro", 1));
		club.registrarReserva(1002, "C1", pasadoManana, 21, 2,
				Pago.crearCredito(club.calcularPagoInicial(1002, "C1", 2), "Banco Nación", 6));
	}
}
