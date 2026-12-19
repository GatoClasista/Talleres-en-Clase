package com;

public class TarjetaCredito extends MetodoPago implements Reembolsable {
	private double limiteCredito;

	public TarjetaCredito(String titular, double saldo, double limite) {
		super(titular, saldo);
		this.limiteCredito = limite;
	}

	@Override
	public boolean procesarPago(double monto) {
		if (monto <= 0) {
			System.out.println("[RECHAZADO] Monto inválido en tarjeta de " + titular);
			return false;
		}

		double capacidadTotal = saldoDisponible + limiteCredito;
		if (monto > capacidadTotal) {
			System.out.println("[RECHAZADO] Límite superado en tarjeta de " + titular + " (Disponible + Límite: "
					+ capacidadTotal + " USD)");
			return false;
		}

		saldoDisponible = saldoDisponible - monto;
		System.out.println("[APROBADO] Tarjeta (" + idAuditoria + ") | " + titular + " | Cargo: " + monto
				+ " USD | Saldo restante: " + saldoDisponible + " USD");
		return true;
	}

	@Override
	public boolean reembolsar(double monto) {
		if (monto <= 0) {
			System.out.println("[RECHAZADO] El monto de reembolso debe ser mayor a 0");
			return false;
		}

		saldoDisponible = saldoDisponible + monto;
		System.out.println("[REEMBOLSO] Tarjeta (" + idAuditoria + ") | " + titular + " | Devuelto: " + monto
				+ " USD | Nuevo saldo: " + saldoDisponible + " USD");
		return true;
	}

	public double getLimiteCredito() {
		return limiteCredito;
	}
}